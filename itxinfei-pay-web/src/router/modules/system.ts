/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：系统管理路由模块
 */
import type { RouteRecordRaw } from 'vue-router'
import Layout from '@/layout/index.vue'

const systemRoutes: RouteRecordRaw = {
  path: '/system',
  component: Layout,
  redirect: '/system/index',
  meta: {
    code: 'sj_o_account',
    title: '系统管理',
    icon: 'form'
  },
  children: [
    {
      path: 'index',
      component: () => import('@/views/system/index.vue'),
      meta: {
        code: 'sj_o_role_list',
        title: '角色管理',
        icon: 'table'
      }
    },
    {
      path: 'serve',
      component: () => import('@/views/system/serve.vue'),
      meta: {
        code: 'sj_o_admin_list',
        title: '管理员管理',
        icon: 'table'
      }
    }
  ]
}

export default systemRoutes
