import request from '@/utils/request'

/**
 * 文件上传API
 */
export default {
  /**
   * 上传文件到本地
   */
  upload(file) {
    const formData = new FormData()
    formData.append('file', file)
    
    return request({
      url: '/file/upload',
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  /**
   * 上传文件到七牛云
   */
  uploadToQiniu(file) {
    const formData = new FormData()
    formData.append('file', file)
    
    return request({
      url: '/file/qiniuUpload',
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  /**
   * 获取文件下载URL
   */
  getDownloadUrl(fileName) {
    return `/file/download/${fileName}`
  }
}
