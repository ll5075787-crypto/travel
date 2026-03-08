import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json; charset=UTF-8'
  }
})

export const getRoutes = () => api.get('/routes')
export const getRouteById = (id) => api.get(`/routes/${id}`)
export const getGuides = () => api.get('/guides')
export const getGuideById = (id) => api.get(`/guides/${id}`)
export const getGuidesByRoute = (routeId) => api.get(`/guides/route/${routeId}`)
export const getCommentsByGuide = (guideId) => api.get(`/comments/guide/${guideId}`)
export const createComment = (data) => api.post('/comments', data)
