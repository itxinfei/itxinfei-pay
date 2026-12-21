/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：组织管理路由模块
 */
import type { RouteRecordRaw } from 'vue-router'
import Layout from '@/layout/index.vue'

const organizationRoutes: RouteRecordRaw = {
  path: '/organization',
  component: Layout,
  redirect: '/organization/index',
  meta: {
    code: 'sj_m_organization',
    title: '组织管理',
    icon: 'form'
  },
  children: [
    {
      path: 'index',
      component: () => import('@/views/organization/index.vue'),
      meta: {
        code: 'sj_m_store_list',
        title: '门店管理',
        icon: 'table'
      }
    },
    {
      path: 'member',
      component: () => import('@/views/organization/member.vue'),
      meta: {
        code: 'sj_m_staff_list',
        title: '成员管理',
        icon: 'table'
      }
    }
  ]
}

export default organizationRoutes
