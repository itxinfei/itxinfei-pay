/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：User store，管理登录态、租户、菜单权限
 */
import { ref } from 'vue'
import { defineStore } from 'pinia'
import { login as loginApi, checkToken as checkTokenApi } from '@/api/users'
import { getToken, setToken, removeToken, setTenantId, getTenantId } from '@/utils/cookies'

export interface UserState {
  token: string
  name: string
  avatar: string
  introduction: string
  roles: string[]
  userId: number
  tenantId: number
  userName: string
  mobile: string
  menus: string[]
  buttons: string[]
  hasLoaded: boolean
  codes: string[]
}

// check_token 返回的 payload 结构
interface CheckTokenPayload {
  [tenantId: string]: {
    user_authorities: Record<string, string[]>
  }
}

interface CheckTokenResponse {
  access_token?: string
  user_name?: string
  mobile?: string
  client_id?: string
  payload?: CheckTokenPayload
}

interface LoginResponse {
  access_token: string
}

export const useUserStore = defineStore('user', () => {
  const token = ref(getToken() || '')
  const name = ref('')
  const avatar = ref('')
  const introduction = ref('')
  const roles = ref<string[]>([])
  const userId = ref(0)
  const tenantId = ref(getTenantId())
  const userName = ref('')
  const mobile = ref('')
  const menus = ref<string[]>([])
  const buttons = ref<string[]>([])
  const hasLoaded = ref(false)
  const codes = ref<string[]>([])

  // 组装 OAuth 登录参数
  function buildLoginParams(clientId: string, clientSecret: string, usernames: string, password: string, authType: string, payload?: Record<string, unknown>) {
    const params = new URLSearchParams()
    params.append('client_id', clientId)
    params.append('client_secret', clientSecret)
    params.append('grant_type', 'password')
    params.append('password', password)
    const username = payload
      ? { username: usernames, authenticationType: authType, payload }
      : { username: usernames, authenticationType: authType }
    params.append('username', JSON.stringify(username))
    return params
  }

  // 从 check_token 响应中提取首个租户 ID
  function extractTenantIds(responses: CheckTokenResponse): string[] {
    const arr: string[] = []
    if (responses.payload) {
      for (const item in responses.payload) {
        arr.push(item)
      }
    }
    return arr
  }

  async function login(userInfo: { usernames: string; password: string }) {
    const usernames = userInfo.usernames.trim()
    const params = buildLoginParams('merchant-platform', '123456', usernames, userInfo.password, 'password')
    const res = (await loginApi(params)) as unknown as LoginResponse
    const param = new URLSearchParams()
    param.append('token', res.access_token)
    const responses = (await checkTokenApi(param)) as unknown as CheckTokenResponse
    const arr = extractTenantIds(responses)

    setToken(res.access_token)
    setTenantId(Number(arr[0]))
    localStorage.setItem('username', responses.user_name || '')
    localStorage.setItem('mobile', responses.mobile || '')
    token.value = res.access_token
    tenantId.value = Number(arr[0])
  }

  async function operationLogin(userInfo: { usernames: string; password: string }) {
    const usernames = userInfo.usernames.trim()
    const params = buildLoginParams('operation-platform', '123456', usernames, userInfo.password, 'password')
    const res = (await loginApi(params)) as unknown as LoginResponse
    const param = new URLSearchParams()
    param.append('token', res.access_token)
    const responses = (await checkTokenApi(param)) as unknown as CheckTokenResponse
    const arr = extractTenantIds(responses)

    setToken(res.access_token)
    setTenantId(Number(arr[0]))
    localStorage.setItem('username', responses.user_name || '')
    localStorage.setItem('mobile', responses.mobile || '')
    token.value = res.access_token
    tenantId.value = Number(arr[0])
  }

  async function logins(userInfo: { phone: string; code: string; smsKey: string }) {
    const phone = userInfo.phone.trim()
    const params = buildLoginParams('merchant-platform', '123456', phone, userInfo.code, 'sms', { smsKey: userInfo.smsKey })
    const res = (await loginApi(params)) as unknown as LoginResponse
    const param = new URLSearchParams()
    param.append('token', res.access_token)
    const responses = (await checkTokenApi(param)) as unknown as CheckTokenResponse
    const arr = extractTenantIds(responses)

    setToken(res.access_token)
    setTenantId(Number(arr[0]))
    localStorage.setItem('username', responses.user_name || '')
    localStorage.setItem('mobile', responses.mobile || '')
    token.value = res.access_token
    tenantId.value = Number(arr[0])
  }

  function resetToken() {
    removeToken()
    token.value = ''
    roles.value = []
    userId.value = 0
  }

  async function getUserInfo() {
    roles.value = ['11']
    const cookieToken = getToken()
    if (!cookieToken) {
      throw Error('GetUserInfo: token is undefined!')
    }
    const param = new URLSearchParams()
    param.append('token', cookieToken)
    const responses = (await checkTokenApi(param)) as unknown as CheckTokenResponse
    const arr = extractTenantIds(responses)

    let authorities: string[] = []
    if (responses.client_id === 'merchant-platform') {
      authorities = responses.payload?.[arr[0]]?.user_authorities.r_001 || []
    } else {
      authorities = responses.payload?.[arr[0]]?.user_authorities.r_sj_operation_admin || []
    }

    menus.value = authorities
    buttons.value = ['P001001001', 'P001001002', 'P001001003', 'P001001004']
    hasLoaded.value = true
  }

  async function logout() {
    if (token.value === '') {
      throw Error('LogOut: token is undefined!')
    }
    removeToken()
    token.value = ''
    // 清除所有 cookie
    document.cookie.split(';').forEach((item) => {
      const key = item.split('=')[0]?.trim()
      if (key) {
        document.cookie = `${key}=; expires=Thu, 01 Jan 1970 00:00:00 GMT; path=/`
      }
    })
    // 清除所有 Local Storage
    localStorage.clear()
    location.reload()
  }

  return {
    token, name, avatar, introduction, roles, userId, tenantId, userName, mobile,
    menus, buttons, hasLoaded, codes,
    login, operationLogin, logins, resetToken, getUserInfo, logout
  }
})
