/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：侧边栏，水平菜单渲染路由
 */
<template>
  <el-menu
    :collapse="false"
    :background-color="menuBg"
    :text-color="menuText"
    :active-text-color="menuActiveText"
    :unique-opened="false"
    :collapse-transition="false"
    mode="horizontal"
  >
    <sidebar-item
      v-for="route in routes"
      :key="route.path"
      :item="route"
      :base-path="route.path"
      :is-collapse="false"
    />
  </el-menu>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useAppStore } from '@/store/modules/app'
import { usePermissionStore } from '@/store/modules/permission'
import SidebarItem from './SidebarItem.vue'

const appStore = useAppStore()
const permissionStore = usePermissionStore()

const sidebar = appStore.sidebar
const routes = computed(() => permissionStore.routes)
const isCollapse = computed(() => !sidebar.opened)

const menuBg = 'var(--sidebar-bg)'
const menuText = 'var(--text-light)'
const menuActiveText = 'var(--sidebar-active)'
</script>

<style lang="scss">
.sidebar-container {
  .horizontal-collapse-transition {
    transition: 0s width ease-in-out, 0s padding-left ease-in-out, 0s padding-right ease-in-out;
  }

  .el-scrollbar__view {
    height: 100%;
  }
}
</style>

<style lang="scss" scoped>
.el-menu {
  border: none;
  height: 100%;
  width: 100% !important;
  div {
    float: left;
  }
}
</style>
