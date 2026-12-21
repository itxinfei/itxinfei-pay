/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：修改成员信息弹窗
 */
<template>
  <el-dialog title="修改成员信息" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend" @close="closed">
    <el-form :inline="false">
      <el-form-item label="姓名：" :label-width="formLabelWidth">
        <el-input v-model="form.fullName" />
      </el-form-item>
      <el-form-item label="职位：" :label-width="formLabelWidth">
        <el-input v-model="form.position" />
      </el-form-item>
      <el-form-item label="归属门店" :label-width="formLabelWidth">
        <el-select v-model="form.storeId" placeholder="请选择">
          <el-option
            v-for="item in storeList"
            :key="item.id"
            :label="item.storeName"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="角色：" :label-width="formLabelWidth">
        <el-select v-model="rolecode" multiple placeholder="请选择" @focus="focusd">
          <el-option
            v-for="item in roleList"
            :key="item.id"
            :label="item.name"
            :value="item.code"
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
import { ElMessage } from 'element-plus'
import { updateMember, getMemberData, getStoresData, getRole, searchMemberData } from '@/api/organization'

const props = defineProps<{
  dialogVisible: boolean
  memberId: string
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'refreshList'): void
}>()

const formLabelWidth = '100px'
const form = ref({
  fullName: '',
  position: '',
  storeId: '',
  id: ''
})
const rolecode = ref<string[]>([])
const roleList = ref<Record<string, unknown>[]>([])
const storeList = ref<Record<string, unknown>[]>([])
const memberAdmin = ref<Record<string, unknown>>({})
const storeForm = ref({ storeName: '', storeNumber: '' })

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function opend() {
  getList()
}

function closed() {
  rolecode.value = []
}

function focusd() {
  rolecode.value = []
}

async function getList() {
  memberAdmin.value = (await searchMemberData(props.memberId)) as unknown as Record<string, unknown>
  roleList.value = (await getRole()) as unknown as Record<string, unknown>[]
  const data = (await getStoresData(1, 10, storeForm.value)) as unknown as { items: Record<string, unknown>[] }
  storeList.value = data.items
  form.value.fullName = memberAdmin.value.fullName as string
  form.value.position = memberAdmin.value.position as string
  form.value.storeId = memberAdmin.value.storeId as string
  form.value.id = props.memberId
  const roles = memberAdmin.value.roles as Array<{ code: string }>
  if (roles) {
    roles.forEach((item) => {
      rolecode.value.push(item.code)
    })
  }
}

async function ensureDialog() {
  if (form.value.storeId === '' || rolecode.value.length === 0 || form.value.fullName === '' || form.value.position === '') {
    ElMessage.error('必填项不能为空')
    return
  }
  const res = await updateMember(form.value, rolecode.value.join(','))
  if (!res) {
    ElMessage.success('修改成功')
    emit('refreshList')
  }
  rolecode.value = []
  emit('update:dialogVisible', false)
}
</script>
