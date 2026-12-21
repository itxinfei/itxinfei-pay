/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：财务 / 资质认证接口
 */
import request from '@/utils/request'
import { useUserStore } from '@/store/modules/user'

// 证件上传
export const upload = (data: FormData) => {
  const userStore = useUserStore()
  return request({
    url: `/zuul/merchant/upload?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 商户个人认证资料保存（申请）
export const setApprove = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/save?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 根据租户获取商户信息
export const getList = () => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}
