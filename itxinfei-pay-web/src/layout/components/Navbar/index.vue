/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：顶部导航栏，面包屑
 */
<template>
  <div class="navbar">
    <breadcrumb
      id="breadcrumb-container"
      class="breadcrumb-container"
    />
  </div>
</template>

<script setup lang="ts">
import Breadcrumb from '@/components/Breadcrumb/index.vue'
</script>

<style lang="scss" scoped>
.navbar {
  height: var(--space-5);
  padding: var(--space-2) 0 0 var(--space-2);
  box-sizing: border-box;
  background: var(--header-bg);
  font-size: 20px;
  margin: 0 auto;
  margin-top: 60px;

  .breadcrumb-container {
    float: left;
  }
}
</style>
