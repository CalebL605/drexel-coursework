const express = require('express');
const session = require('express-session');
const KnexSessionStore = require('connect-session-knex')(session);
const cors = require('cors');
const helmet = require('helmet');
const compression = require('compression');
const morgan = require('morgan');
const path = require('path');
require('dotenv').config();

const db = require('./config/database');
const authMiddleware = require('./middleware/auth');

// Import routes
const authRoutes = require('./routes/auth');
const moduleRoutes = require('./routes/modules');
const adminRoutes = require('./routes/admin');
const oaiRoutes = require('./routes/oai');

const app = express();

// View engine setup (Handlebars)
const exphbs = require('express-handlebars');
app.engine('hbs', exphbs.engine({
  extname: '.hbs',
  defaultLayout: 'main',
  partialsDir: path.join(__dirname, 'views/partials'),
  helpers: {
    eq: (a, b) => a === b,
    ne: (a, b) => a !== b,
    gt: (a, b) => a > b,
    lt: (a, b) => a < b,
    and: (a, b) => a && b,
    or: (a, b) => a || b,
    json: (obj) => JSON.stringify(obj)
  }
}));
app.set('view engine', 'hbs');
app.set('views', path.join(__dirname, 'views'));

// Middleware
app.use(helmet({
  contentSecurityPolicy: false // Disable for development
}));
app.use(compression());
app.use(morgan('combined'));
app.use(cors());
app.use(express.json({ limit: '10mb' }));
app.use(express.urlencoded({ extended: true, limit: '10mb' }));
app.use(express.static(path.join(__dirname, '../public')));

// Session configuration
const store = new KnexSessionStore({
  knex: db,
  tablename: 'sessions'
});

app.use(session({
  secret: process.env.SESSION_SECRET,
  resave: false,
  saveUninitialized: false,
  store: store,
  cookie: {
    secure: process.env.NODE_ENV === 'production',
    maxAge: 24 * 60 * 60 * 1000 // 24 hours
  }
}));

// Authentication middleware
app.use(authMiddleware.initUser);

// Routes
app.use('/auth', authRoutes);
app.use('/modules', moduleRoutes);
app.use('/admin', adminRoutes);
app.use('/oai', oaiRoutes);

// Home route
app.get('/', (req, res) => {
  res.render('home', {
    title: process.env.COLLECTION_NAME || 'EdRepo',
    user: req.user,
    config: {
      COLLECTION_NAME: process.env.COLLECTION_NAME,
      SHOW_REPOSITORY_TREE: process.env.SHOW_REPOSITORY_TREE === 'true'
    }
  });
});

// 404 handler
app.use((req, res) => {
  res.status(404).render('404', {
    title: 'Page Not Found',
    user: req.user
  });
});

// Error handler
app.use((err, req, res, next) => {
  console.error(err.stack);
  res.status(500).render('error', {
    title: 'Internal Server Error',
    message: process.env.NODE_ENV === 'production' ? 'Something went wrong!' : err.message,
    user: req.user
  });
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
  console.log(`EdRepo server running on port ${PORT}`);
});

module.exports = app;