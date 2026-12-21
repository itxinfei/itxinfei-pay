/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：Vite 环境类型声明
 */
/// <reference types="vite/client" />

interface ImportMetaEnv {
  readonly VITE_BASE_API?: string
}

interface ImportMeta {
  readonly env: ImportMetaEnv
}
