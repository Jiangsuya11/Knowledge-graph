import request from '@/utils/request'

/**
 * 知识图谱API服务
 */
export default {
  /**
   * 获取知识图谱总数
   */
  getCount() {
    return request({
      url: '/kg/count',
      method: 'get'
    })
  },

  /**
   * 获取图谱列表
   */
  getGraphList(params) {
    return request({
      url: '/kg/list',
      method: 'get',
      params
    })
  },

  /**
   * 分页查询图谱
   */
  getByPage(pageNum, pageSize, searchParams = {}) {
    return request({
      url: '/kg/page',
      method: 'get',
      params: { pageNum, pageSize, ...searchParams }
    })
  },

  /**
   * 根据ID获取图谱
   */
  getById(id) {
    return request({
      url: `/kg/${id}`,
      method: 'get'
    })
  },

  /**
   * 创建图谱
   */
  create(graph) {
    return request({
      url: '/kg',
      method: 'post',
      data: graph
    })
  },

  /**
   * 更新图谱
   */
  update(id, graph) {
    return request({
      url: `/kg/${id}`,
      method: 'put',
      data: graph
    })
  },

  /**
   * 删除图谱
   */
  delete(id) {
    return request({
      url: `/kg/${id}`,
      method: 'delete'
    })
  },

  /**
   * 切换图谱状态
   */
  toggleStatus(id, status) {
    return request({
      url: `/kg/${id}/status`,
      method: 'put',
      params: { status }
    })
  },

  /**
   * 获取图谱数据（节点和关系）
   */
  getGraphData(domain) {
    return request({
      url: '/kg/graph',
      method: 'post',
      data: { domain }
    })
  },

  /**
   * 获取领域图谱数据（与kgbuilder保持一致）
   */
  getDomainGraph(params) {
    return request({
      url: '/getDomainGraph',
      method: 'post',
      data: params
    })
  },

  /**
   * 搜索节点
   */
  searchNodes(domain, keyword) {
    return request({
      url: '/kg/search',
      method: 'post',
      data: { domain, keyword }
    })
  },

  /**
   * 获取节点列表
   */
  getNodeList(graphId) {
    return request({
      url: `/kg/${graphId}/nodes`,
      method: 'get'
    })
  },

  /**
   * 创建节点
   */
  createNode(graphId, node) {
    return request({
      url: `/kg/${graphId}/nodes`,
      method: 'post',
      data: node
    })
  },

  /**
   * 更新节点
   */
  updateNode(graphId, nodeId, node) {
    return request({
      url: `/kg/${graphId}/nodes/${nodeId}`,
      method: 'put',
      data: node
    })
  },

  /**
   * 删除节点
   */
  deleteNode(graphId, nodeId) {
    return request({
      url: `/kg/${graphId}/nodes/${nodeId}`,
      method: 'delete'
    })
  },

  /**
   * 获取关系列表
   */
  getLinkList(graphId) {
    return request({
      url: `/kg/${graphId}/links`,
      method: 'get'
    })
  },

  /**
   * 创建关系
   */
  createLink(graphId, link) {
    return request({
      url: `/kg/${graphId}/links`,
      method: 'post',
      data: link
    })
  },

  /**
   * 删除关系
   */
  deleteLink(graphId, linkId) {
    return request({
      url: `/kg/${graphId}/links/${linkId}`,
      method: 'delete'
    })
  },

  /**
   * 获取用户端图谱数据
   */
  getUserGraphData(domain) {
    return request({
      url: '/kg/user/graph',
      method: 'post',
      data: { domain }
    })
  },

  /**
   * 获取推荐图谱列表
   */
  getRecommendGraphs() {
    return request({
      url: '/kg/recommend',
      method: 'get'
    })
  }
}
