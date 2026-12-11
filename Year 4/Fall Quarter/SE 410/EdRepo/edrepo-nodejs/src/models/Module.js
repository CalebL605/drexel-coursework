const db = require('../config/database');

class Module {
  static async findById(id) {
    return await db('module').where('ModuleID', id).first();
  }

  static async findByIdWithAuthor(id) {
    return await db('module')
      .join('users', 'module.SubmitterUserID', 'users.UserID')
      .join('modulebases', 'module.BaseID', 'modulebases.BaseID')
      .select('module.*', 'modulebases.Title as title', 'users.FirstName', 'users.LastName', 'users.Email')
      .where('module.ModuleID', id)
      .first();
  }

  static async create(moduleData) {
    // First create the module base
    const [baseId] = await db('modulebases').insert({
      Title: moduleData.title,
      ModuleIdentifier: `module_${Date.now()}`
    });

    // Then create the module
    const [moduleId] = await db('module').insert({
      Description: moduleData.description || '',
      SubmitterUserID: moduleData.userID,
      Status: process.env.NEW_MODULES_REQUIRE_MODERATION === 'true' ? 'PendingModeration' : 'Active',
      BaseID: baseId,
      Version: parseInt(moduleData.version) || 1,
      DateTime: new Date()
    });

    return await this.findById(moduleId);
  }

  static async update(moduleId, updateData) {
    // Get the module to find the BaseID
    const module = await this.findById(moduleId);
    if (!module) return null;

    // Update title in modulebases if provided
    if (updateData.title) {
      await db('modulebases')
        .where('BaseID', module.BaseID)
        .update({ Title: updateData.title });
    }

    // Update module description and other fields
    const moduleUpdateData = {};
    if (updateData.description) moduleUpdateData.Description = updateData.description;
    if (updateData.type) moduleUpdateData.InteractivityType = updateData.type;

    if (Object.keys(moduleUpdateData).length > 0) {
      await db('module')
        .where('ModuleID', moduleId)
        .update(moduleUpdateData);
    }

    return await this.findById(moduleId);
  }

  static async delete(moduleId) {
    // Get the module to find the BaseID
    const module = await this.findById(moduleId);
    if (!module) return false;

    // Delete related data - the foreign key constraints should handle cascading
    // Delete the module (this will cascade to other tables)
    await db('module').where('ModuleID', moduleId).del();

    // Delete the module base
    await db('modulebases').where('BaseID', module.BaseID).del();

    return true;
  }

  static async getAll(filters = {}) {
    let query = db('module')
      .join('users', 'module.SubmitterUserID', 'users.UserID')
      .join('modulebases', 'module.BaseID', 'modulebases.BaseID')
      .select(
        'module.*',
        'modulebases.Title as title',
        'users.FirstName',
        'users.LastName',
        'users.Email',
        db.raw('CONCAT(users.FirstName, " ", users.LastName) as authorName')
      );

    if (filters.active !== undefined) {
      if (filters.active === 1 || filters.active === '1') {
        query = query.where('module.Status', 'Active');
      } else {
        query = query.whereNot('module.Status', 'Active');
      }
    }

    if (filters.userID) {
      query = query.where('module.SubmitterUserID', filters.userID);
    }

    if (filters.type) {
      query = query.where('module.InteractivityType', filters.type);
    }

    if (filters.search) {
      query = query.where(function() {
        this.where('modulebases.Title', 'like', `%${filters.search}%`)
            .orWhere('module.Description', 'like', `%${filters.search}%`);
      });
    }

    return await query.orderBy('module.DateTime', 'desc');
  }

  static async getUserModules(userID) {
    return await db('module')
      .join('modulebases', 'module.BaseID', 'modulebases.BaseID')
      .select('module.*', 'modulebases.Title as title')
      .where('SubmitterUserID', userID)
      .orderBy('DateTime', 'desc');
  }

  static async getPendingModeration() {
    return await db('module')
      .join('users', 'module.SubmitterUserID', 'users.UserID')
      .join('modulebases', 'module.BaseID', 'modulebases.BaseID')
      .select(
        'module.*',
        'modulebases.Title as title',
        'users.FirstName',
        'users.LastName',
        'users.Email',
        db.raw('CONCAT(users.FirstName, " ", users.LastName) as authorName')
      )
      .where('module.Status', 'PendingModeration')
      .orderBy('module.DateTime', 'desc');
  }

  static async approve(moduleId) {
    return await db('module')
      .where('ModuleID', moduleId)
      .update({
        Status: 'Active'
      });
  }

  static async reject(moduleId) {
    return await db('module')
      .where('ModuleID', moduleId)
      .update({
        Status: 'InProgress' // Reject back to in progress
      });
  }

  static async count() {
    const result = await db('module').count('ModuleID as count').first();
    return result.count;
  }

  static async countPending() {
    const result = await db('module')
      .where('Status', 'PendingModeration')
      .count('ModuleID as count')
      .first();
    return result.count;
  }

  static async getActive() {
    return await db('module')
      .join('modulebases', 'module.BaseID', 'modulebases.BaseID')
      .select('module.*', 'modulebases.Title as title')
      .where('Status', 'Active')
      .orderBy('DateTime', 'desc');
  }

  static async getActiveWithAuthor() {
    return await db('module')
      .join('users', 'module.SubmitterUserID', 'users.UserID')
      .join('modulebases', 'module.BaseID', 'modulebases.BaseID')
      .select(
        'module.*',
        'modulebases.Title as title',
        'users.FirstName',
        'users.LastName'
      )
      .where('Status', 'Active')
      .orderBy('DateTime', 'desc');
  }

  static async getAllWithAuthor(filters = {}) {
    return await this.getAll(filters);
  }

  static async addMaterial(moduleId, materialData) {
    const [materialId] = await db('materials').insert({
      Name: materialData.title,
      Type: materialData.type || 'LocalFile',
      Content: materialData.filename,
      ReadableFileName: materialData.originalFilename,
      Format: materialData.mimeType,
      DateTime: new Date()
    });

    // Link the material to the module
    await db('modulematerialslink').insert({
      ModuleID: moduleId,
      MaterialID: materialId,
      OrderID: 1
    });

    return materialId;
  }

  static async getMaterials(moduleId) {
    return await db('materials')
      .join('modulematerialslink', 'materials.MaterialID', 'modulematerialslink.MaterialID')
      .select('materials.*')
      .where('modulematerialslink.ModuleID', moduleId)
      .orderBy('modulematerialslink.OrderID', 'asc');
  }

  static async addRelationship(parentModuleId, childModuleId, relationshipType = 'prerequisite') {
    return await db('seealso').insert({
      ModuleID: parentModuleId,
      ReferencedModuleID: childModuleId,
      Description: relationshipType,
      OrderID: 1
    });
  }

  static async getRelationships(moduleId) {
    const relationships = await db('seealso')
      .join('module as relatedModule', 'seealso.ReferencedModuleID', 'relatedModule.ModuleID')
      .join('modulebases as relatedBase', 'relatedModule.BaseID', 'relatedBase.BaseID')
      .select(
        'relatedModule.ModuleID as relatedModuleID',
        'relatedBase.Title as relatedTitle',
        'seealso.Description as relationType'
      )
      .where('seealso.ModuleID', moduleId)
      .orderBy('seealso.OrderID', 'asc');

    return relationships;
  }

  static canEdit(user, module) {
    if (!user || !module) return false;

    // User can edit their own modules
    if (user.UserID === module.SubmitterUserID) return true;

    // Editors and Admins can edit any module
    return ['Editor', 'Admin'].includes(user.Type);
  }

  static canView(user, module) {
    if (!module) return false;

    // Active modules can be viewed by anyone
    if (module.Status === 'Active') return true;

    // Inactive modules can only be viewed by their owner or moderators
    if (!user) return false;

    return user.UserID === module.SubmitterUserID || ['Editor', 'Admin'].includes(user.Type);
  }
}

module.exports = Module;