/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：整体布局，顶部栏 + 侧边栏 + 主内容区
 */
<template>
  <div class="box-container">
    <div class="box">
      <div class="logos">
        <img src="/img/logo/logo.png" alt="" class="imgs" @click="goHome" />
      </div>
      <sidebar class="sidebar-container" />
      <div class="right-menu">
        <img src="/img/head.png" alt="" />
        <el-dropdown @command="handleCommand">
          <span class="el-dropdown-link">
            {{ username }}
            <el-icon class="el-icon--right"><ArrowDown /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="a">账户中心</el-dropdown-item>
              <el-dropdown-item command="b">切换用户</el-dropdown-item>
              <el-dropdown-item command="c">退出</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>
    <div :class="classObj" class="app-wrapper">
      <div v-if="classObj.mobile && sidebar.opened" class="drawer-bg" @click="handleClickOutside" />

      <div class="main-container">
        <navbar />
        <app-main />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ArrowDown } from '@element-plus/icons-vue'
import { useAppStore, DeviceType } from '@/store/modules/app'
import { useUserStore } from '@/store/modules/user'
import { AppMain, Navbar, Sidebar } from './components'
import { useResize } from './mixin/resize'

useResize()

const appStore = useAppStore()
const userStore = useUserStore()
const router = useRouter()
const route = useRoute()

const username = ref('')

onMounted(() => {
  username.value = localStorage.getItem('username') || ''
})

const sidebar = appStore.sidebar

const classObj = computed(() => ({
  hideSidebar: !appStore.sidebar.opened,
  openSidebar: appStore.sidebar.opened,
  withoutAnimation: appStore.sidebar.withoutAnimation,
  mobile: appStore.device === DeviceType.Mobile
}))

function handleClickOutside() {
  appStore.closeSidebar(false)
}

function goHome() {
  router.push('/')
}

async function handleCommand(value: string) {
  if (value === 'c') {
    await userStore.logout()
    router.push(`/login?redirect=${route.fullPath}`)
  } else if (value === 'a') {
    router.push('/finance/index')
  }
}
</script>

<style lang="scss" scoped>
.box-container {
  width: 100%;
  height: 100%;
}

.box {
  height: 60px;
  width: 100%;
  position: fixed;
  top: 0;
  right: 0;
  z-index: 1999;
  background: var(--sidebar-bg);

  .sidebar-container {
    width: auto;
    margin-left: 500px;
  }

  .logos {
    width: 350px;
    height: 100%;
    display: inline-block;
    position: absolute;
    left: 0;
    top: 0;

    .imgs {
      margin-left: 50px;
      margin-top: 12px;
      float: left;
    }
  }
}

.app-wrapper {
  @include clearfix;
  position: relative;
  height: 100%;
  width: 100%;
}

.drawer-bg {
  background: #000000;
  opacity: 0.3;
  width: 100%;
  top: 0;
  height: 100%;
  position: absolute;
  z-index: 999;
}

.main-container {
  min-height: 100%;
  background-color: var(--content-bg);
}

.hideSidebar {
  .main-container {
    margin-left: var(--sidebar-collapsed);
  }

  .sidebar-container {
    width: var(--sidebar-collapsed) !important;
  }
}

.mobile {
  .main-container {
    margin-left: 0px;
  }

  .sidebar-container {
    transition: transform 0.28s;
    width: var(--sidebar-width) !important;
  }

  &.openSidebar {
    position: fixed;
    top: 0;
  }

  &.hideSidebar {
    .sidebar-container {
      pointer-events: none;
      transition-duration: 0.3s;
      transform: translate3d(calc(-1 * var(--sidebar-width)), 0, 0);
    }
  }
}

.withoutAnimation {
  .main-container,
  .sidebar-container {
    transition: none;
  }
}

.right-menu {
  white-space: nowrap;
  padding: 0 var(--space-2);
  position: absolute;
  right: var(--space-4);
  top: var(--space-2);
  height: 100%;
  line-height: 60px;
  overflow: hidden;

  img {
    width: 30px;
    height: 30px;
    margin-right: var(--space-4);
  }

  .el-dropdown-link {
    white-space: nowrap;
    position: relative;
    color: #ffffff;
    right: var(--space-3);
    z-index: 2500;
    display: inline-block;
    top: -10px;
  }
}
</style>
