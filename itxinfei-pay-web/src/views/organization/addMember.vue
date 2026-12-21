/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：新增成员弹窗
 */
<template>
  <el-dialog title="新增成员" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend">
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
      <el-form-item label="姓名：" :label-width="formLabelWidth">
        <el-input v-model="form.fullName" />
      </el-form-item>
      <el-form-item label="职位：" :label-width="formLabelWidth">
        <el-input v-model="form.position" />
      </el-form-item>
      <el-form-item label="归属门店：" :label-width="formLabelWidth">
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
        <el-select v-model="rolecode" multiple placeholder="请选择">
          <el-option v-for="item in roleList" :key="item.id" :label="item.name" :value="item.code" />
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
import { createMember, getStoresData, getRole } from '@/api/organization'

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
  storeId: '',
  fullName: '',
  position: ''
})
const memberFrom = ref({ username: '' })
const roleList = ref<Record<string, unknown>[]>([])
const storeList = ref<Record<string, unknown>[]>([])
const rolecode = ref<string[]>([])

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function opend() {
  getList()
}

async function getList() {
  roleList.value = (await getRole()) as unknown as Record<string, unknown>[]
  const datas = (await getStoresData(1, 10, memberFrom.value)) as unknown as { items: Record<string, unknown>[] }
  storeList.value = datas.items
}

async function ensureDialog() {
  if (
    form.value.username === '' ||
    form.value.mobile === '' ||
    form.value.password === '' ||
    form.value.storeId === '' ||
    rolecode.value.length === 0 ||
    form.value.fullName === '' ||
    form.value.position === ''
  ) {
    ElMessage.error('必填项不能为空')
    return
  }
  await createMember(form.value, rolecode.value.join(','))
  emit('update:dialogVisible', false)
  ElMessage.success('添加成功')
  form.value.mobile = ''
  form.value.password = ''
  form.value.username = ''
  form.value.storeId = ''
  form.value.fullName = ''
  form.value.position = ''
  rolecode.value = []
  emit('refreshList')
}
</script>
