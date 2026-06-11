import request from '@/utils/request'

/**
 * 视频相关API
 */
export default {
  /**
   * 分页查询视频
   */
  getByPage(pageNum = 1, pageSize = 10, title = '', categoryId = '', status = '') {
    const params = { pageNum, pageSize }
    
    // 添加搜索条件
    if (title) params.title = title
    if (categoryId) params.categoryId = categoryId
    if (status !== '') params.status = status
    
    return request({
      url: '/video/page',
      method: 'get',
      params
    })
  },

  /**
   * 根据ID查询视频
   */
  getById(id) {
    return request({
      url: `/video/${id}`,
      method: 'get'
    })
  },

  /**
   * 新增视频
   */
  add(video) {
    return request({
      url: '/video',
      method: 'post',
      data: video
    })
  },

  /**
   * 更新视频
   */
  update(id, video) {
    return request({
      url: `/video/${id}`,
      method: 'put',
      data: video
    })
  },

  /**
   * 删除视频
   */
  delete(id) {
    return request({
      url: `/video/${id}`,
      method: 'delete'
    })
  },

  /**
   * 查询最新视频
   */
  getLatestVideos(limit = 6) {
    return request({
      url: '/video/latest',
      method: 'get',
      params: { limit }
    })
  },

  /**
   * 查询热门视频
   */
  getHotVideos(limit = 6) {
    return request({
      url: '/video/hot',
      method: 'get',
      params: { limit }
    })
  },

  /**
   * 根据分类查询视频
   */
  getByCategory(categoryId) {
    return request({
      url: `/video/category/${categoryId}`,
      method: 'get'
    })
  },

  /**
   * 获取视频总数
   */
  getCount() {
    return request({
      url: '/video/count',
      method: 'get'
    })
  }
}
