import request from '@/utils/request'

/**
 * 文章管理API
 */
export default {
  /**
   * 分页查询文章
   */
  getByPage(pageNum = 1, pageSize = 10, title = '', categoryId = '', status = '') {
    const params = { pageNum, pageSize }
    
    // 添加搜索条件
    if (title) params.title = title
    if (categoryId) params.categoryId = categoryId
    if (status !== '') params.status = status
    
    return request({
      url: '/article/page',
      method: 'get',
      params
    })
  },

  /**
   * 根据ID获取文章
   */
  getById(id) {
    return request({
      url: `/article/${id}`,
      method: 'get'
    })
  },

  /**
   * 新增文章
   */
  create(article) {
    return request({
      url: '/article',
      method: 'post',
      data: article
    })
  },

  /**
   * 更新文章
   */
  update(id, article) {
    return request({
      url: `/article/${id}`,
      method: 'put',
      data: article
    })
  },

  /**
   * 删除文章
   */
  delete(id) {
    return request({
      url: `/article/${id}`,
      method: 'delete'
    })
  },

  /**
   * 根据分类ID查询文章
   */
  getByCategoryId(categoryId) {
    return request({
      url: `/article/category/${categoryId}`,
      method: 'get'
    })
  },

  /**
   * 根据状态查询文章
   */
  getByStatus(status) {
    return request({
      url: `/article/status/${status}`,
      method: 'get'
    })
  },

  /**
   * 根据标题搜索文章
   */
  searchByTitle(title) {
    return request({
      url: '/article/search',
      method: 'get',
      params: { title }
    })
  },

  /**
   * 根据作者查询文章
   */
  getByAuthor(author) {
    return request({
      url: `/article/author/${author}`,
      method: 'get'
    })
  },

  /**
   * 获取热门文章
   */
  getHotArticles(limit = 10) {
    return request({
      url: '/article/hot',
      method: 'get',
      params: { limit }
    })
  },

  /**
   * 获取最新文章
   */
  getLatestArticles(limit = 10) {
    return request({
      url: '/article/latest',
      method: 'get',
      params: { limit }
    })
  },

  /**
   * 发布文章
   */
  publish(id) {
    return request({
      url: `/article/${id}/publish`,
      method: 'put'
    })
  },

  /**
   * 下架文章
   */
  unpublish(id) {
    return request({
      url: `/article/${id}/unpublish`,
      method: 'put'
    })
  },

  /**
   * 根据分类和状态查询文章
   */
  getByCategoryAndStatus(categoryId, status) {
    return request({
      url: `/article/${categoryId}/status/${status}`,
      method: 'get'
    })
  },

  /**
   * 获取文章总数
   */
  getCount() {
    return request({
      url: '/article/count',
      method: 'get'
    })
  }
}
