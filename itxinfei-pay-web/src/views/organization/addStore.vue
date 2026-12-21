/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：新增门店弹窗
 */
<template>
  <el-dialog title="新增门店" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend">
    <el-form :inline="false">
      <el-form-item label="门店名称：" :label-width="formLabelWidth">
        <el-input v-model="form.storeName" />
      </el-form-item>
      <el-form-item label="门店地址：" :label-width="formLabelWidth">
        <el-input v-model="form.storeAddress" />
      </el-form-item>
      <el-form-item label="门店编号：" :label-width="formLabelWidth">
        <el-input v-model="storeNumbers" type="number" />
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
import { createStore, getMemberData } from '@/api/organization'

const props = defineProps<{
  dialogVisible: boolean
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'refreshList'): void
}>()

const form = ref({
  storeAddress: '',
  storeName: '',
  storeNumber: 0,
  parentId: 0,
  storeStatus: '',
  merchantId: 0
})
const storeNumbers = ref('')
const storeFrom = ref({ storeName: '', storeNumber: '' })
const formLabelWidth = '100px'
const memberList = ref<Record<string, unknown>[]>([])
const list = ref<number[]>([])

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function opend() {
  getList()
}

async function getList() {
  const data = (await getMemberData(1, 10, storeFrom.value)) as unknown as { items: Record<string, unknown>[] }
  memberList.value = data.items
}

async function ensureDialog() {
  form.value.storeNumber = Number(storeNumbers.value)
  if (form.value.storeAddress === '' || form.value.storeName === '' || storeNumbers.value === '') {
    ElMessage.error('必填项不能为空')
    return
  }
  const res = await createStore(form.value, list.value.join(','))
  if (!res) {
    ElMessage.success('创建成功')
    form.value.storeAddress = ''
    form.value.storeName = ''
    storeNumbers.value = ''
    list.value = []
    emit('refreshList')
  }
  emit('update:dialogVisible', false)
}
</script>
