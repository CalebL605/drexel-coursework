const db = require('../config/database');
const bcrypt = require('bcryptjs');

class User {
  static async findById(id) {
    return await db('users').where('UserID', id).first();
  }

  static async findByEmail(email) {
    return await db('users').where('Email', email).first();
  }

  static async create(userData) {
    const hashedPassword = await bcrypt.hash(userData.password, 10);

    const [userId] = await db('users').insert({
      Email: userData.email,
      FirstName: userData.firstName,
      LastName: userData.lastName,
      Password: hashedPassword,
      Type: userData.type || process.env.NEW_ACCOUNTS_ACCOUNT_TYPE || 'Viewer'
    });

    return await this.findById(userId);
  }

  static async authenticate(email, password) {
    const user = await this.findByEmail(email);
    if (!user) {
      return null;
    }

    const isValid = await bcrypt.compare(password, user.password);
    if (!isValid) {
      return null;
    }

    if (user.Type === 'Pending' || user.Type === 'Disabled') {
      throw new Error('Account pending approval or disabled');
    }

    return user;
  }

  static async updatePassword(userId, newPassword) {
    const hashedPassword = await bcrypt.hash(newPassword, 10);

    return await db('users')
      .where('UserID', userId)
      .update({
        Password: hashedPassword
      });
  }

  static async update(userId, data) {
    const updateData = {};

    if (data.firstName) updateData.FirstName = data.firstName;
    if (data.lastName) updateData.LastName = data.lastName;
    if (data.email) updateData.Email = data.email;
    if (data.permissions !== undefined) updateData.Type = this.getTypeFromPermissions(data.permissions);
    if (data.active !== undefined) updateData.Type = data.active ? updateData.Type || 'Viewer' : 'Disabled';

    // Remove password if it's empty
    if (data.password && data.password.trim()) {
      updateData.Password = await bcrypt.hash(data.password, 10);
    }

    return await db('users')
      .where('UserID', userId)
      .update(updateData);
  }

  static async activate(userId) {
    return await db('users')
      .where('UserID', userId)
      .update({
        Type: 'Viewer'
      });
  }

  static async deactivate(userId) {
    return await db('users')
      .where('UserID', userId)
      .update({
        Type: 'Disabled'
      });
  }

  static async delete(userId) {
    return await db('users')
      .where('UserID', userId)
      .del();
  }

  static async getAll(filters = {}) {
    let query = db('users');

    if (filters.role) {
      const type = this.getTypeFromPermissions(parseInt(filters.role));
      query = query.where('Type', type);
    }

    if (filters.active !== undefined) {
      if (filters.active === '1') {
        query = query.whereNotIn('Type', ['Disabled', 'Deleted', 'Pending']);
      } else {
        query = query.whereIn('Type', ['Disabled', 'Deleted', 'Pending']);
      }
    }

    if (filters.search) {
      query = query.where(function() {
        this.where('FirstName', 'like', `%${filters.search}%`)
            .orWhere('LastName', 'like', `%${filters.search}%`)
            .orWhere('Email', 'like', `%${filters.search}%`);
      });
    }

    return await query.orderBy('LastName', 'asc');
  }

  static async getPendingApproval() {
    return await db('users')
      .where('Type', 'Pending')
      .orderBy('UserID', 'desc');
  }

  static async count() {
    const result = await db('users').count('UserID as count').first();
    return result.count;
  }

  static async countActive() {
    const result = await db('users')
      .whereNotIn('Type', ['Disabled', 'Deleted', 'Pending'])
      .count('UserID as count')
      .first();
    return result.count;
  }

  static getTypeFromPermissions(permissions) {
    const typeMap = {
      0: 'Viewer',
      1: 'Submitter',
      2: 'Editor',
      3: 'Admin'
    };
    return typeMap[permissions] || 'Viewer';
  }

  static getPermissionsFromType(type) {
    const permissionMap = {
      'Viewer': 0,
      'SuperViewer': 0,
      'Submitter': 1,
      'Editor': 2,
      'Admin': 3,
      'Disabled': 0,
      'Deleted': 0,
      'Pending': 0
    };
    return permissionMap[type] || 0;
  }

  static hasPermission(user, action) {
    if (!user) return false;

    const permissions = {
      'Viewer': ['view'],
      'SuperViewer': ['view'],
      'Submitter': ['view', 'create', 'edit_own'],
      'Editor': ['view', 'create', 'edit_own', 'edit_all', 'moderate'],
      'Admin': ['view', 'create', 'edit_own', 'edit_all', 'moderate', 'admin']
    };

    const userPermissions = permissions[user.Type] || [];
    return userPermissions.includes(action);
  }

  static canEditUser(currentUser, targetUser) {
    if (!currentUser) return false;
    if (currentUser.UserID === targetUser.UserID) return true;
    return this.hasPermission(currentUser, 'admin');
  }
}

module.exports = User;