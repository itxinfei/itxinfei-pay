/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：商户登录页（账户密码 / 手机号验证码 / 注册）
 */
<template>
  <div class="login-container">
    <div class="loginbox">
      <div class="rights" v-if="!isRegistry">
        <p class="title">
          <span :class="!flag ? 'active' : ''" class="username" @click="goAccount">账户密码登录</span>
          <span class="tel" :class="flag ? 'active' : ''" @click="goPhone">手机号登录</span>
        </p>

        <el-form
          v-if="!flag"
          ref="loginFormRef"
          :model="loginForm"
          class="login-form"
          autocomplete="on"
          label-position="left"
        >
          <el-form-item prop="username">
            <el-input
              ref="usernameRef"
              name="username"
              v-model="loginForm.usernames"
              type="text"
              autocomplete="on"
              placeholder="手机号/用户名"
            />
          </el-form-item>

          <el-form-item prop="password">
            <el-input
              :key="passwordType"
              ref="passwordRef"
              :type="passwordType"
              v-model="loginForm.password"
              placeholder="请输入密码"
              name="password"
              autocomplete="on"
              @keyup.enter="handleLogin"
            />
          </el-form-item>

          <el-button
            type="primary"
            class="login-btn"
            @click.prevent="handleLogin"
          >
            登录
          </el-button>
        </el-form>

        <el-form
          v-if="flag"
          ref="loginFormRef"
          :model="loginForm"
          class="login-form"
          autocomplete="on"
          label-position="left"
        >
          <el-form-item prop="username">
            <el-input
              ref="usernameRef"
              name="username"
              v-model="loginForms.phone"
              type="text"
              autocomplete="on"
              placeholder="请输入手机号"
            />
          </el-form-item>

          <el-form-item prop="password">
            <el-input
              :key="passwordType"
              ref="passwordRef"
              :type="passwordType"
              v-model="loginForms.code"
              placeholder="请输入验证码"
              name="password"
              autocomplete="on"
            />
            <span class="getCodes" @click="getCodes">{{ codes }}</span>
          </el-form-item>

          <el-button
            type="primary"
            class="login-btn"
            @click.prevent="handleLogins"
          >
            登录
          </el-button>
        </el-form>

        <p class="bottom" v-if="!isRegistry"><span @click="registry">注册账号</span></p>
      </div>

      <div class="registryFrom" v-if="isRegistry">
        <p class="registrys">注册账户</p>
        <el-form
          label-position="left"
        >
          <el-form-item>
            <el-input
              v-model="registryForm.username"
              type="text"
              placeholder="请输入用户名"
            />
          </el-form-item>

          <el-form-item>
            <el-input
              v-model="registryForm.password"
              placeholder="请输入密码"
              type="password"
            />
          </el-form-item>

          <el-form-item>
            <el-input
              v-model="registryForm.mobile"
              placeholder="请输入手机号"
            />
          </el-form-item>

          <el-form-item>
            <el-input
              v-model="registryForm.verifiyCode"
              placeholder="请输入验证码"
            />
            <span class="getCode" @click="getCode">{{ content }}</span>
          </el-form-item>

          <el-button
            type="primary"
            class="login-btn"
            @click.prevent="goRegistry"
          >
            注册
          </el-button>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onUnmounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, type FormInstance, type InputInstance } from 'element-plus'
import { login, getLoginCode, getMsgCode, registryData } from '@/api/users'
import { useUserStore } from '@/store/modules/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const loginFormRef = ref<FormInstance>()
const usernameRef = ref<InputInstance>()
const passwordRef = ref<InputInstance>()

const loginForm = ref({
  usernames: '',
  password: ''
})

const loginForms = ref({
  phone: '',
  code: '',
  smsKey: ''
})

const registryForm = ref({
  mobile: '',
  username: '',
  password: '',
  verifiykey: '',
  verifiyCode: ''
})

const passwordType = ref('password')
const loading = ref(false)
const redirect = ref<string>('')
const flag = ref(false)
const isRegistry = ref(false)
const content = ref('获取验证码')
const codes = ref('获取验证码')
const canClick = ref(true)
const totalTime = ref(60)
const canClicks = ref(true)
const totalTimes = ref(60)

let cloak: ReturnType<typeof setInterval> | null = null

const getOtherQuery = (query: Record<string, string>): Record<string, string> => {
  return Object.keys(query).reduce((acc, cur) => {
    if (cur !== 'redirect') {
      acc[cur] = query[cur]
    }
    return acc
  }, {} as Record<string, string>)
}

// 初始化 redirect 与 otherQuery
const query = route.query as Record<string, string>
if (query) {
  redirect.value = query.redirect || ''
  // otherQuery 仅在跳转时使用
}

function goAccount() {
  flag.value = false
}

function goPhone() {
  flag.value = true
}

function registry() {
  isRegistry.value = true
}

async function getCodes() {
  if (loginForms.value.phone === '') {
    ElMessage({ message: '手机号不能为空', type: 'error', duration: 2 * 1000 })
    return
  }
  if (!canClicks.value) return
  canClicks.value = false
  codes.value = totalTimes.value + 's后重新发送'
  cloak = setInterval(() => {
    totalTimes.value--
    if (totalTimes.value > 0) {
      codes.value = totalTimes.value + 's后重新发送'
    }
    if (totalTimes.value <= 0) {
      if (cloak) window.clearInterval(cloak)
      codes.value = '重新发送验证码'
      totalTimes.value = 60
      canClicks.value = true
    }
  }, 1000)

  const res = await getLoginCode(loginForms.value.phone)
  loginForms.value.smsKey = res as unknown as string
}

async function getCode() {
  if (registryForm.value.mobile === '') {
    ElMessage({ message: '手机号不能为空', type: 'error', duration: 2 * 1000 })
    return
  }
  if (!canClick.value) return
  canClick.value = false
  content.value = totalTime.value + 's后重新发送'
  cloak = setInterval(() => {
    totalTime.value--
    if (totalTime.value > 0) {
      content.value = totalTime.value + 's后重新发送'
    }
    if (totalTime.value <= 0) {
      if (cloak) window.clearInterval(cloak)
      content.value = '重新发送验证码'
      totalTime.value = 60
      canClick.value = true
    }
  }, 1000)

  const res = await getMsgCode(registryForm.value.mobile)
  registryForm.value.verifiykey = res as unknown as string
}

async function goRegistry() {
  const res = await registryData(registryForm.value)
  if (!res) {
    ElMessage({ message: '注册失败', type: 'error', duration: 2 * 1000 })
  } else {
    ElMessage({ message: '注册成功', type: 'info', duration: 2 * 1000 })
    setTimeout(() => {
      isRegistry.value = false
    }, 2000)
  }
}

function showPwd() {
  if (passwordType.value === 'password') {
    passwordType.value = ''
  } else {
    passwordType.value = 'password'
  }
}

async function handleLogin() {
  localStorage.setItem('username', loginForm.value.usernames)
  localStorage.setItem('password', loginForm.value.password)
  if (loginForm.value.usernames === '' || loginForm.value.password === '') {
    ElMessage({ message: '账号或密码不能为空', type: 'error', duration: 2 * 1000 })
    return
  }
  const valid = await loginFormRef.value?.validate().catch(() => false)
  if (valid) {
    loading.value = true
    await userStore.login(loginForm.value)
    router.push({ path: '/', query: getOtherQuery(query) })
    setTimeout(() => {
      loading.value = false
    }, 500)
  }
}

async function handleLogins() {
  const valid = await loginFormRef.value?.validate().catch(() => false)
  if (valid) {
    loading.value = true
    await userStore.logins(loginForms.value)
    router.push({ path: '/', query: getOtherQuery(query) })
    setTimeout(() => {
      loading.value = false
    }, 500)
  }
}

onUnmounted(() => {
  if (cloak) window.clearInterval(cloak)
})
</script>

<style lang="scss" scoped>
.login-container {
  height: 100%;
  width: 100%;
  overflow: hidden;
  background-color: var(--login-bg);
  background: #212121 url('/img/denglu.jpg') no-repeat center center;

  .loginbox {
    width: 100%;
    height: 100%;

    .rights {
      width: 450px;
      height: 435px;
      background: var(--card-bg);
      margin: 0 auto;
      margin-top: 245px;
      padding: 47px 40px;

      .bottom {
        margin-top: 51px;
        span {
          float: left;
          font-size: var(--space-2);
          cursor: pointer;
        }
      }

      .title {
        .active {
          color: var(--brand);
        }

        .username {
          display: inline-block;
          width: 108px;
          height: 25px;
          margin-left: 50px;
          font-size: var(--space-2);
          cursor: pointer;
        }

        .tel {
          display: inline-block;
          width: 108px;
          height: 25px;
          margin-left: 66px;
          font-size: var(--space-2);
          cursor: pointer;
        }
      }
    }

    .registryFrom {
      width: 450px;
      height: 510px;
      background: var(--card-bg);
      margin: 0 auto;
      margin-top: 245px;
      padding: 47px 40px;

      p {
        text-align: center;
        color: var(--brand);
        font-size: var(--space-4);
      }

      .getCode {
        margin-left: 10px;
        cursor: pointer;
        outline: none;
        border: 0;
        background-color: transparent;
      }
    }
  }

  .login-form {
    width: 100%;
    max-width: 100%;
    margin-top: 45px;
    margin: 0 auto;
    overflow: hidden;

    .getCodes {
      margin-left: 30px;
      cursor: pointer;
    }
  }

  .login-btn {
    width: 100%;
    margin-top: 24px;
    height: 56px;
  }
}
</style>
