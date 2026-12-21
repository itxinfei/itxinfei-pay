/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：新增管理员弹窗
 */
<template>
  <el-dialog title="新增管理员" :model-value="dialogVisible" @update:model-value="handleVisibleChange">
    <el-form :inline="false">
      <el-form-item label="手机号：" :label-width="formLabelWidth">
        <el-input v-model="form.mobile" />
      </el-form-item>
      <el-form-item label="密码：" :label-width="formLabelWidth">
        <el-input v-model="form.password" />
      </el-form-item>
      <el-form-item label="用户名：" :label-width="formLabelWidth">
        <el-input v-model="form.username" />
      </el-form-item>
      <el-form-item label="角色代码：" :label-width="formLabelWidth">
        <el-input v-model="form.roleCodes" />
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
import { createAdmin } from '@/api/system'

const props = defineProps<{
  dialogVisible: boolean
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'refreshList'): void
}>()

const formLabelWidth = '100px'
const form = ref({
  mobile: '',
  password: '',
  username: '',
  roleCodes: '',
  tenantId: 0
})

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

async function ensureDialog() {
  await createAdmin(form.value)
  emit('update:dialogVisible', false)
  emit('refreshList')
}
</script>
