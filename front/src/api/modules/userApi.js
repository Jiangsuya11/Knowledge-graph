import request from '@/utils/request'

/**
 * 用户管理API服务
 */
export default {
  /**
   * 用户登录
   */
  login(loginForm) {
    return request({
      url: '/user/login',
      method: 'post',
      data: loginForm
    })
  },

  /**
   * 用户注册
   */
  register(user) {
    return request({
      url: '/user/register',
      method: 'post',
      data: user
    })
  },

  /**
   * 分页查询用户
   */
  getByPage(params) {
    return request({
      url: '/user/page',
      method: 'get',
      params: params
    })
  },

  /**
   * 根据ID获取用户
   */
  getById(id) {
    return request({
      url: `/user/${id}`,
      method: 'get'
    })
  },

  /**
   * 新增用户
   */
  create(user) {
    return request({
      url: '/user',
      method: 'post',
      data: user
    })
  },

  /**
   * 更新用户
   */
  update(id, user) {
    return request({
      url: `/user/${id}`,
      method: 'put',
      data: user
    })
  },

  /**
   * 删除用户
   */
  delete(id) {
    return request({
      url: `/user/${id}`,
      method: 'delete'
    })
  },

  /**
   * 根据用户名查询用户
   */
  getByUsername(username) {
    return request({
      url: `/user/username/${username}`,
      method: 'get'
    })
  },

  /**
   * 根据邮箱查询用户
   */
  getByEmail(email) {
    return request({
      url: `/user/email/${email}`,
      method: 'get'
    })
  },

  /**
   * 根据角色查询用户
   */
  getByRole(role) {
    return request({
      url: `/user/role/${role}`,
      method: 'get'
    })
  },

  /**
   * 根据状态查询用户
   */
  getByStatus(status) {
    return request({
      url: `/user/status/${status}`,
      method: 'get'
    })
  },

  /**
   * 启用用户
   */
  enable(id) {
    return request({
      url: `/user/${id}/enable`,
      method: 'put'
    })
  },

  /**
   * 禁用用户
   */
  disable(id) {
    return request({
      url: `/user/${id}/disable`,
      method: 'put'
    })
  },

  /**
   * 修改密码
   */
  changePassword(id, oldPassword, newPassword) {
    return request({
      url: `/user/${id}/change-password`,
      method: 'put',
      params: { oldPassword, newPassword }
    })
  },

  /**
   * 重置密码
   */
  resetPassword(id, newPassword) {
    return request({
      url: `/user/${id}/reset-password`,
      method: 'put',
      params: { newPassword }
    })
  },

  /**
   * 检查用户名是否存在
   */
  checkUsernameExists(username) {
    return request({
      url: `/user/check-username/${username}`,
      method: 'get'
    })
  }
}
