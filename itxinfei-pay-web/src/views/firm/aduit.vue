/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：审核管理列表
 */
<template>
  <div class="data-container">
    <h3>审核管理</h3>
    <el-table
      :data="list"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
    >
      <el-table-column align="center" label="企业编号">
        <template #default="scope">
          <span>{{ scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="企业编号">
        <template #default="scope">
          <span>{{ scope.row.merchantNo }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="企业名称">
        <template #default="scope">
          <span>{{ scope.row.merchantName }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="企业营业执照号">
        <template #default="scope">
          <span>{{ scope.row.merchantNo }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button @click="searchDetail(scope.row)" type="text" size="small">查看</el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button @click="itPass(scope.row)" type="text" size="small">通过</el-button>
          <el-button @click="itReject(scope.row)" type="text" size="small">驳回</el-button>
        </template>
      </el-table-column>
    </el-table>

    <Detail :dialog-visible.sync="dialogVisible" @refresh-list="getList" :tenant-id="tenantId" />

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
import Detail from '@/views/firm/detail.vue'
import { OneApprove, storeList } from '@/api/firm'
import Pagination from '@/components/Pagination/index.vue'

interface FirmRow {
  id: string
  merchantNo: string
  merchantName: string
}

interface PageData {
  items: FirmRow[]
  page: number
  pageSize: number
  counts: number
}

const list = ref<FirmRow[]>([])
const pageNo = ref(1)
const pageSize = ref(10)
const dialogVisible = ref(false)
const tenantId = ref(0)
const total = ref(0)
const id = ref('')
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

const form = ref({ auditStatus: '1', merchantName: '', merchantType: '', mobile: '' })

onMounted(() => {
  getList()
})

async function getList() {
  const data = (await storeList(form.value, pageNo.value, pageSize.value)) as unknown as PageData
  list.value = data.items
  pageNo.value = data.page
  pageSize.value = data.pageSize
  total.value = data.counts
}

function searchDetail(value: FirmRow) {
  tenantId.value = Number(value.id)
  dialogVisible.value = true
}

async function itPass(value: FirmRow) {
  id.value = value.id
  try {
    await ElMessageBox.confirm('确定通过吗?', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await pass()
  } catch {
    ElMessage({ type: 'info', message: '已取消' })
  }
}

async function pass() {
  const res = await OneApprove(2, id.value)
  if (res) {
    ElMessage({ message: '通过失败', type: 'error', duration: 2 * 1000 })
  } else {
    ElMessage({ message: '通过成功', type: 'info', duration: 2 * 1000 })
    dialogVisible.value = false
    getList()
  }
}

async function reject() {
  const res = await OneApprove(3, id.value)
  if (res) {
    ElMessage({ message: '驳回失败', type: 'error', duration: 2 * 1000 })
  } else {
    ElMessage({ message: '驳回成功', type: 'info', duration: 2 * 1000 })
    dialogVisible.value = false
    getList()
  }
}

async function itReject(value: FirmRow) {
  id.value = value.id
  try {
    await ElMessageBox.confirm('确定驳回吗?', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await reject()
  } catch {
    ElMessage({ type: 'info', message: '已取消' })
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
</style>
