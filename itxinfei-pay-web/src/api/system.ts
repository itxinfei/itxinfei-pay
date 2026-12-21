/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：系统管理接口（管理员、角色）
 */
import request from '@/utils/request'
import { useUserStore } from '@/store/modules/user'

// 新建管理员
export const createAdmin = (data: Record<string, unknown>) =>
  request({
    url: '/operation/m/administrators',
    method: 'post',
    data
  })

// 修改管理员
export const updataAdmin = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/administrators?tenantId=${userStore.tenantId}`,
    method: 'put',
    data
  })
}

// 分页查询管理员信息
export const getAdminList = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/administrators/page?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 查询某个管理员信息
export const searchAdmin = (username: string) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/administrators/${username}?tenantId=${userStore.tenantId}`,
    method: 'post'
  })
}

// 删除某管理员
export const delAdmin = (username: string) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/administrators/${username}?tenantId=${userStore.tenantId}`,
    method: 'post'
  })
}

// 新建角色
export const createRoles = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/roles?tenantId=${userStore.tenantId}`,
    method: 'post',
    data
  })
}

// 修改角色
export const updataRoles = (data: Record<string, unknown>) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/roles?tenantId=${userStore.tenantId}`,
    method: 'put',
    data
  })
}

// 分页查询角色信息
export const getRolesList = (data: Record<string, unknown>, roleCode: string) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/roles/page?tenantId=${userStore.tenantId}&roleCode=${roleCode}`,
    method: 'post',
    data
  })
}

// 为角色分配权限
export const searchRoles = () => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/roles/privileges?tenantId=${userStore.tenantId}`,
    method: 'post'
  })
}

// 删除某角色
export const delRoles = (roleCode: string) => {
  const userStore = useUserStore()
  return request({
    url: `/operation/m/roles/${roleCode}?tenantId=${userStore.tenantId}`,
    method: 'post'
  })
}
