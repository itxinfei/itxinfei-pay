/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：支付应用管理接口
 */
import request from '@/utils/request'
import { useUserStore } from '@/store/modules/user'

// 创建应用
export const createApp = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 获取商户下应用列表
export const getAppList = () => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 修改应用
export const updateApp = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps?tenantId=${userStore.tenantId}`,
    method: 'put',
    data
  })
}

// 获取某应用，根据应用的业务主键 appId
export const getAppFromId = (appId: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${appId}?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 商户生成应用二维码
export const createCode = (appId: number, totalAmount: number) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${appId}?tenantId=${userStore.tenantId}&totalAmount=${totalAmount}`,
    method: 'get'
  })
}

// 查询 app 下绑定的服务类型（平台支付渠道）
export const getServiceType = (appId: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${appId}/platform-channels?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 为应用绑定平台支付渠道
export const boundRoad = (appId: string, platformChannelCodes: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${appId}/platform-channels?tenantId=${userStore.tenantId}&platformChannelCodes=${platformChannelCodes}`,
    method: 'post'
  })
}

// 商户修改某应用的 Webhooks
export const updateWebhooks = (data: Record<string, unknown>, id: string, notifyUrl: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${id}/notify-url/${notifyUrl}?tenantId=${userStore.tenantId}`,
    method: 'put',
    data
  })
}

// 为应用解绑平台支付渠道
export const delPayChannel = (appId: string, platformChannelCode: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${appId}/platform-channels/${platformChannelCode}?tenantId=${userStore.tenantId}`,
    method: 'DELETE'
  })
}

// 生成商户应用门店二维码
export const getStoresDataCode = (appId: string, storeId: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${appId}/stores/${storeId}/app-store-qrcode?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 查询应用是否绑定了某个服务类型
export const searchIsBindService = (appId: string, platformChannel: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/apps/platformchannels?tenantId=${userStore.tenantId}&appId=${appId}&platformChannel=${platformChannel}`,
    method: 'get'
  })
}

// 某商户下所有应用的交易汇总
export const getDealCollect = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/transactions?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 商户下所有交易按照应用分类汇总
export const getAllDealFromAppType = () => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/transactions/apps?tenantId=${userStore.tenantId}`,
    method: 'post'
  })
}

// 商户下所有交易按渠道汇总
export const getAllDealFromChannel = () => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/transactions/channels?tenantId=${userStore.tenantId}`,
    method: 'post'
  })
}

// 查询某个订单交易明细
export const getOrderDeal = (data: Record<string, unknown>, tradeNumber: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/transactions/${tradeNumber}?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// B 扫 C 支付接口
export const BscanC = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/createOrderBCscanPay?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 获取客户端信息，展示开启的支付
export const getPayParams = (appId: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/clientdetails/${appId}?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 生成 C 扫 B 二维码
export const getCsaoBCode = (appId: string, storeId: string, body: string, totalAmount: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/apps/${appId}/stores/${storeId}/order-qrcode?tenantId=${userStore.tenantId}&body=${body}&totalAmount=${totalAmount}`,
    method: 'get'
  })
}

// 应用财务对账
export const useMoney = () => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/reconciliations?tenantId=${userStore.tenantId}`,
    method: 'post'
  })
}

// 查询商户某天订单交易明细
export const useMoneyDetail = (transactionTime: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/merchants/transactiondetails?tenantId=${userStore.tenantId}&transactionTime=${transactionTime}`,
    method: 'post'
  })
}
