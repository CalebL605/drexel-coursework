const express = require('express');
const router = express.Router();
const User = require('../models/User');
const Module = require('../models/Module');
const authMiddleware = require('../middleware/auth');
const { body, validationResult } = require('express-validator');

// Admin dashboard
router.get('/', authMiddleware.requireAdmin, async (req, res) => {
  try {
    const stats = {
      users: await User.count(),
      modules: await Module.count(),
      pendingModules: await Module.countPending(),
      activeUsers: await User.countActive()
    };

    res.render('admin/dashboard', {
      title: 'Admin Dashboard',
      stats,
      user: req.user
    });
  } catch (error) {
    console.error('Admin dashboard error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load admin dashboard',
      user: req.user
    });
  }
});

// User management
router.get('/users', authMiddleware.requireAdmin, async (req, res) => {
  try {
    const filters = {
      search: req.query.search,
      role: req.query.role,
      active: req.query.active
    };

    const users = await User.getAll(filters);

    res.render('admin/users', {
      title: 'User Management',
      users,
      filters,
      user: req.user
    });
  } catch (error) {
    console.error('User management error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load user management',
      user: req.user
    });
  }
});

// Edit user
router.get('/home/USER/edit', authMiddleware.requireAdmin, async (req, res) => {
  try {
    const targetUser = await User.findById(req.params.id);

    if (!targetUser) {
      return res.status(404).render('404', {
        title: 'User Not Found',
        user: req.user
      });
    }

    res.render('admin/edit-user', {
      title: `Edit User: ${targetUser.firstName} ${targetUser.lastName}`,
      targetUser,
      user: req.user
    });
  } catch (error) {
    console.error('Edit user error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load user for editing',
      user: req.user
    });
  }
});

// Update user
router.post('/home/USER/edit', [
  authMiddleware.requireAdmin,
  body('firstName').trim().notEmpty(),
  body('lastName').trim().notEmpty(),
  body('email').isEmail().normalizeEmail()
], async (req, res) => {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    const targetUser = await User.findById(req.params.id);
    return res.render('admin/edit-user', {
      title: `Edit User: ${targetUser.firstName} ${targetUser.lastName}`,
      targetUser,
      errors: errors.array(),
      formData: req.body,
      user: req.user
    });
  }

  try {
    const userData = {
      firstName: req.body.firstName,
      lastName: req.body.lastName,
      email: req.body.email,
      permissions: req.body.permissions || 0,
      active: req.body.active ? 1 : 0
    };

    await User.update(req.params.id, userData);
    res.redirect('/admin/users?success=User updated successfully');
  } catch (error) {
    console.error('Update user error:', error);
    const targetUser = await User.findById(req.params.id);
    res.render('admin/edit-user', {
      title: `Edit User: ${targetUser.firstName} ${targetUser.lastName}`,
      targetUser,
      error: 'Unable to update user. Please try again.',
      formData: req.body,
      user: req.user
    });
  }
});

// Delete user
router.post('/home/USER/delete', authMiddleware.requireAdmin, async (req, res) => {
  try {
    // Prevent deletion of current user
    if (req.params.id == req.user.userID) {
      return res.redirect('/admin/users?error=Cannot delete your own account');
    }

    await User.delete(req.params.id);
    res.redirect('/admin/users?success=User deleted successfully');
  } catch (error) {
    console.error('Delete user error:', error);
    res.redirect('/admin/users?error=Unable to delete user');
  }
});

// Module management
router.get('/modules', authMiddleware.requireAdmin, async (req, res) => {
  try {
    const filters = {
      search: req.query.search,
      active: req.query.active,
      type: req.query.type
    };

    const modules = await Module.getAllWithAuthor(filters);

    res.render('admin/modules', {
      title: 'Module Management',
      modules,
      filters,
      user: req.user
    });
  } catch (error) {
    console.error('Module management error:', error);
    res.render('error', {
      title: 'Error',
      message: 'Unable to load module management',
      user: req.user
    });
  }
});

// Delete module
router.post('/modules/:id/delete', authMiddleware.requireAdmin, async (req, res) => {
  try {
    await Module.delete(req.params.id);
    res.redirect('/admin/modules?success=Module deleted successfully');
  } catch (error) {
    console.error('Delete module error:', error);
    res.redirect('/admin/modules?error=Unable to delete module');
  }
});

// System configuration
router.get('/config', authMiddleware.requireAdmin, (req, res) => {
  res.render('admin/config', {
    title: 'System Configuration',
    config: {
      COLLECTION_NAME: process.env.COLLECTION_NAME,
      NEW_ACCOUNTS_REQUIRE_APPROVAL: process.env.NEW_ACCOUNTS_REQUIRE_APPROVAL === 'true',
      SHOW_REPOSITORY_TREE: process.env.SHOW_REPOSITORY_TREE === 'true'
    },
    user: req.user
  });
});

module.exports = router;