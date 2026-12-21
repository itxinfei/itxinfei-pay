/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：Axios 请求封装，统一注入 token / tenantId，处理 401
 */
import axios, { type AxiosInstance, type AxiosRequestConfig } from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getToken, removeToken } from '@/utils/cookies'
import { useUserStore } from '@/store/modules/user'

const service = axios.create({
  baseURL: import.meta.env.VITE_BASE_API || '/',
  timeout: 120000
})

service.defaults.headers.post['Content-Type'] = 'application/json'

// Request interceptors
service.interceptors.request.use(
  (config) => {
    const userStore = useUserStore()
    if (userStore.token) {
      config.headers['Authorization'] = 'Bearer ' + userStore.token
      config.headers['tenantId'] = userStore.tenantId
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// Response interceptors
service.interceptors.response.use(
  (response) => {
    let status = response.status
    if (status !== 200) {
      // 401: token 过期，弹出确认框后重置登录态
      if (status === 401) {
        ElMessageBox.confirm(response.data.errMessage || '登录已过期', '退出', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          const userStore = useUserStore()
          userStore.resetToken()
          location.reload()
        })
      }
      return Promise.reject(new Error('Error'))
    }
    // 业务层直接返回 data，与原 Vue2 调用方保持一致
    return response.data
  },
  (error) => {
    const status = error.response?.status
    if (status === 401 || status === 500) {
      ElMessage({
        message: error.response.data.errMessage || error.message,
        type: 'error',
        duration: 5 * 1000
      })
    } else {
      ElMessage({
        message: error.message,
        type: 'error',
        duration: 5 * 1000
      })
    }
    return Promise.reject(error)
  }
)

// 统一请求方法，与原 request({ url, method, data }) 签名兼容
export default function request<T = unknown>(config: AxiosRequestConfig): Promise<T> {
  return service(config) as unknown as Promise<T>
}
