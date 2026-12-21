/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：B扫C支付弹窗（输入支付码）
 */
<template>
  <el-dialog title="支付设置" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend" width="500px">
    <el-form :inline="false">
      <el-form-item label="支付码：" :label-width="formLabelWidth">
        <el-input ref="inps" id="inps" v-model="codes" autofocus @input="changes" />
      </el-form-item>
    </el-form>
    <template #footer class="dialog-footer">
      <el-button type="primary" @click="ensureDialog">确定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage, ElLoading } from 'element-plus'
import { BscanC } from '@/api/pay'

const props = defineProps<{
  dialogVisible: boolean
  subject: string
  totalAmount: string
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
}>()

const formLabelWidth = '100px'
const appId = ref('')
const storeId = ref('')
const codes = ref('')
const inputs = ref('')
const form = ref({
  appId: '',
  authCode: '',
  totalAmount: '',
  storeId: '',
  subject: '',
  body: ''
})

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function changes(_ev: KeyboardEvent) {
  // 原项目为占位函数，无实际逻辑
}

function opend() {
  appId.value = localStorage.getItem('appId') || ''
  storeId.value = localStorage.getItem('storeId') || ''
  document.onkeydown = changes
}

async function ensureDialog() {
  emit('update:dialogVisible', false)
  const loading = ElLoading.service({
    lock: true,
    text: '支付中',
    background: 'rgba(255, 255, 255, 0.9)'
  })
  form.value.appId = appId.value
  form.value.storeId = storeId.value
  form.value.authCode = codes.value
  form.value.totalAmount = props.totalAmount
  form.value.subject = props.subject
  form.value.body = props.subject
  const res = (await BscanC(form.value)) as unknown as { code: string }
  if (res.code === '0') {
    ElMessage.success('交易成功')
    loading.close()
  } else {
    ElMessage.error('交易失败')
    loading.close()
  }
  codes.value = ''
}
</script>
