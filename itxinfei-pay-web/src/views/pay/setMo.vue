/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：设置默认支付方式弹窗（应用 + 门店）
 */
<template>
  <el-dialog title="支付设置" :model-value="dialogVisible" @update:model-value="handleVisibleChange" @open="opend">
    <el-form :inline="false">
      <el-form-item label="默认应用：">
        <el-select v-model="appId" placeholder="请选择">
          <el-option
            v-for="item in list"
            :key="item.appId"
            :label="item.appName"
            :value="item.appId"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="默认门店：">
        <el-select v-model="storeId" placeholder="请选择">
          <el-option
            v-for="item in storeList"
            :key="item.id"
            :label="item.storeName"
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
import { getAppList } from '@/api/pay'
import { getStoresData } from '@/api/organization'

const props = defineProps<{
  dialogVisible: boolean
}>()

const emit = defineEmits<{
  (e: 'update:dialogVisible', value: boolean): void
  (e: 'getAppId', value: string): void
  (e: 'getStoreId', value: string): void
}>()

interface AppItem {
  appId: string
  appName: string
}

interface StoreItem {
  id: string
  storeName: string
}

const pageNo = ref(1)
const pageSize = ref(10)
const appId = ref('')
const storeId = ref('')
const list = ref<AppItem[]>([])
const storeList = ref<StoreItem[]>([])
const storeForm = ref({ storeName: '', storeNumber: '' })

function handleVisibleChange(val: boolean) {
  emit('update:dialogVisible', val)
}

function opend() {
  getList()
}

async function getList() {
  list.value = (await getAppList()) as unknown as AppItem[]
  const data = (await getStoresData(pageNo.value, pageSize.value, storeForm.value)) as unknown as { items: StoreItem[] }
  storeList.value = data.items
}

function ensureDialog() {
  localStorage.setItem('appId', appId.value)
  localStorage.setItem('storeId', storeId.value)
  emit('update:dialogVisible', false)
  emit('getAppId', appId.value)
  emit('getStoreId', storeId.value)
}
</script>
