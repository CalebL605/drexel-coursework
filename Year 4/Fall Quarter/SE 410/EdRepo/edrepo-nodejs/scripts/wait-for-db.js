#!/usr/bin/env node

const mysql = require('mysql2/promise');

const config = {
  host: process.env.DB_HOST || 'mysql',
  port: process.env.DB_PORT || 3306,
  user: process.env.DB_USER || 'edrepo_user',
  password: process.env.DB_PASSWORD,
  database: process.env.DB_NAME || 'edrepo'
};

async function waitForDatabase(maxRetries = 30, delay = 2000) {
  console.log('Waiting for database connection...');

  for (let i = 0; i < maxRetries; i++) {
    try {
      const connection = await mysql.createConnection({
        host: config.host,
        port: config.port,
        user: config.user,
        password: config.password
      });

      // Test connection
      await connection.ping();

      // Try to connect to the specific database
      await connection.query(`USE \`${config.database}\``);

      await connection.end();
      console.log('Database is ready!');
      return true;
    } catch (error) {
      console.log(`Attempt ${i + 1}/${maxRetries}: Database not ready yet... (${error.message})`);

      if (i === maxRetries - 1) {
        console.error('Failed to connect to database after', maxRetries, 'attempts');
        process.exit(1);
      }

      await new Promise(resolve => setTimeout(resolve, delay));
    }
  }
}

if (require.main === module) {
  waitForDatabase().then(() => {
    console.log('Database connection established successfully');
    process.exit(0);
  });
}

module.exports = waitForDatabase;