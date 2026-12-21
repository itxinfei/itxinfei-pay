/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：侧边栏菜单项，递归渲染路由
 */
<template>
  <div
    v-if="!item.meta || !item.meta.hidden"
    :class="['menu-wrapper', isCollapse ? 'simple-mode' : 'full-mode', {'first-level': isFirstLevel}]"
  >
    <template v-if="theOnlyOneChild && !theOnlyOneChild.children">
      <sidebar-item-link
        v-if="theOnlyOneChild.meta"
        :to="resolvePath(theOnlyOneChild.path)"
      >
        <el-menu-item
          :index="resolvePath(theOnlyOneChild.path)"
          :class="{'submenu-title-noDropdown': isFirstLevel}"
        >
          <span
            v-if="theOnlyOneChild.meta.title"
          >{{ theOnlyOneChild.meta.title }}</span>
        </el-menu-item>
      </sidebar-item-link>
    </template>
    <el-submenu
      v-else
      :index="resolvePath(item.path)"
      popper-append-to-body
    >
      <template #title>
        <span
          v-if="item.meta && item.meta.title"
        >{{ item.meta.title }}</span>
      </template>
      <template v-if="item.children">
        <sidebar-item
          v-for="child in item.children"
          :key="child.path"
          :item="child"
          :is-collapse="isCollapse"
          :is-first-level="false"
          :base-path="resolvePath(child.path)"
          class="nest-menu"
        />
      </template>
    </el-submenu>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import path from 'path'
import type { RouteRecordRaw } from 'vue-router'
import { isExternal } from '@/utils/validate'
import SidebarItemLink from './SidebarItemLink.vue'

const props = defineProps<{
  item: RouteRecordRaw
  isCollapse: boolean
  isFirstLevel?: boolean
  basePath?: string
}>()

const showingChildNumber = computed(() => {
  if (props.item.children) {
    const showingChildren = props.item.children!.filter((item: RouteRecordRaw) => {
      if (item.meta && item.meta.hidden) {
        return false
      }
      return true
    })
    return showingChildren.length
  }
  return 0
})

const theOnlyOneChild = computed<RouteRecordRaw | null>(() => {
  if (showingChildNumber.value > 1) {
    return null
  }
  if (props.item.children) {
    for (const child of props.item.children) {
      if (!child.meta || !child.meta.hidden) {
        return child
      }
    }
  }
  return { ...props.item, path: '' } as RouteRecordRaw
})

function resolvePath(routePath: string) {
  if (isExternal(routePath)) {
    return routePath
  }
  if (isExternal(props.basePath || '')) {
    return props.basePath || ''
  }
  return path.resolve(props.basePath || '', routePath)
}
</script>

<style lang="scss">
.el-submenu.is-active > .el-submenu__title {
  color: var(--sidebar-active);
}

.el-submenu .el-submenu__title span {
  color: #ffffff;
}

.el-menu--horizontal {
  .el-menu {
    .el-menu-item {
      color: #000000;
      background: #ffffff !important;
      &:hover {
        color: var(--sidebar-hover) !important;
      }
    }
  }
}

.el-menu--popup {
  background: #ffffff !important;
}

.full-mode {
  width: 165px;
  background: #ffffff !important;
  .el-submenu>.el-submenu__title,
  .el-submenu .el-menu-item {
    height: var(--space-5);
    text-align: center;
    background-color: var(--sidebar-bg) !important;

    &:hover {
      background-color: var(--sidebar-hover) !important;
    }

    .el-submenu__icon-arrow {
      display: none;
    }
  }
}

.simple-mode {
  width: 165px;
  &.first-level {
    width: 165px;
    .submenu-title-noDropdown {
      padding: 0 !important;
      position: relative;

      .el-tooltip {
        padding: 0 !important;
      }
    }

    .el-submenu {
      overflow: hidden;

      &>.el-submenu__title {
        padding: 0px !important;

        .el-submenu__icon-arrow {
          display: none;
        }

        &>span {
          visibility: hidden;
        }
      }
    }
  }
}
</style>

<style lang="scss" scoped>
.svg-icon {
  margin-right: var(--space-4);
}

.simple-mode {
  .svg-icon {
    margin-left: var(--space-4);
  }
}
</style>
