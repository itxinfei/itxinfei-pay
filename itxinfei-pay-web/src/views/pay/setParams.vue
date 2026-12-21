/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：新增支付参数弹窗（占位，原项目仅框架）
 */
<template>
  <el-dialog title="新增工单" :model-value="dialogVisible" @update:model-value="handleVisibleChange">
    <el-form ref="formRef" :model="form" label-width="140px">
      <el-form-item label="合作者身份PID：" class="firstItem">
        <el-input placeholder="请输入合作者身份PID" />
        <el-select v-model="value" placeholder="调用配置" class="elSelect">
          <el-option
            v-for="item in options"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="支付宝卖家账号：">
        <el-input placeholder="请输入支付宝卖家账号" />
      </el-form-item>
      <el-form-item label="安全校验码KEY：">
        <el-input placeholder="请输入安全校验码KEY" />
      </el-form-item>
      <el-form-item label="PSA私钥：">
        <el-input placeholder="请输入PSA私钥" />
      </el-form-item>
      <el-form-item label="支付宝APPID：">
        <el-input placeholder="请输入支付宝APPID" />
      </el-form-item>
      <el-form-item>
        <el-button @click="onSubmit" round>测试</el-button>
        <el-button type="primary" @click="onSubmit" round>保存</el-button>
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
import type { FormInstance } from 'element-plus'

const props = defineProps<{
  dialogVisible: boolean
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
}>()

const formRef = ref<FormInstance>()
const value = ref('')
const options = ref([
  { value: '选项1', label: '支付宝web' },
  { value: '选项2', label: '微信移动端' }
])
const form = ref({})

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function onSubmit() {
  // 原项目为占位，无实际逻辑
}

function ensureDialog() {
  emit('update:dialogVisible', false)
}
</script>
