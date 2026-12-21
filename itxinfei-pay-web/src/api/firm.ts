/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：企业管理接口（商户审核、商户列表、员工）
 */
import request from '@/utils/request'
import { useUserStore } from '@/store/modules/user'

// 商户个人认证审核
export const OneApprove = (auditStatus: number, id: string) =>
  request({
    url: `/operation/m/merchants/audit/${auditStatus}?merchantId=${id}`,
    method: 'post'
  })

// 商户列表
export const storeList = (data: Record<string, unknown>, pageNo: number, pageSize: number) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/merchants/page?pageNo=${pageNo}&pageSize=${pageSize}&tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 根据商户获取商户信息
export const getMsgFromMer = (id: string) =>
  request({
    url: `/operation/m/merchants?id=${id}`,
    method: 'get'
  })

// 查询某个员工的信息
export const SearchMsg = (id: string) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/staffs/${id}?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 删除某员工
export const delMember = (id: string) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/staffs/${id}?tenantId=${userStore.tenantId}`,
    method: 'DELETE'
  })
}

// 分页条件查询会员信息
export const getMemberMsg = (pageNo: number, pageSize: number) =>
  request({
    url: `/operation/m/staffs/page?pageNo=${pageNo}&pageSize=${pageSize}`,
    method: 'get'
  })

// 删除某商户
export const delMerchants = (id: string) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/merchants?merchantId=${userStore.tenantId}`,
    method: 'DELETE'
  })
}
