/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：生成门店二维码弹窗
 */
<template>
  <el-dialog :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend" width="250px">
    <img :src="codes" alt="">
    <template #footer class="dialog-footer">
      <el-button type="primary" @click="ensureDialog">确定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'

const props = defineProps<{
  dialogVisible: boolean
  code: string
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'refreshList'): void
}>()

const codes = ref('')

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function opend() {
  codes.value = props.code
}

function ensureDialog() {
  emit('update:dialogVisible', false)
}
</script>
