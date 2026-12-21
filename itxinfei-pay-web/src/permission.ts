/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：路由守卫，处理登录态、动态路由生成
 */
import router from './router'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/modules/user'
import { usePermissionStore } from './store/modules/permission'

NProgress.configure({ showSpinner: false })

const whiteList = ['/login', '/operationLogin']

router.beforeEach(async (to, _from, next) => {
  NProgress.start()

  const userStore = useUserStore()
  if (userStore.token) {
    if (to.path === '/login') {
      next()
      NProgress.done()
    } else if (to.path === '/operationLogin') {
      next()
      NProgress.done()
    } else {
      if (!userStore.hasLoaded) {
        try {
          await userStore.getUserInfo()
          const menus = userStore.menus
          if (menus !== undefined) {
            const permissionStore = usePermissionStore()
            const dynamicRoutes = permissionStore.generateRoutes(menus)
            dynamicRoutes.forEach((route) => {
              router.addRoute(route)
            })
          }
          // Hack: 确保 addRoute 完成后重新导航
          next({ ...to, replace: true })
        } catch (err) {
          userStore.resetToken()
          ElMessage.error(err instanceof Error ? err.message : 'Has Error')
          next(`/login?redirect=${to.path}`)
          NProgress.done()
        }
      } else {
        next()
      }
    }
  } else {
    if (whiteList.indexOf(to.path) !== -1) {
      next()
    } else {
      next(`/login?redirect=${to.path}`)
      NProgress.done()
    }
  }
})

router.afterEach((to) => {
  NProgress.done()
  document.title = to.meta.title as string
})
