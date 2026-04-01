import { formatDistance } from 'date-fns'
import { DIFFICULTY_COLORS, VERDICT_COLORS } from './constants'

/**
 * Utility helper functions for common operations.
 */

export const formatDate = (date) => {
  if (!date) return ''
  return formatDistance(new Date(date), new Date(), { addSuffix: true })
}

export const getDifficultyColor = (difficulty) => {
  return DIFFICULTY_COLORS[difficulty] || '#a0a0a0'
}

export const getVerdictColor = (verdict) => {
  return VERDICT_COLORS[verdict] || '#a0a0a0'
}

export const truncateString = (str, length = 50) => {
  if (!str) return ''
  return str.length > length ? str.substring(0, length) + '...' : str
}

export const generateSlugFromTitle = (title) => {
  return title
    .toLowerCase()
    .replace(/[^\w\s-]/g, '')
    .replace(/\s+/g, '-')
    .replace(/-+/g, '-')
    .trim('-')
}

export const formatAcceptanceRate = (rate) => {
  if (!rate) return '0.0%'
  return Math.min(100, Math.max(0, rate)).toFixed(1) + '%'
}

export const getErrorMessage = (error) => {
  if (error.response?.data?.message) {
    return error.response.data.message
  }
  if (error.message) {
    return error.message
  }
  return 'An unexpected error occurred'
}

export const debounce = (func, delay) => {
  let timeoutId
  return (...args) => {
    clearTimeout(timeoutId)
    timeoutId = setTimeout(() => func(...args), delay)
  }
}

export const formatRuntime = (ms) => {
  if (!ms) return '0ms'
  return `${ms}ms`
}

export const getInitials = (username) => {
  if (!username) return 'U'
  return username
    .split(' ')
    .map((n) => n[0])
    .join('')
    .toUpperCase()
    .substring(0, 2)
}

