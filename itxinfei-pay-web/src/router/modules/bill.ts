/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：账户管理路由模块
 */
import type { RouteRecordRaw } from 'vue-router'
import Layout from '@/layout/index.vue'

const billRoutes: RouteRecordRaw = {
  path: '/bill',
  component: Layout,
  redirect: '/bill/index',
  meta: {
    code: 'sj_o_account',
    title: '账户管理',
    icon: 'form'
  },
  children: [
    {
      path: 'index',
      component: () => import('@/views/bill/index.vue'),
      meta: {
        code: 'sj_o_account_check',
        title: '往来对账',
        icon: 'table'
      }
    },
    {
      path: 'unuse',
      component: () => import('@/views/bill/unuse.vue')
    }
  ]
}

export default billRoutes
