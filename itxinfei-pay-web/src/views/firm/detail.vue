/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：商户详情弹窗（通过/驳回）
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
      <el-button type="primary" @click="passClick">通 过</el-button>
      <el-button type="danger" @click="rejectClick">驳 回</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getMsgFromMer, OneApprove } from '@/api/firm'

const props = defineProps<{
  dialogVisible: boolean
  tenantId: number
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'refreshList'): void
}>()

const formLabelWidth = '100px'
const list = ref<Record<string, string>>({})
const tenantIds = ref('')

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function open() {
  tenantIds.value = String(props.tenantId)
  getMsgFromMers()
}

async function passClick() {
  const res = await OneApprove(2, tenantIds.value)
  if (res) {
    ElMessage({ message: '通过失败', type: 'error', duration: 2 * 1000 })
  } else {
    ElMessage({ message: '通过成功', type: 'info', duration: 2 * 1000 })
    emit('update:dialogVisible', false)
    emit('refreshList')
  }
}

async function rejectClick() {
  const res = await OneApprove(3, tenantIds.value)
  if (res) {
    ElMessage({ message: '驳回失败', type: 'error', duration: 2 * 1000 })
  } else {
    ElMessage({ message: '驳回成功', type: 'info', duration: 2 * 1000 })
    emit('update:dialogVisible', false)
    emit('refreshList')
  }
}

async function getMsgFromMers() {
  list.value = (await getMsgFromMer(tenantIds.value)) as unknown as Record<string, string>
}
</script>
