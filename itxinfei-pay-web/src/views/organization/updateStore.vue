/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：修改门店信息弹窗
 */
<template>
  <el-dialog title="修改门店信息" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend" @close="closed">
    <el-form :inline="false">
      <el-form-item label="门店名称：" :label-width="formLabelWidth">
        <el-input v-model="form.storeName" />
      </el-form-item>
      <el-form-item label="门店地址：" :label-width="formLabelWidth">
        <el-input v-model="form.storeAddress" />
      </el-form-item>
      <el-form-item label="门店编号：" :label-width="formLabelWidth">
        <el-input v-model="form.storeNumber" />
      </el-form-item>
      <el-form-item label="管理员：" :label-width="formLabelWidth">
        <el-select v-model="list" multiple placeholder="请选择">
          <el-option
            v-for="item in memberList"
            :key="item.id"
            :label="item.username"
            :value="item.id"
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
import { updateStore, getMemberData, searchStore } from '@/api/organization'

const props = defineProps<{
  dialogVisible: boolean
  storeId: string
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'refreshList'): void
}>()

const formLabelWidth = '100px'
const form = ref({
  storeAddress: '',
  storeName: '',
  storeNumber: 0,
  parentId: 0,
  storeStatus: '',
  merchantId: 0,
  id: ''
})
const memberForm = ref({ username: '' })
const list = ref<number[]>([])
const memberList = ref<Record<string, unknown>[]>([])
const storeAdmin = ref<Record<string, unknown>>({})

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function opend() {
  getList()
}

function closed() {
  list.value = []
}

async function getList() {
  const data = (await getMemberData(1, 10, memberForm.value)) as unknown as { items: Record<string, unknown>[] }
  memberList.value = data.items
  storeAdmin.value = (await searchStore(props.storeId)) as unknown as Record<string, unknown>
  const staffs = storeAdmin.value.staffs as Array<{ id: number }> | undefined
  if (staffs) {
    staffs.forEach((item) => {
      list.value.push(item.id)
    })
  }
  form.value.storeName = storeAdmin.value.storeName as string
  form.value.storeAddress = storeAdmin.value.storeAddress as string
  form.value.storeNumber = storeAdmin.value.storeNumber as number
  form.value.id = props.storeId
}

async function ensureDialog() {
  if (form.value.storeAddress === '' || form.value.storeName === '') {
    ElMessage.error('必填项不能为空')
    return
  }
  const res = await updateStore(form.value, list.value.join(','))
  if (!res) {
    ElMessage.success('修改成功')
    emit('refreshList')
  }
  emit('update:dialogVisible', false)
}
</script>
