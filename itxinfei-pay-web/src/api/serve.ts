/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：支付渠道查询接口
 */
import request from '@/utils/request'
import { useUserStore } from '@/store/modules/user'

// 支付渠道查询
export const channelList = () => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/paychannels/list?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}
