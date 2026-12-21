/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：运营后台管理员登录页
 */
<template>
  <div class="login-container">
    <div class="loginbox">
      <div class="rights">
        <p class="title">管理员登录</p>
        <el-form
          ref="loginFormRef"
          :model="loginForm"
          class="login-form"
          autocomplete="on"
          label-position="left"
          v-if="!flag"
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
          >登录</el-button>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, type FormInstance, type InputInstance } from 'element-plus'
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

const passwordType = ref('password')
const loading = ref(false)
const flag = ref(false)

const getOtherQuery = (query: Record<string, string>): Record<string, string> => {
  return Object.keys(query).reduce((acc, cur) => {
    if (cur !== 'redirect') {
      acc[cur] = query[cur]
    }
    return acc
  }, {} as Record<string, string>)
}

const query = route.query as Record<string, string>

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
    await userStore.operationLogin(loginForm.value)
    router.push({ path: '/', query: getOtherQuery(query) })
    setTimeout(() => {
      loading.value = false
    }, 500)
  }
}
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

      .title {
        text-align: center;
        .active {
          color: var(--brand);
        }
      }
    }
  }

  .login-form {
    width: 100%;
    max-width: 100%;
    margin-top: 45px;
    margin: 0 auto;
    overflow: hidden;
  }

  .login-btn {
    width: 100%;
    margin-top: 24px;
    height: 56px;
  }
}
</style>
