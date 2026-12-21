/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：会员详情弹窗
 */
<template>
  <el-dialog title="基本信息" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="open">
    <el-form :inline="false">
      <el-form-item label="姓名：" :label-width="formLabelWidth">
        <span>{{ list.fullName }}</span>
      </el-form-item>
      <el-form-item label="最后一次登录时间" :label-width="formLabelWidth">
        <span>{{ list.lastLoginTime }}</span>
      </el-form-item>
      <el-form-item label="手机号：" :label-width="formLabelWidth">
        <span>{{ list.mobile }}</span>
      </el-form-item>
      <el-form-item label="职位：" :label-width="formLabelWidth">
        <span>{{ list.position }}</span>
      </el-form-item>
      <el-form-item label="用户名:" :label-width="formLabelWidth">
        <span>{{ list.username }}</span>
      </el-form-item>
      <el-form-item label="状态：" :label-width="formLabelWidth">
        <span v-if="list.staffStatus">启用</span>
        <span v-if="!list.staffStatus">禁用</span>
      </el-form-item>
      <el-form-item label="密码：:" :label-width="formLabelWidth">
        <span>{{ list.password }}</span>
      </el-form-item>
    </el-form>
    <template #footer class="dialog-footer">
      <el-button type="primary" @click="ensureDialog">确 定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { SearchMsg } from '@/api/firm'

const props = defineProps<{
  dialogVisible: boolean
  memberId: number
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
}>()

const formLabelWidth = '100px'
const list = ref<Record<string, unknown>>({})
const memberIds = ref(0)

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function open() {
  memberIds.value = props.memberId
  getMsgFromMers()
}

async function getMsgFromMers() {
  list.value = (await SearchMsg(String(memberIds.value))) as unknown as Record<string, unknown>
}

function ensureDialog() {
  emit('update:dialogVisible', false)
}
</script>
