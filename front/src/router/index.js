import Vue from 'vue'
import VueRouter from 'vue-router'
import store from '@/store'
import { getToken } from '@/utils/auth'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/Home.vue')
  },
  {
    path: '/articles',
    name: 'ArticleList',
    component: () => import('@/views/article/ArticleList.vue')
  },
  {
    path: '/article/:id',
    name: 'ArticleDetail',
    component: () => import('@/views/article/ArticleDetail.vue')
  },
  {
    path: '/videos',
    name: 'VideoList',
    component: () => import('@/views/video/VideoList.vue')
  },
  {
    path: '/video/:id',
    name: 'VideoDetail',
    component: () => import('@/views/video/VideoDetail.vue')
  },
  {
    path: '/knowledge-graph',
    name: 'KnowledgeGraph',
    component: () => import('@/views/knowledge/KnowledgeGraph.vue')
  },
  {
    path: '/knowledge-graph/:id',
    name: 'KnowledgeGraphDetail',
    component: () => import('@/views/knowledge/KnowledgeGraph.vue')
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/user/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/user/Register.vue')
  },
  {
    path: '/profile',
    name: 'Profile',
    component: () => import('@/views/user/Profile.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/admin',
    component: () => import('@/views/admin/AdminLayout.vue'),
    meta: { requiresAuth: true, requiresAdmin: true },
    children: [
      {
        path: '',
        redirect: '/admin/knowledge-graph'
      },
      {
        path: '/kgbuilder',
        name: 'KgBuilder',
        component: () => import('@/views/kgbuilder/index.vue'),
        meta: { requiresAuth: true }
      },
      // {
      //   path: 'dashboard',
      //   name: 'AdminDashboard',
      //   component: () => import('@/views/admin/Dashboard.vue')
      // },
      {
        path: 'knowledge-graph',
        name: 'KnowledgeGraphManagement',
        component: () => import('@/views/admin/KnowledgeGraphManagement.vue')
      },
      {
        path: 'banners',
        name: 'BannerManagement',
        component: () => import('@/views/admin/BannerManagement.vue')
      },
      {
        path: 'categories',
        name: 'CategoryManagement',
        component: () => import('@/views/admin/CategoryManagement.vue')
      },
      {
        path: 'articles',
        name: 'ArticleManagement',
        component: () => import('@/views/admin/ArticleManagement.vue')
      },
      {
        path: 'article/add',
        name: 'ArticleAdd',
        component: () => import('@/views/admin/ArticleAdd.vue')
      },
      {
        path: 'article/edit/:id',
        name: 'ArticleEdit',
        component: () => import('@/views/admin/ArticleAdd.vue')
      },
      {
        path: 'videos',
        name: 'VideoManagement',
        component: () => import('@/views/admin/VideoManagement.vue')
      },
      {
        path: 'video/add',
        name: 'VideoAdd',
        component: () => import('@/views/admin/VideoAdd.vue')
      },
      {
        path: 'video/edit/:id',
        name: 'VideoEdit',
        component: () => import('@/views/admin/VideoAdd.vue')
      },
      {
        path: 'comments',
        name: 'CommentManagement',
        component: () => import('@/views/admin/CommentManagement.vue')
      },
      {
        path: 'users',
        name: 'UserManagement',
        component: () => import('@/views/admin/UserManagement.vue')
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = getToken()
  const isLoggedIn = store.getters.isLoggedIn
  const isAdmin = store.getters.isAdmin

  if (to.meta.requiresAuth && !isLoggedIn) {
    // 需要登录但未登录，跳转到登录页
    next('/login')
  } else if (to.meta.requiresAdmin && !isAdmin) {
    // 需要管理员权限但不是管理员，跳转到首页
    next('/')
  } else if (to.path === '/login' && isLoggedIn) {
    // 已登录用户访问登录页，跳转到首页
    next('/')
  } else {
    next()
  }
})

export default router
