/**
 * Migration to create the legacy PHP schema tables that the code expects
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.up = async function(knex) {
  // Create modulebases table
  await knex.schema.createTableIfNotExists('modulebases', function(table) {
    table.increments('BaseID').primary();
    table.string('Title', 255).notNullable();
    table.string('ModuleIdentifier', 255).notNullable().unique();
    table.timestamps(true, true);
  });

  // Create module table (singular, as expected by the code)
  await knex.schema.createTableIfNotExists('module', function(table) {
    table.increments('ModuleID').primary();
    table.integer('BaseID').unsigned().notNullable();
    table.foreign('BaseID').references('BaseID').inTable('modulebases').onDelete('CASCADE');
    table.text('Description');
    table.integer('SubmitterUserID').unsigned().notNullable();
    table.foreign('SubmitterUserID').references('UserID').inTable('users').onDelete('CASCADE');
    table.string('Status', 50).defaultTo('InProgress'); // InProgress, PendingModeration, Active, Rejected
    table.integer('Version').defaultTo(1);
    table.string('InteractivityType', 50);
    table.timestamp('DateTime').defaultTo(knex.fn.now());

    table.index(['BaseID']);
    table.index(['SubmitterUserID']);
    table.index(['Status']);
  });

  // Create materials table
  await knex.schema.createTableIfNotExists('materials', function(table) {
    table.increments('MaterialID').primary();
    table.string('Name', 255);
    table.string('Type', 50); // LocalFile, URL, etc.
    table.text('Content'); // filename or URL
    table.string('ReadableFileName', 255);
    table.string('Format', 100); // MIME type
    table.timestamp('DateTime').defaultTo(knex.fn.now());
  });

  // Create modulematerialslink table
  await knex.schema.createTableIfNotExists('modulematerialslink', function(table) {
    table.increments('LinkID').primary();
    table.integer('ModuleID').unsigned().notNullable();
    table.foreign('ModuleID').references('ModuleID').inTable('module').onDelete('CASCADE');
    table.integer('MaterialID').unsigned().notNullable();
    table.foreign('MaterialID').references('MaterialID').inTable('materials').onDelete('CASCADE');
    table.integer('OrderID').defaultTo(1);

    table.index(['ModuleID']);
    table.index(['MaterialID']);
  });

  // Create seealso table for module relationships
  await knex.schema.createTableIfNotExists('seealso', function(table) {
    table.increments('SeeAlsoID').primary();
    table.integer('ModuleID').unsigned().notNullable();
    table.foreign('ModuleID').references('ModuleID').inTable('module').onDelete('CASCADE');
    table.integer('ReferencedModuleID').unsigned().notNullable();
    table.foreign('ReferencedModuleID').references('ModuleID').inTable('module').onDelete('CASCADE');
    table.string('Description', 255); // Type of relationship (prerequisite, related, etc.)
    table.integer('OrderID').defaultTo(1);

    table.index(['ModuleID']);
    table.index(['ReferencedModuleID']);
  });
};

/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.down = async function(knex) {
  await knex.schema.dropTableIfExists('seealso');
  await knex.schema.dropTableIfExists('modulematerialslink');
  await knex.schema.dropTableIfExists('materials');
  await knex.schema.dropTableIfExists('module');
  await knex.schema.dropTableIfExists('modulebases');
};
