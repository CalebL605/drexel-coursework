/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.up = function(knex) {
  return knex.schema.hasTable('module_relationships').then(function(exists) {
    if (!exists) {
      return knex.schema.createTable('module_relationships', function(table) {
        table.increments('relationshipID').primary();
        table.integer('parentModuleID').unsigned().notNullable();
        table.foreign('parentModuleID').references('moduleID').inTable('modules').onDelete('CASCADE');
        table.integer('childModuleID').unsigned().notNullable();
        table.foreign('childModuleID').references('moduleID').inTable('modules').onDelete('CASCADE');
        table.string('relationshipType', 50).defaultTo('prerequisite');
        table.timestamp('createdAt').defaultTo(knex.fn.now());

        table.unique(['parentModuleID', 'childModuleID', 'relationshipType'], 'module_rel_unique');
        table.index(['parentModuleID']);
        table.index(['childModuleID']);
      });
    }
  });
};

/**
 * @param { import("knex").Knex } knex
 * @returns { Promise<void> }
 */
exports.down = function(knex) {
  return knex.schema.dropTable('module_relationships');
};