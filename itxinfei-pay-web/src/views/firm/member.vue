/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：会员管理列表
 */
<template>
  <div class="data-container">
    <h3>会员管理</h3>
    <el-table
      :data="list"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
    >
      <el-table-column align="center" label="手机号">
        <template #default="scope">
          <span>{{ scope.$index + 1 }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="手机号">
        <template #default="scope">
          <span>{{ scope.row.mobile }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="用户名">
        <template #default="scope">
          <span>{{ scope.row.username }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="最后一次登录时间">
        <template #default="scope">
          <span>{{ scope.row.lastLoginTime }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button @click="searchClick(scope.row)" type="text" size="small">查看</el-button>
          <el-button @click="delClick(scope.row)" type="text" size="small">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <MemberDetail :dialog-visible.sync="dialogVisible" @refresh-list="getList" :member-id="memberId" />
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
import { ElMessage } from 'element-plus'
import { getMemberMsg, delMember } from '@/api/firm'
import MemberDetail from '@/views/firm/memberDetail.vue'
import Pagination from '@/components/Pagination/index.vue'

interface MemberRow {
  id: number
  mobile: string
  username: string
  lastLoginTime: string
}

interface PageData {
  items: MemberRow[]
  page: number
  pageSize: number
  counts: number
}

const list = ref<MemberRow[]>([])
const pageNo = ref(1)
const pageSize = ref(10)
const dialogVisible = ref(false)
const memberId = ref(0)
const total = ref(0)
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(() => {
  getList()
})

async function getList() {
  const data = (await getMemberMsg(pageNo.value, pageSize.value)) as unknown as PageData
  list.value = data.items
  pageNo.value = data.page
  pageSize.value = data.pageSize
  total.value = data.counts
}

function searchClick(value: MemberRow) {
  dialogVisible.value = true
  memberId.value = value.id
}

async function delClick(value: MemberRow) {
  const data = await delMember(String(value.id))
  if (!data) {
    ElMessage({ message: '删除失败', type: 'error', duration: 2 * 1000 })
  } else {
    ElMessage({ message: '删除成功', type: 'info', duration: 2 * 1000 })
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
