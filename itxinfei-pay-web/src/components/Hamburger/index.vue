/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：汉堡菜单按钮
 */
<template>
  <div
    :class="[{'is-active': isActive}]"
    @click="toggleClick"
  >
    <el-icon :size="25" color="var(--text-body)">
      <Menu />
    </el-icon>
  </div>
</template>

<script setup lang="ts">
import { Menu } from '@element-plus/icons-vue'

defineProps<{
  isActive: boolean
}>()

const emit = defineEmits<{
  (e: 'toggleClick'): void
}>()

function toggleClick() {
  emit('toggleClick')
}
</script>

<style lang="scss" scoped>
.is-active {
  transform: rotate(180deg);
}
</style>
