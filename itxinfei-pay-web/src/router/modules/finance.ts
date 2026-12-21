/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：账户管理路由模块
 */
import type { RouteRecordRaw } from 'vue-router'
import Layout from '@/layout/index.vue'

const financeRoutes: RouteRecordRaw = {
  path: '/finance',
  component: Layout,
  redirect: '/finance/index',
  meta: {
    code: 'sj_m_account',
    title: '账户管理',
    icon: 'form'
  },
  children: [
    {
      path: 'index',
      component: () => import('@/views/finance/index.vue'),
      meta: {
        code: 'sj_m_account_list',
        title: '账户中心',
        icon: 'table'
      }
    },
    {
      path: 'approve',
      component: () => import('@/views/finance/approve.vue'),
      meta: {
        code: 'sj_m_enterprise_auth',
        title: '资质申请',
        icon: 'table'
      }
    }
  ]
}

export default financeRoutes
