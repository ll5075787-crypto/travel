import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/', component: () => import('../views/Home.vue'), name: 'Home' },
  { path: '/routes', component: () => import('../views/Routes.vue'), name: 'Routes' },
  { path: '/guide/:id', component: () => import('../views/GuideDetail.vue'), name: 'GuideDetail' }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
