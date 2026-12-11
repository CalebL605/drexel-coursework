/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.up = function(knex) {
  return knex.schema.createTable('users', function(table) {
    table.increments('userID').primary();
    table.string('email', 255).notNullable().unique();
    table.string('firstName', 100).notNullable();
    table.string('lastName', 100).notNullable();
    table.string('password', 255).notNullable();
    table.enum('type', ['Viewer', 'SuperViewer', 'Submitter', 'Editor', 'Admin']).defaultTo('Viewer');
    table.boolean('active').defaultTo(false);
    table.timestamps(true, true);

    table.index(['email']);
    table.index(['type']);
    table.index(['active']);
  });
};

/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.down = function(knex) {
  return knex.schema.dropTable('users');
};