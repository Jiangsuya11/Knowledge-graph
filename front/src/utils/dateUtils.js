/**
 * 日期时间工具函数
 */

/**
 * 格式化日期时间
 * @param {string|Date} dateStr - 日期字符串或Date对象
 * @param {string} format - 格式化模式：'datetime' | 'date' | 'time' | 'relative'
 * @returns {string} 格式化后的日期字符串
 */
export function formatDate(dateStr, format = 'datetime') {
  if (!dateStr) return '-'
  
  const date = new Date(dateStr)
  if (isNaN(date.getTime())) return '-'
  
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  const hours = String(date.getHours()).padStart(2, '0')
  const minutes = String(date.getMinutes()).padStart(2, '0')
  const seconds = String(date.getSeconds()).padStart(2, '0')
  
  switch (format) {
    case 'date':
      return `${year}-${month}-${day}`
    case 'time':
      return `${hours}:${minutes}:${seconds}`
    case 'datetime':
    default:
      return `${year}-${month}-${day} ${hours}:${minutes}`
  }
}

/**
 * 格式化相对时间（如：刚刚、5分钟前、1小时前等）
 * @param {string|Date} dateStr - 日期字符串或Date对象
 * @returns {string} 相对时间字符串
 */
export function formatRelativeTime(dateStr) {
  if (!dateStr) return '-'
  
  const date = new Date(dateStr)
  if (isNaN(date.getTime())) return '-'
  
  const now = new Date()
  const diffMs = now - date
  const diffSeconds = Math.floor(diffMs / 1000)
  const diffMinutes = Math.floor(diffSeconds / 60)
  const diffHours = Math.floor(diffMinutes / 60)
  const diffDays = Math.floor(diffHours / 24)
  
  if (diffSeconds < 60) {
    return '刚刚'
  } else if (diffMinutes < 60) {
    return `${diffMinutes}分钟前`
  } else if (diffHours < 24) {
    return `${diffHours}小时前`
  } else if (diffDays < 7) {
    return `${diffDays}天前`
  } else {
    return formatDate(dateStr, 'date')
  }
}

/**
 * 格式化中文日期（如：2025年8月22日）
 * @param {string|Date} dateStr - 日期字符串或Date对象
 * @returns {string} 中文日期字符串
 */
export function formatChineseDate(dateStr) {
  if (!dateStr) return '-'
  
  const date = new Date(dateStr)
  if (isNaN(date.getTime())) return '-'
  
  const year = date.getFullYear()
  const month = date.getMonth() + 1
  const day = date.getDate()
  
  return `${year}年${month}月${day}日`
}

/**
 * 检查日期是否有效
 * @param {string|Date} dateStr - 日期字符串或Date对象
 * @returns {boolean} 是否有效
 */
export function isValidDate(dateStr) {
  if (!dateStr) return false
  const date = new Date(dateStr)
  return !isNaN(date.getTime())
}
