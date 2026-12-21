/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：商户详情弹窗（只读）
 */
<template>
  <el-dialog title="基本信息" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="open">
    <el-form :inline="false">
      <el-form-item label="企业名称：" :label-width="formLabelWidth">
        <span>{{ list.merchantName }}</span>
      </el-form-item>
      <el-form-item label="企业编号" :label-width="formLabelWidth">
        <span>{{ list.merchantNo }}</span>
      </el-form-item>
      <el-form-item label="企业地址：" :label-width="formLabelWidth">
        <span>{{ list.merchantAddress }}</span>
      </el-form-item>
      <el-form-item label="行业类型：" :label-width="formLabelWidth">
        <span>{{ list.merchantType }}</span>
      </el-form-item>
      <el-form-item label="联系人:" :label-width="formLabelWidth">
        <span>{{ list.username }}</span>
      </el-form-item>
      <el-form-item label="联系人地址：" :label-width="formLabelWidth">
        <span>{{ list.contactsAddress }}</span>
      </el-form-item>
      <el-form-item label="手机号:" :label-width="formLabelWidth">
        <span>{{ list.mobile }}</span>
      </el-form-item>
    </el-form>
    <template #footer class="dialog-footer">
      <el-button type="primary" @click="ensureDialog">确 定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { getMsgFromMer } from '@/api/firm'

const props = defineProps<{
  dialogVisible: boolean
  tenantId: number
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
}>()

const formLabelWidth = '100px'
const list = ref<Record<string, string>>({})
const tenantIds = ref(0)

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function open() {
  tenantIds.value = props.tenantId
  getMsgFromMers()
}

async function getMsgFromMers() {
  list.value = (await getMsgFromMer(String(tenantIds.value))) as unknown as Record<string, string>
}

function ensureDialog() {
  emit('update:dialogVisible', false)
}
</script>
