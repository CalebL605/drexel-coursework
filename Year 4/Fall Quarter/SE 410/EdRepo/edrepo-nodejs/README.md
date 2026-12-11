# EdRepo - Node.js

A Node.js conversion of the EdRepo educational repository system for managing and sharing educational modules and materials.

## Features

- User authentication with role-based permissions
- Module submission and management workflow
- File upload and material management
- Content moderation system
- OAI-PMH metadata provider
- Responsive web interface

## Technology Stack

- **Backend**: Node.js with Express.js
- **Database**: MySQL/PostgreSQL with Knex.js ORM
- **Templates**: Handlebars
- **Sessions**: Express-session with database storage
- **Authentication**: bcryptjs for password hashing
- **File Uploads**: Multer
- **Frontend**: Bootstrap 5 + jQuery

## Installation

1. **Clone and install dependencies:**
   ```bash
   cd edrepo-nodejs
   npm install
   ```

2. **Configure environment:**
   ```bash
   cp .env.example .env
   # Edit .env with your database and application settings
   ```

3. **Setup database:**
   ```bash
   # Create your database first, then run migrations
   npm run migrate
   ```

4. **Start the application:**
   ```bash
   # Development mode with auto-restart
   npm run dev

   # Production mode
   npm start
   ```

## Configuration

Key environment variables in `.env`:

- `DB_CLIENT`: Database client (mysql2 or pg)
- `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`: Database connection
- `SESSION_SECRET`: Secret key for session encryption
- `NEW_ACCOUNTS_REQUIRE_APPROVAL`: Whether new accounts need admin approval
- `NEW_MODULES_REQUIRE_MODERATION`: Whether modules need moderation

## User Roles

- **Viewer**: Can browse and view active modules
- **SuperViewer**: Extended viewing permissions
- **Submitter**: Can create and edit own modules
- **Editor**: Can moderate modules and edit any content
- **Admin**: Full system administration access

## API Endpoints

### Authentication
- `GET /auth/login` - Login page
- `POST /auth/login` - Process login
- `POST /auth/logout` - Logout
- `GET /auth/register` - Registration page
- `POST /auth/register` - Create account

### Modules
- `GET /modules/browse` - Browse active modules
- `GET /modules/:id` - View specific module
- `GET /modules/my-modules` - User's modules (auth required)
- `GET /modules/wizard` - Start module submission
- `GET /modules/moderate` - Moderation queue (moderator required)

### Admin
- `GET /admin` - Admin dashboard (admin required)
- `GET /admin/users` - User management
- `GET /admin/modules` - Module management

## Database Schema

The application uses the following main tables:

- `users` - User accounts and profiles
- `modules` - Educational modules/content
- `materials` - Files associated with modules
- `module_relationships` - Prerequisites and dependencies
- `sessions` - User sessions

## Development Commands

```bash
# Start development server with auto-reload
npm run dev

# Run database migrations
npm run migrate

# Rollback last migration
npm run migrate:rollback

# Run database seeds
npm run seed

# Run tests
npm test

# Lint code
npm run lint
```

## File Structure

```
src/
├── app.js              # Main application entry point
├── config/
│   └── database.js     # Database configuration
├── controllers/        # Request handlers
├── middleware/
│   └── auth.js         # Authentication middleware
├── models/
│   ├── User.js         # User model
│   └── Module.js       # Module model
├── routes/
│   ├── auth.js         # Authentication routes
│   ├── modules.js      # Module routes
│   ├── admin.js        # Admin routes
│   └── oai.js          # OAI-PMH provider
├── services/           # Business logic services
├── utils/              # Utility functions
└── views/              # Handlebars templates
    ├── layouts/
    │   └── main.hbs    # Main layout template
    ├── auth/           # Authentication templates
    ├── modules/        # Module templates
    └── admin/          # Admin templates

migrations/             # Database migrations
seeds/                  # Database seed data
public/                 # Static assets (CSS, JS, images)
uploads/                # File uploads directory
```

## Security Features

- Password hashing with bcryptjs
- Session-based authentication
- CSRF protection ready
- SQL injection prevention via Knex.js
- File upload restrictions
- Role-based access control

## Migration from PHP Version

This Node.js version maintains compatibility with the original PHP EdRepo data structure and workflow while providing:

- Modern JavaScript/Node.js architecture
- Better performance and scalability
- Enhanced security features
- Improved maintainability
- Modern responsive UI

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

GPL-3.0 - Same as the original EdRepo PHP version.