/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：nprogress 第三方库类型声明（库本身未提供 .d.ts）
 */
declare module 'nprogress' {
  interface NProgressOptions {
    speed?: number
    minimum?: number
    showSpinner?: boolean
    trickle?: boolean
    trickleSpeed?: number
    position?: 'absolute' | 'fixed'
    parent?: string
    zIndex?: number
    overtime?: number
  }

  interface NProgress {
    start(): void
    set(n: number): void
    incr(): void
    done(): void
    remove(): void
    configure(options: NProgressOptions): void
    isStarted(): boolean
    isFinished(): boolean
  }

  const NProgress: NProgress
  export default NProgress
}

declare module 'nprogress/nprogress.css'
