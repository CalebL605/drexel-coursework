const User = require('../models/User');

const authMiddleware = {
  // Initialize user from session
  async initUser(req, res, next) {
    res.locals.user = null;
    res.locals.loggedIn = false;

    if (req.session && req.session.userId) {
      try {
        const user = await User.findById(req.session.userId);
        if (user && !['Disabled', 'Deleted', 'Pending'].includes(user.Type)) {
          req.user = user;
          res.locals.user = user;
          res.locals.loggedIn = true;
        } else {
          // Clear invalid session
          delete req.session.userId;
        }
      } catch (error) {
        console.error('Auth middleware error:', error);
        delete req.session.userId;
      }
    }

    next();
  },

  // Require authentication
  requireAuth(req, res, next) {
    if (!req.user) {
      return res.redirect('/auth/login?redirect=' + encodeURIComponent(req.originalUrl));
    }
    next();
  },

  // Require specific permission
  requirePermission(permission) {
    return (req, res, next) => {
      if (!req.user) {
        return res.redirect('/auth/login?redirect=' + encodeURIComponent(req.originalUrl));
      }

      if (!User.hasPermission(req.user, permission)) {
        return res.status(403).render('error', {
          title: 'Access Denied',
          message: 'You do not have permission to access this resource.',
          user: req.user
        });
      }

      next();
    };
  },

  // Require admin access
  requireAdmin(req, res, next) {
    if (!req.user) {
      return res.redirect('/auth/login?redirect=' + encodeURIComponent(req.originalUrl));
    }

    if (req.user.Type !== 'Admin') {
      return res.status(403).render('error', {
        title: 'Access Denied',
        message: 'Admin access required.',
        user: req.user
      });
    }

    next();
  },

  // Require moderator access (Editor or Admin)
  requireModerator(req, res, next) {
    if (!req.user) {
      return res.redirect('/auth/login?redirect=' + encodeURIComponent(req.originalUrl));
    }

    if (!['Editor', 'Admin'].includes(req.user.Type)) {
      return res.status(403).render('error', {
        title: 'Access Denied',
        message: 'Moderator access required.',
        user: req.user
      });
    }

    next();
  },

  // Check if user can edit their own content
  requireOwnershipOrModerator(getResourceUserId) {
    return async (req, res, next) => {
      if (!req.user) {
        return res.redirect('/auth/login?redirect=' + encodeURIComponent(req.originalUrl));
      }

      try {
        const resourceUserId = await getResourceUserId(req);

        // User owns the resource or is a moderator
        if (req.user.UserID === resourceUserId || ['Editor', 'Admin'].includes(req.user.Type)) {
          return next();
        }

        return res.status(403).render('error', {
          title: 'Access Denied',
          message: 'You can only edit your own content.',
          user: req.user
        });
      } catch (error) {
        console.error('Ownership check error:', error);
        return res.status(500).render('error', {
          title: 'Error',
          message: 'Unable to verify ownership.',
          user: req.user
        });
      }
    };
  }
};

module.exports = authMiddleware;