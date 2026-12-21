/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：门店管理列表
 */
<template>
  <div class="data-container">
    <h3>门店管理</h3>
    <el-row type="flex" justify="end" class="add">
      <el-button type="primary" size="medium" @click="checkUse">选择应用</el-button>
      <el-button type="primary" size="medium" @click="openSkuDialog">新增</el-button>
    </el-row>

    <el-form :inline="true" size="medium" class="forms">
      <el-form-item label="商店名称:">
        <el-input v-model="storeForm.storeName" placeholder="请输入" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="searchStore">查询</el-button>
      </el-form-item>
    </el-form>

    <el-table
      :data="list"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
    >
      <el-table-column align="center" label="门店编号">
        <template #default="scope">
          <span>{{ scope.row.storeNumber }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="门店名称">
        <template #default="scope">
          <span>{{ scope.row.storeName }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="地址">
        <template #default="scope">
          <span>{{ scope.row.storeAddress }}</span>
        </template>
      </el-table-column>
      <el-table-column label="二维码" width="150" align="center">
        <template #default="scope">
          <el-button @click="setCode(scope.row)" type="text" size="small">生成二维码</el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button @click="updateClick(scope.row)" type="text" size="small">编辑</el-button>
          <el-button @click="deleteClick(scope.row)" type="text" size="small">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <AddStore :dialog-visible.sync="dialogVisible" @refresh-list="getList" />
    <SetCode :dialog-visible.sync="dialogVisible1" @refresh-list="getList" :code="codes" />
    <UpdateStore :dialog-visible.sync="dialogVisible2" @refresh-list="getList" :store-id="storeId" />
    <SetUse :dialog-visible.sync="dialogVisible3" @refresh-list="getList" @get-app-id="getAppIds" />

    <Pagination
      v-show="total > 0"
      :total="total"
      :page="pageNo"
      :limit="pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getStoresDataCode } from '@/api/pay'
import { getStoresData, delStore } from '@/api/organization'
import AddStore from '@/views/organization/addStore.vue'
import Pagination from '@/components/Pagination/index.vue'
import SetCode from '@/views/organization/setCode.vue'
import UpdateStore from '@/views/organization/updateStore.vue'
import SetUse from '@/views/organization/setUse.vue'

interface StoreRow {
  id: number
  storeNumber: string
  storeName: string
  storeAddress: string
}

const list = ref<StoreRow[]>([])
const pageNo = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const dialogVisible1 = ref(false)
const dialogVisible2 = ref(false)
const dialogVisible3 = ref(false)
const appId = ref('')
const codes = ref('')
const storeId = ref('')
const delId = ref(0)
const storeForm = ref({ storeName: '', storeNumber: '' })
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(() => {
  getList()
})

async function getList() {
  const data = (await getStoresData(pageNo.value, pageSize.value, storeForm.value)) as unknown as { items: StoreRow[] }
  list.value = data.items
  total.value = list.value.length
}

async function searchStore() {
  const data = (await getStoresData(pageNo.value, pageSize.value, storeForm.value)) as unknown as { items: StoreRow[] }
  list.value = data.items
  storeForm.value.storeName = ''
}

function checkUse() {
  dialogVisible3.value = true
}

function openSkuDialog() {
  dialogVisible.value = true
}

function getAppIds(value: string) {
  appId.value = value
}

function updateClick(value: StoreRow) {
  storeId.value = String(value.id)
  dialogVisible2.value = true
}

async function setCode(value: StoreRow) {
  if (appId.value === '') {
    ElMessage.error('请先选择应用')
    return
  }
  codes.value = (await getStoresDataCode(appId.value, String(value.id))) as unknown as string
  dialogVisible1.value = true
}

async function deleteClick(value: StoreRow) {
  delId.value = value.id
  try {
    await ElMessageBox.confirm('确认删除吗?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await delData()
  } catch {
    ElMessage({ type: 'info', message: '已取消删除' })
  }
}

async function delData() {
  const data = await delStore(delId.value)
  if (data) {
    ElMessage({ message: '删除失败', type: 'error', duration: 2 * 1000 })
  } else {
    ElMessage({ message: '删除成功', type: 'info', duration: 2 * 1000 })
    getList()
  }
}
</script>

<style lang="scss" scoped>
.data-container {
  width: 1200px;
  margin: 0 auto;
  padding: 42px 44px;
  background: var(--card-bg);
  height: 100%;
}

.add {
  margin-bottom: var(--space-2);
}
</style>
