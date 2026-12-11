/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.up = function(knex) {
  return knex.schema.createTable('modules', function(table) {
    table.increments('moduleID').primary();
    table.string('title', 255).notNullable();
    table.text('description');
    table.integer('userID').unsigned().notNullable();
    table.foreign('userID').references('userID').inTable('users').onDelete('CASCADE');
    table.string('type', 50).defaultTo('Module');
    table.string('version', 20).defaultTo('1.0');
    table.tinyint('active').defaultTo(0); // 0 = pending, 1 = active, -1 = rejected
    table.text('prerequisites');
    table.text('topics');
    table.text('objectives');
    table.text('keywords');
    table.timestamps(true, true);

    table.index(['userID']);
    table.index(['active']);
    table.index(['type']);
    table.index(['title']);
  });
};

/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.down = function(knex) {
  return knex.schema.dropTable('modules');
};