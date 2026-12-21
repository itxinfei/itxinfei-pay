/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：路由配置，静态路由 + 动态路由模块
 */
import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import Layout from '@/layout/index.vue'
import financeRouter from './modules/finance'
import payRouter from './modules/pay'
import organizationRouter from './modules/organization'
import firmRouter from './modules/firm'
import serveRouter from './modules/serve'
import systemRouter from './modules/system'
import billRouter from './modules/bill'

/**
 * 静态路由
 */
export const constantRoutes: RouteRecordRaw[] = [
  {
    path: '/login',
    component: () => import('@/views/login/index.vue'),
    meta: { hidden: true, title: '心飞聚付' }
  },
  {
    path: '/operationLogin',
    component: () => import('@/views/backlogin/index.vue'),
    meta: { hidden: true, title: '心飞聚付' }
  },
  {
    path: '/404',
    component: () => import('@/views/404.vue'),
    meta: { hidden: true }
  },
  {
    path: '/',
    component: () => import('@/views/workbench/index.vue'),
    meta: { hidden: true, title: '工作台' }
  }
]

/**
 * 动态路由
 */
export const asyncRoutes: RouteRecordRaw[] = [
  financeRouter,
  payRouter,
  organizationRouter,
  firmRouter,
  serveRouter,
  systemRouter,
  billRouter,
  {
    path: '/:pathMatch(.*)*',
    redirect: '/404',
    meta: { hidden: true }
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior: (to, from, savedPosition) => {
    if (savedPosition) {
      return savedPosition
    }
    return { top: 0, left: 0 }
  },
  routes: constantRoutes
})

/**
 * 重置路由
 */
export function resetRouter() {
  const newRouter = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: constantRoutes
  })
  ;(router as unknown as { matcher: unknown }).matcher = (newRouter as unknown as { matcher: unknown }).matcher
}

export default router
