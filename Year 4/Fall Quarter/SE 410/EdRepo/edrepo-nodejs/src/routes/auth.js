const express = require('express');
const router = express.Router();
const User = require('../models/User');
const { body, validationResult } = require('express-validator');

// Login page
router.get('/login', (req, res) => {
  if (req.user) {
    return res.redirect('/');
  }

  res.render('auth/login', {
    title: 'Login',
    redirect: req.query.redirect || '/'
  });
});

// Login POST
router.post('/login', [
  body('email').isEmail().normalizeEmail(),
  body('password').notEmpty()
], async (req, res) => {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    return res.render('auth/login', {
      title: 'Login',
      errors: errors.array(),
      redirect: req.body.redirect || '/'
    });
  }

  try {
    const { email, password } = req.body;
    const user = await User.authenticate(email, password);

    if (!user) {
      return res.render('auth/login', {
        title: 'Login',
        error: 'Invalid email or password',
        redirect: req.body.redirect || '/'
      });
    }

    req.session.userId = user.UserID;
    res.redirect(req.body.redirect || '/');
  } catch (error) {
    console.error('Login error:', error);
    res.render('auth/login', {
      title: 'Login',
      error: error.message,
      redirect: req.body.redirect || '/'
    });
  }
});

// Logout
router.post('/logout', (req, res) => {
  req.session.destroy((err) => {
    if (err) {
      console.error('Logout error:', err);
    }
    res.redirect('/');
  });
});

// Register page
router.get('/register', (req, res) => {
  if (req.user) {
    return res.redirect('/');
  }

  res.render('auth/register', {
    title: 'Create Account'
  });
});

// Register POST
router.post('/register', [
  body('email').isEmail().normalizeEmail(),
  body('firstName').notEmpty().trim(),
  body('lastName').notEmpty().trim(),
  body('password').isLength({ min: 6 })
], async (req, res) => {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    return res.render('auth/register', {
      title: 'Create Account',
      errors: errors.array(),
      formData: req.body
    });
  }

  try {
    const { email, firstName, lastName, password } = req.body;

    // Check if user already exists
    const existingUser = await User.findByEmail(email);
    if (existingUser) {
      return res.render('auth/register', {
        title: 'Create Account',
        error: 'An account with this email already exists',
        formData: req.body
      });
    }

    // Create user
    await User.create({
      email,
      firstName,
      lastName,
      password
    });

    const message = process.env.NEW_ACCOUNTS_REQUIRE_APPROVAL === 'true'
      ? 'Account created successfully. Please wait for administrator approval.'
      : 'Account created successfully. You may now log in.';

    res.render('auth/register', {
      title: 'Create Account',
      success: message
    });

  } catch (error) {
    console.error('Registration error:', error);
    res.render('auth/register', {
      title: 'Create Account',
      error: 'Unable to create account. Please try again.',
      formData: req.body
    });
  }
});

// Forgot password page
router.get('/forgot-password', (req, res) => {
  res.render('auth/forgot-password', {
    title: 'Forgot Password'
  });
});

// Forgot password POST
router.post('/forgot-password', [
  body('email').isEmail().normalizeEmail()
], async (req, res) => {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    return res.render('auth/forgot-password', {
      title: 'Forgot Password',
      errors: errors.array()
    });
  }

  try {
    const { email } = req.body;
    const user = await User.findByEmail(email);

    if (user) {
      // TODO: Implement email sending for password reset
      // For now, just show a success message
      console.log(`Password reset requested for user: ${user.userID}`);
    }

    // Always show success message for security
    res.render('auth/forgot-password', {
      title: 'Forgot Password',
      success: 'If an account with that email exists, a password reset link has been sent.'
    });

  } catch (error) {
    console.error('Forgot password error:', error);
    res.render('auth/forgot-password', {
      title: 'Forgot Password',
      error: 'Unable to process request. Please try again.'
    });
  }
});

module.exports = router;