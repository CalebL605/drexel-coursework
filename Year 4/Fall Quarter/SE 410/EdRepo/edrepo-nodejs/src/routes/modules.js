const express = require('express');
const router = express.Router();
const Module = require('../models/Module');
const authMiddleware = require('../middleware/auth');
const { body, validationResult } = require('express-validator');

// Browse modules
router.get('/browse', async (req, res) => {
  try {
    const filters = {
      active: 1, // Only show active modules
      search: req.query.search,
      type: req.query.type
    };

    const modules = await Module.getAll(filters);

    res.render('modules/browse', {
      title: 'Browse Modules',
      activeTab: 'browse',
      modules,
      searchQuery: req.query.search,
      selectedType: req.query.type,
      user: req.user
    });
  } catch (error) {
    console.error('Browse error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load modules',
      user: req.user
    });
  }
});

// View single module
router.get('/:id', async (req, res) => {
  try {
    const module = await Module.findByIdWithAuthor(req.params.id);

    if (!module) {
      return res.status(404).render('404', {
        title: 'Module Not Found',
        user: req.user
      });
    }

    // Check if user can view this module
    if (!Module.canView(req.user, module)) {
      return res.status(403).render('error', {
        title: 'Access Denied',
        message: 'You do not have permission to view this module.',
        user: req.user
      });
    }

    const materials = await Module.getMaterials(module.moduleID);
    const relationships = await Module.getRelationships(module.moduleID);

    res.render('modules/view', {
      title: module.title,
      module,
      materials,
      relationships,
      canEdit: Module.canEdit(req.user, module),
      user: req.user
    });
  } catch (error) {
    console.error('View module error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load module',
      user: req.user
    });
  }
});

// My modules (requires auth)
router.get('/my-modules', authMiddleware.requireAuth, async (req, res) => {
  try {
    const modules = await Module.getUserModules(req.user.userID);

    res.render('modules/my-modules', {
      title: 'My Modules',
      activeTab: 'my-modules',
      modules,
      user: req.user
    });
  } catch (error) {
    console.error('My modules error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load your modules',
      user: req.user
    });
  }
});

// Module wizard - start
router.get('/wizard', authMiddleware.requirePermission('create'), (req, res) => {
  res.render('modules/wizard/welcome', {
    title: 'Submit Module - Welcome',
    user: req.user
  });
});

// Module wizard - basic information
router.get('/wizard/basic/:id?', authMiddleware.requirePermission('create'), async (req, res) => {
  try {
    let module = null;

    if (req.params.id) {
      module = await Module.findById(req.params.id);
      if (!module || !Module.canEdit(req.user, module)) {
        return res.status(403).render('error', {
          title: 'Access Denied',
          message: 'You can only edit your own modules.',
          user: req.user
        });
      }
    }

    res.render('modules/wizard/basic', {
      title: 'Submit Module - Basic Information',
      module,
      user: req.user
    });
  } catch (error) {
    console.error('Module wizard basic error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load module form',
      user: req.user
    });
  }
});

// Module wizard - basic information POST
router.post('/wizard/basic/:id?', [
  authMiddleware.requirePermission('create'),
  body('title').trim().notEmpty(),
  body('description').trim()
], async (req, res) => {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    return res.render('modules/wizard/basic', {
      title: 'Submit Module - Basic Information',
      errors: errors.array(),
      formData: req.body,
      user: req.user
    });
  }

  try {
    const moduleData = {
      title: req.body.title,
      description: req.body.description,
      type: req.body.type || 'Module'
    };

    let module;

    if (req.params.id) {
      // Update existing module
      const existingModule = await Module.findById(req.params.id);
      if (!existingModule || !Module.canEdit(req.user, existingModule)) {
        return res.status(403).render('error', {
          title: 'Access Denied',
          user: req.user
        });
      }
      module = await Module.update(req.params.id, moduleData);
    } else {
      // Create new module
      moduleData.userID = req.user.userID;
      module = await Module.create(moduleData);
    }

    res.redirect(`/modules/wizard/materials/${module.moduleID}`);
  } catch (error) {
    console.error('Module creation/update error:', error);
    res.render('modules/wizard/basic', {
      title: 'Submit Module - Basic Information',
      error: 'Unable to save module. Please try again.',
      formData: req.body,
      user: req.user
    });
  }
});

// Moderation queue (requires moderator)
router.get('/moderate', authMiddleware.requireModerator, async (req, res) => {
  try {
    const pendingModules = await Module.getPendingModeration();

    res.render('modules/moderate', {
      title: 'Moderate Modules',
      activeTab: 'moderate',
      modules: pendingModules,
      user: req.user
    });
  } catch (error) {
    console.error('Moderation error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load moderation queue',
      user: req.user
    });
  }
});

// Approve module
router.post('/moderate/:id/approve', authMiddleware.requireModerator, async (req, res) => {
  try {
    await Module.approve(req.params.id);
    res.redirect('/modules/moderate?success=Module approved successfully');
  } catch (error) {
    console.error('Approve error:', error);
    res.redirect('/modules/moderate?error=Unable to approve module');
  }
});

// Reject module
router.post('/moderate/:id/reject', authMiddleware.requireModerator, async (req, res) => {
  try {
    await Module.reject(req.params.id);
    res.redirect('/modules/moderate?success=Module rejected');
  } catch (error) {
    console.error('Reject error:', error);
    res.redirect('/modules/moderate?error=Unable to reject module');
  }
});

module.exports = router;