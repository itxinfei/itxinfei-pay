/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：服务类型管理路由模块
 */
import type { RouteRecordRaw } from 'vue-router'
import Layout from '@/layout/index.vue'

const serveRoutes: RouteRecordRaw = {
  path: '/serve',
  component: Layout,
  redirect: '/serve/index',
  meta: {
    code: 'sj_o_sys',
    title: '服务类型管理',
    icon: 'form'
  },
  children: [
    {
      path: 'serve',
      component: () => import('@/views/serve/serve.vue'),
      meta: {
        code: 'sj_o_service_type',
        title: '服务类型管理',
        icon: 'table'
      }
    },
    {
      path: 'index',
      component: () => import('@/views/serve/index.vue')
    }
  ]
}

export default serveRoutes
