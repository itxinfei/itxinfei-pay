/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：用户登录 / 注册 / 验证码 / 商户信息接口
 */
import request from '@/utils/request'
import { useUserStore } from '@/store/modules/user'

// 登录
export const login = (data: URLSearchParams) =>
  request({
    url: 'uaa/oauth/token',
    method: 'post',
    data
  })

// 登录 - 校验 token
export const checkToken = (data: URLSearchParams) =>
  request({
    url: 'uaa/oauth/check_token',
    method: 'post',
    data
  })

// 注册
export const registryData = (data: Record<string, unknown>) =>
  request({
    url: '/merchant/merchants/register',
    method: 'post',
    data
  })

// 注册时获取验证码
export const getMsgCode = (phone: string) =>
  request({
    url: `merchant/sms?phone=${phone}`,
    method: 'get'
  })

// 登录时获取验证码
export const getLoginCode = (phone: string) =>
  request({
    url: `/user/getMessage?phone=${phone}`,
    method: 'get'
  })

// 查询商户下的应用列表
export const getAppList = (appId: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/${appId}/app-list?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 根据租户获取商户信息
export const getMsgFromTenement = (tenantId: number) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/${tenantId}/tenant-merchant?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 获取多个租户对应的多个商户信息
export const getMsgsFromTenements = () => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/tenants-merchants?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}
