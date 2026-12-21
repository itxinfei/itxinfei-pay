/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：获取支付参数弹窗
 */
<template>
  <el-dialog :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend">
    <el-form :inline="false">
      <el-form-item label="客户ID：">
        <span>{{ data.clientId }}</span>
      </el-form-item>

      <el-form-item label="客户端秘钥：">
        <span>{{ data.clientSecret }}</span>
      </el-form-item>

      <el-form-item label="闪聚平台公钥：">
        <span>{{ data.platformPublickey }}</span>
      </el-form-item>
    </el-form>
    <template #footer class="dialog-footer">
      <el-button @click="handleVisibleChange(false)">取 消</el-button>
      <el-button type="primary" @click="ensureDialog">确 定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { getPayParams } from '@/api/pay'

const props = defineProps<{
  dialogVisible: boolean
  appId: string
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
}>()

const data = ref<Record<string, string>>({})

async function opend() {
  const res = await getPayParams(props.appId)
  data.value = res as unknown as Record<string, string>
}

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function ensureDialog() {
  emit('update:dialogVisible', false)
}
</script>
