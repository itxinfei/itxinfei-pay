/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：组织管理接口（门店、员工、角色）
 */
import request from '@/utils/request'
import { useUserStore } from '@/store/modules/user'

// 分页条件查询商户下门店
export const getStoresData = (pageNo: number, pageSize: number, data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/stores/merchants/page?pageNo=${pageNo}&pageSize=${pageSize}&tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 删除某门店
export const delStore = (id: number) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/stores/${id}?tenantId=${userStore.tenantId}`,
    method: 'delete'
  })
}

// 修改某门店信息
export const updateStore = (data: Record<string, unknown>, staffIds: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/stores?tenantId=${userStore.tenantId}&staffIds=${staffIds}`,
    method: 'put',
    data
  })
}

// 查询某个门店的信息
export const searchStore = (id: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/stores/${id}?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 分页查询商户下员工
export const getMemberData = (pageNo: number, pageSize: number, data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/staffs/page?pageNo=${pageNo}&pageSize=${pageSize}&tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 查询某个员工的信息
export const searchMemberData = (id: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/staffs/${id}?tenantId=${userStore.tenantId}`,
    method: 'get'
  })
}

// 删除某个员工的信息
export const delMember = (id: number) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/staffs/${id}?tenantId=${userStore.tenantId}`,
    method: 'delete'
  })
}

// 修改员工信息
export const updateMember = (data: Record<string, unknown>, roleCodes: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/staffs?tenantId=${userStore.tenantId}&roleCodes=${roleCodes}`,
    method: 'put',
    data
  })
}

// 在某商户下创建员工和账号
export const createMember = (data: Record<string, unknown>, roleCodes: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/staffs?tenantId=${userStore.tenantId}&roleCodes=${roleCodes}`,
    method: 'post',
    data
  })
}

// 在某商户下新增门店，并设置管理员
export const createStore = (data: Record<string, unknown>, staffIds: string) => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/stores?tenantId=${userStore.tenantId}&staffIds=${staffIds}`,
    method: 'post',
    data
  })
}

// 查询某租户下角色（不分页，不包含权限）
export const getRole = () => {
  const userStore = useUserStore()
  return request({
    url: `/merchant/my/roles/tenants/${userStore.tenantId}`,
    method: 'get'
  })
}
