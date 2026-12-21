/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：C扫B调用成功弹窗（展示二维码）
 */
<template>
  <el-dialog :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend">
    <h3>C扫B调用成功</h3>
    <img :src="codes" alt="">
    <template #footer class="dialog-footer">
      <el-button @click="handleVisibleChange(false)">取 消</el-button>
      <el-button type="primary" @click="ensureDialog">确 定</el-button>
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
