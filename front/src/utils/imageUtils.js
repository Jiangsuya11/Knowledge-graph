/**
 * 图片工具函数
 */

/**
 * 获取图片完整URL
 * @param {string} imagePath - 图片路径
 * @returns {string} 完整的图片URL
 */
export function getImageUrl(imagePath) {
  if (!imagePath) return ''
  if (imagePath.startsWith('http')) return imagePath
  
  // 确保URL以/api开头
  if (imagePath.startsWith('/file/download/')) {
    return `${window.location.origin}/api${imagePath}`
  }
  
  return `${window.location.origin}${imagePath}`
}

/**
 * 获取图片缩略图URL
 * @param {string} imagePath - 图片路径
 * @param {number} width - 缩略图宽度
 * @param {number} height - 缩略图高度
 * @returns {string} 缩略图URL
 */
export function getThumbnailUrl(imagePath, width = 200, height = 150) {
  const baseUrl = getImageUrl(imagePath)
  if (!baseUrl) return ''
  
  return baseUrl
}

/**
 * 验证图片URL是否有效
 * @param {string} url - 图片URL
 * @returns {boolean} 是否有效
 */
export function isValidImageUrl(url) {
  if (!url) return false
  
  // 检查是否是有效的图片格式
  const imageExtensions = ['.jpg', '.jpeg', '.png', '.gif', '.webp', '.bmp']
  const hasValidExtension = imageExtensions.some(ext => 
    url.toLowerCase().includes(ext)
  )
  
  return hasValidExtension
}

/**
 * 获取图片文件扩展名
 * @param {string} url - 图片URL
 * @returns {string} 文件扩展名
 */
export function getImageExtension(url) {
  if (!url) return ''
  
  const match = url.match(/\.([a-zA-Z0-9]+)(\?|$)/)
  return match ? match[1].toLowerCase() : ''
}
