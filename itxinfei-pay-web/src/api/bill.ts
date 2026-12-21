/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：往来对账接口
 */
import request from '@/utils/request'

// 往来对账
export const useMoney = () =>
  request({
    url: `/operation/m/reconciliations`,
    method: 'post'
  })

// 运营平台交易明细查询
export const useMoneyDetail = (transactionTime: string) =>
  request({
    url: `/operation/m/transactiondetails?transactionTime=${transactionTime}`,
    method: 'post'
  })
