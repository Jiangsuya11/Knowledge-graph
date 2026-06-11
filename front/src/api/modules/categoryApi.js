import request from '@/utils/request'

/**
 * 分类管理API
 */
export default {
  /**
   * 获取所有分类
   */
  getAll() {
    return request({
      url: '/category/all',
      method: 'get'
    })
  },

  /**
   * 获取所有分类（包括禁用）
   */
  getAllForAdmin() {
    return request({
      url: '/category/admin/all',
      method: 'get'
    })
  },

  /**
   * 获取分类树结构
   */
  getTree() {
    return request({
      url: '/category/tree',
      method: 'get'
    })
  },

  /**
   * 分页查询分类
   */
  getByPage(pageNum = 1, pageSize = 10) {
    return request({
      url: '/category/page',
      method: 'get',
      params: { pageNum, pageSize }
    })
  },

  /**
   * 分页查询分类（带搜索条件）
   */
  getByPageWithSearch(pageNum = 1, pageSize = 10, name = '', type = '', status = '') {
    return request({
      url: '/category/page/search',
      method: 'get',
      params: { 
        pageNum, 
        pageSize, 
        name: name || undefined, 
        type: type || undefined, 
        status: status || undefined 
      }
    })
  },

  /**
   * 根据ID获取分类
   */
  getById(id) {
    return request({
      url: `/category/${id}`,
      method: 'get'
    })
  },

  /**
   * 新增分类
   */
  create(category) {
    return request({
      url: '/category',
      method: 'post',
      data: category
    })
  },

  /**
   * 更新分类
   */
  update(id, category) {
    return request({
      url: `/category/${id}`,
      method: 'put',
      data: category
    })
  },

  /**
   * 删除分类
   */
  delete(id) {
    return request({
      url: `/category/${id}`,
      method: 'delete'
    })
  },

  /**
   * 根据父级ID查询子分类
   */
  getByParentId(parentId) {
    return request({
      url: `/category/parent/${parentId}`,
      method: 'get'
    })
  },

  /**
   * 根据类型查询分类
   */
  getByType(type) {
    return request({
      url: `/category/type/${type}`,
      method: 'get'
    })
  },

  /**
   * 根据状态查询分类
   */
  getByStatus(status) {
    return request({
      url: `/category/status/${status}`,
      method: 'get'
    })
  },

  /**
   * 启用分类
   */
  enable(id) {
    return request({
      url: `/category/${id}/enable`,
      method: 'put'
    })
  },

  /**
   * 禁用分类
   */
  disable(id) {
    return request({
      url: `/category/${id}/disable`,
      method: 'put'
    })
  },

  /**
   * 更新分类排序
   */
  updateSortOrder(id, sortOrder) {
    return request({
      url: `/category/${id}/sort`,
      method: 'put',
      params: { sortOrder }
    })
  },

  /**
   * 获取分类路径
   */
  getCategoryPath(categoryId) {
    return request({
      url: `/category/${categoryId}/path`,
      method: 'get'
    })
  },

  /**
   * 获取子分类树
   */
  getSubCategoryTree(parentId) {
    return request({
      url: `/category/${parentId}/subtree`,
      method: 'get'
    })
  },

  /**
   * 检查分类是否有子分类
   */
  hasChildren(id) {
    return request({
      url: `/category/${id}/has-children`,
      method: 'get'
    })
  },

  /**
   * 获取分类总数
   */
  getCount() {
    return request({
      url: '/category/count',
      method: 'get'
    })
  }
}
