/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：Permission store，根据菜单权限动态生成路由
 */
import { ref } from 'vue'
import { defineStore } from 'pinia'
import type { RouteRecordRaw } from 'vue-router'
import { asyncRoutes, constantRoutes } from '@/router'

const hasPermission = (menus: string[], route: RouteRecordRaw): boolean => {
  if (route.meta && route.meta.code) {
    return menus.includes(route.meta.code as string)
  }
  return true
}

export const filterAsyncRoutes = (routes: RouteRecordRaw[], menus: string[]): RouteRecordRaw[] => {
  const res: RouteRecordRaw[] = []
  routes.forEach((route) => {
    const r = { ...route }
    if (hasPermission(menus, r)) {
      if (r.children) {
        r.children = filterAsyncRoutes(r.children, menus)
      }
      res.push(r)
    }
  })
  return res
}

export const usePermissionStore = defineStore('permission', () => {
  const routes = ref<RouteRecordRaw[]>([])
  const dynamicRoutes = ref<RouteRecordRaw[]>([])

  function generateRoutes(menus: string[]) {
    const accessedRoutes = filterAsyncRoutes(asyncRoutes, menus)
    routes.value = constantRoutes.concat(accessedRoutes)
    dynamicRoutes.value = accessedRoutes
    return accessedRoutes
  }

  return { routes, dynamicRoutes, generateRoutes }
})
