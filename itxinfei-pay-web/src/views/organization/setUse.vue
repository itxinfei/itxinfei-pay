/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：选择默认应用弹窗
 */
<template>
  <el-dialog title="选择应用" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend">
    <el-form :inline="false">
      <el-form-item label="默认应用：">
        <el-select v-model="appId" placeholder="请选择">
          <el-option
            v-for="item in list"
            :key="item.appId"
            :label="item.appName"
            :value="item.appId"
          />
        </el-select>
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
import { getAppList } from '@/api/pay'

const props = defineProps<{
  dialogVisible: boolean
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'refreshList'): void
  (e: 'getAppId', value: string): void
}>()

const appId = ref('')
const list = ref<Record<string, unknown>[]>([])

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function opend() {
  getList()
}

async function getList() {
  list.value = (await getAppList()) as unknown as Record<string, unknown>[]
}

function ensureDialog() {
  emit('update:dialogVisible', false)
  emit('getAppId', appId.value)
  emit('refreshList')
}
</script>
