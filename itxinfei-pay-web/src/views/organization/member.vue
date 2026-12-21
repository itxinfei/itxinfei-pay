/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：成员管理列表
 */
<template>
  <div class="data-container">
    <h3>成员管理</h3>
    <el-row type="flex" justify="end" class="add">
      <el-button type="primary" size="medium" @click="openSkuDialog">新增</el-button>
    </el-row>

    <el-form :inline="true" size="medium" class="forms">
      <el-form-item label="账户/用户名:">
        <el-input placeholder="请输入" v-model="memberForm.username" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="searchMember">查询</el-button>
      </el-form-item>
    </el-form>

    <el-table
      v-loading="listLoading"
      :data="list"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
    >
      <el-table-column align="center" label="成员序号">
        <template #default="scope">
          <span>{{ scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="账号">
        <template #default="scope">
          <span>{{ scope.row.mobile }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="用户名">
        <template #default="scope">
          <div v-if="scope.row.username">
            <span>{{ scope.row.username }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column align="center" label="所属门店">
        <template #default="scope">
          <span>{{ scope.row.storeName }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button @click="updateClick(scope.row)" type="text" size="small">编辑</el-button>
          <el-button @click="deleteClick(scope.row)" type="text" size="small">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <AddMember :dialog-visible.sync="dialogVisible" @refresh-list="getList" />
    <UpdateMember :dialog-visible.sync="dialogVisible1" @refresh-list="getList" :member-id="memberId" />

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
import { getMemberData, delMember } from '@/api/organization'
import AddMember from '@/views/organization/addMember.vue'
import Pagination from '@/components/Pagination/index.vue'
import UpdateMember from '@/views/organization/updateMember.vue'

interface MemberRow {
  id: number
  mobile: string
  username: string
  storeName: string
}

const list = ref<MemberRow[]>([])
const pageNo = ref(1)
const pageSize = ref(10)
const dialogVisible = ref(false)
const dialogVisible1 = ref(false)
const total = ref(0)
const memberId = ref('')
const delId = ref(0)
const listLoading = ref(false)
const memberForm = ref({ username: '' })
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(() => {
  getList()
})

async function getList() {
  listLoading.value = true
  const data = (await getMemberData(pageNo.value, pageSize.value, memberForm.value)) as unknown as { items: MemberRow[] }
  list.value = data.items
  total.value = list.value.length
  listLoading.value = false
}

async function searchMember() {
  const data = (await getMemberData(pageNo.value, pageSize.value, memberForm.value)) as unknown as { items: MemberRow[] }
  list.value = data.items
  memberForm.value.username = ''
}

function updateClick(value: MemberRow) {
  memberId.value = String(value.id)
  dialogVisible1.value = true
}

function openSkuDialog() {
  dialogVisible.value = true
}

async function deleteClick(value: MemberRow) {
  delId.value = value.id
  try {
    await ElMessageBox.confirm('确认删除吗?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await delData()
  } catch {
    ElMessage({ type: 'info', message: '已取消删除' })
  }
}

async function delData() {
  const data = await delMember(delId.value)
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
</style>
