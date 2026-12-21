/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：权限指令 v-has，按钮级权限控制
 */
import type { App, DirectiveBinding } from 'vue'
import { useUserStore } from '@/store/modules/user'

// 权限检查方法
const hasPermission = (value: string): boolean => {
  const userStore = useUserStore()
  return userStore.buttons.includes(value)
}

// 权限指令
const hasDirective: Record<string, (el: HTMLElement, binding: DirectiveBinding<string>) => void> = {
  inserted(el: HTMLElement, binding: DirectiveBinding<string>) {
    if (!hasPermission(binding.value)) {
      if (el && el.parentNode) {
        el.parentNode.removeChild(el)
      }
    }
  }
}

export function setupDirectives(app: App) {
  app.directive('has', hasDirective)
}
