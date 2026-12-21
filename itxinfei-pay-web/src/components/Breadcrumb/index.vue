/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：面包屑导航
 */
<template>
  <el-breadcrumb
    class="app-breadcrumb"
    separator="/"
  >
    <transition-group name="breadcrumb">
      <el-breadcrumb-item
        v-for="(item, index) in breadcrumbs"
        :key="item.path"
      >
        <span
          v-if="item.redirect === 'noredirect' || index === breadcrumbs.length - 1"
          class="no-redirect"
        >{{ item.meta.title }}</span>
        <a
          v-else
          @click.prevent="handleLink(item)"
        >{{ item.meta.title }}</a>
      </el-breadcrumb-item>
    </transition-group>
  </el-breadcrumb>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import type { RouteLocationMatched } from 'vue-router'

const route = useRoute()
const router = useRouter()

const breadcrumbs = ref<RouteLocationMatched[]>([])

function getBreadcrumb() {
  let matched = route.matched.filter(
    (item) => item.meta && item.meta.title
  )
  const first = matched[0]
  if (!isDashboard(first)) {
    matched = [
      { path: '/', meta: { title: '心飞聚付' } } as unknown as RouteLocationMatched
    ].concat(matched)
  }
  breadcrumbs.value = matched.filter((item) => {
    return item.meta && item.meta.title && item.meta.breadcrumb !== false
  })
}

function isDashboard(route: RouteLocationMatched | undefined): boolean {
  const name = route && route.meta && route.meta.title
  return name === 'Dashboard'
}

function handleLink(item: RouteLocationMatched) {
  const { redirect, path } = item
  if (typeof redirect === 'string') {
    router.push(redirect)
    return
  }
  router.push(path)
}

watch(
  () => route.path,
  () => {
    if (route.path.startsWith('/redirect/')) {
      return
    }
    getBreadcrumb()
  },
  { immediate: true }
)
</script>

<style lang="scss" scoped>
.el-breadcrumb__inner,
.el-breadcrumb__inner a {
  font-weight: 400 !important;
}

.app-breadcrumb.el-breadcrumb {
  display: inline-block;
  font-size: var(--space-3);
  line-height: 50px;
  margin-left: var(--space-2);

  .no-redirect {
    color: var(--text-body);
    cursor: text;
  }

  a {
    color: var(--text-body);
  }
}
</style>
