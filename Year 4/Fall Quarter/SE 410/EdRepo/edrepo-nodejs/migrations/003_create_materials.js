/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.up = function(knex) {
  return knex.schema.createTable('materials', function(table) {
    table.increments('materialID').primary();
    table.integer('moduleID').unsigned().notNullable();
    table.foreign('moduleID').references('moduleID').inTable('modules').onDelete('CASCADE');
    table.string('title', 255).notNullable();
    table.text('description');
    table.string('filename', 255).notNullable();
    table.string('originalFilename', 255).notNullable();
    table.string('mimeType', 100);
    table.integer('fileSize').unsigned();
    table.timestamps(true, true);

    table.index(['moduleID']);
    table.index(['filename']);
  });
};

/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.down = function(knex) {
  return knex.schema.dropTable('materials');
};