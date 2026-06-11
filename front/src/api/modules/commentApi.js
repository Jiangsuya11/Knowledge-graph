import request from '@/utils/request'

/**
 * 评论API服务
 */
export default {
  /**
   * 添加评论
   */
  add(comment) {
    return request({
      url: '/comment/add',
      method: 'post',
      data: comment
    })
  },

  /**
   * 更新评论
   */
  update(comment) {
    return request({
      url: '/comment/update',
      method: 'post',
      data: comment
    })
  },

  /**
   * 删除评论
   */
  delete(id) {
    return request({
      url: `/comment/delete/${id}`,
      method: 'post'
    })
  },

  /**
   * 根据ID查询评论
   */
  getById(id) {
    return request({
      url: `/comment/${id}`,
      method: 'get'
    })
  },

  /**
   * 分页查询评论
   */
  getByPage(pageNum, pageSize) {
    return request({
      url: '/comment/page',
      method: 'get',
      params: { pageNum, pageSize }
    })
  },

  /**
   * 根据资源查询评论
   */
  getByResource(resourceType, resourceId) {
    return request({
      url: '/comment/resource',
      method: 'get',
      params: { resourceType, resourceId }
    })
  },

  /**
   * 分页查询评论（带搜索）
   */
  getByPageWithSearch(pageNum, pageSize, content, resourceType, status) {
    return request({
      url: '/comment/admin/page',
      method: 'get',
      params: { pageNum, pageSize, content, resourceType, status }
    })
  },

  /**
   * 启用评论
   */
  enable(id) {
    return request({
      url: `/comment/admin/enable/${id}`,
      method: 'post'
    })
  },

  /**
   * 禁用评论
   */
  disable(id) {
    return request({
      url: `/comment/admin/disable/${id}`,
      method: 'post'
    })
  },

  /**
   * 获取评论总数
   */
  getCount() {
    return request({
      url: '/comment/count',
      method: 'get'
    })
  }
}
