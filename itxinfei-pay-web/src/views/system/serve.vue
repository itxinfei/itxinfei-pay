/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：管理员管理列表
 */
<template>
  <div class="data-container">
    <h3>管理员管理</h3>
    <el-row type="flex" justify="end" class="add">
      <el-button type="primary" size="medium" @click="openSkuDialog">新增</el-button>
    </el-row>

    <el-form :inline="true" size="medium" class="forms">
      <el-form-item label="账户/用户名:">
        <el-input v-model="skuName" placeholder="请输入" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="searchSku">查询</el-button>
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
      <el-table-column align="center" label="账号名称">
        <template #default="scope">
          <span>{{ scope.row.username }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="角色名称">
        <template #default="scope">
          <span>{{ scope.row.roleName }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="租户id">
        <template #default="scope">
          <span>{{ scope.row.tenantId }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button @click="updateClick(scope.row)" type="text" size="small">编辑</el-button>
          <el-button @click="delClick(scope.row)" type="text" size="small">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <AddAdmin :dialog-visible.sync="dialogVisible" @refresh-list="getList" />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getAdminList, delAdmin } from '@/api/system'
import AddAdmin from '@/views/system/addAdmin.vue'

interface AdminRow {
  username: string
  roleName: string
  tenantId: number
}

interface PageData {
  items: AdminRow[]
}

const list = ref<AdminRow[]>([])
const pageNo = ref(1)
const pageSize = ref(10)
const dialogVisible = ref(false)
const listLoading = ref(false)
const skuName = ref('')
const bodys = ref<Record<string, unknown>>({})
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(() => {
  getList()
})

async function getList() {
  listLoading.value = true
  const data = (await getAdminList(bodys.value)) as unknown as PageData
  list.value = data.items
  listLoading.value = false
}

function searchSku() {
  getList()
}

function openSkuDialog() {
  dialogVisible.value = true
}

function updateClick(_value: AdminRow) {
  // 原项目未实现编辑弹窗逻辑
}

async function delClick(value: AdminRow) {
  const res = await delAdmin(value.username)
  if (res) {
    // 原项目判断逻辑不完整，保留行为
  }
  getList()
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
