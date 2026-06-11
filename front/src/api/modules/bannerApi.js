import request from '@/utils/request'

// 轮播图管理API
export const bannerApi = {
  // 获取所有启用的轮播图
  getAllEnabled() {
    return request({
      url: '/banner/enabled',
      method: 'get'
    })
  },

  // 分页查询轮播图
  getByPage(pageNum = 1, pageSize = 10, title = '', status = '') {
    const params = { pageNum, pageSize }
    if (title) params.title = title
    if (status !== '') params.status = status
    return request({
      url: '/banner/page',
      method: 'get',
      params
    })
  },

  // 根据ID获取轮播图
  getById(id) {
    return request({
      url: `/banner/${id}`,
      method: 'get'
    })
  },

  // 新增轮播图
  create(banner) {
    return request({
      url: '/banner',
      method: 'post',
      data: banner
    })
  },

  // 更新轮播图
  update(id, banner) {
    return request({
      url: `/banner/${id}`,
      method: 'put',
      data: banner
    })
  },

  // 删除轮播图
  delete(id) {
    return request({
      url: `/banner/${id}`,
      method: 'delete'
    })
  },

  // 更新轮播图状态
  updateStatus(id, status) {
    return request({
      url: `/banner/${id}/status`,
      method: 'put',
      params: { status }
    })
  },

  // 更新轮播图排序
  updateSortOrder(id, sortOrder) {
    return request({
      url: `/banner/${id}/sort`,
      method: 'put',
      params: { sortOrder }
    })
  },

  // 根据状态查询轮播图
  getByStatus(status) {
    return request({
      url: `/banner/status/${status}`,
      method: 'get'
    })
  },

  // 获取轮播图总数
  getCount() {
    return request({
      url: '/banner/count',
      method: 'get'
    })
  }
}
