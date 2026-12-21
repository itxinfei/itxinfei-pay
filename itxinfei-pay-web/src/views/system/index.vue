/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：角色管理列表 + 权限分配树
 */
<template>
  <div class="data-container">
    <h3>角色管理</h3>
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
      style="width: 70%"
      class="tables"
    >
      <el-table-column align="center" label="角色编号">
        <template #default="scope">
          <span>{{ scope.row.code }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="角色名称">
        <template #default="scope">
          <span>{{ scope.row.name }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button @click="updateClick(scope.row)" type="text" size="small">编辑</el-button>
          <el-button @click="delClick(scope.row)" type="text" size="small">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="trees">
      <h4>权限分配</h4>
      <el-tree
        ref="treeRef"
        :data="treeData"
        show-checkbox
        node-key="id"
        highlight-current
        :props="defaultProps"
        @check-change="getdata"
        style="width:200px"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, type ElTree } from 'element-plus'
import { getRolesList, delRoles } from '@/api/system'
import UpdateRole from '@/views/system/updateRole.vue'

interface RoleRow {
  id: string
  code: string
  name: string
}

interface PageData {
  items: RoleRow[]
}

interface TreeNode {
  id: number
  label: string
  children?: TreeNode[]
}

const list = ref<RoleRow[]>([])
const pageNo = ref(1)
const pageSize = ref(10)
const listLoading = ref(false)
const skuName = ref('')
const treeRef = ref<InstanceType<typeof ElTree>>()
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

const treeData = ref<TreeNode[]>([
  { id: 1, label: '账户管理', children: [{ id: 8, label: '账户中心' }, { id: 9, label: '资质申请' }] },
  { id: 2, label: '支付应用管理', children: [{ id: 10, label: '应用管理' }, { id: 11, label: '开始支付' }, { id: 12, label: '应用财务对账' }, { id: 13, label: '应用交易总览' }] },
  { id: 3, label: '组织管理', children: [{ id: 14, label: '门店管理' }, { id: 15, label: '成员管理' }] },
  { id: 4, label: '企业管理', children: [{ id: 16, label: '企业管理' }, { id: 17, label: '审核管理' }, { id: 18, label: '会员管理' }] },
  { id: 5, label: '服务类型管理', children: [{ id: 19, label: '服务类型管理' }] },
  { id: 6, label: '系统管理', children: [{ id: 20, label: '角色管理' }, { id: 21, label: '管理员管理' }] },
  { id: 7, label: '账单管理', children: [{ id: 22, label: '往来对账' }] }
])

const defaultProps = { children: 'children', label: 'label' }

const bodys = ref<Record<string, unknown>>({})

onMounted(() => {
  getList()
})

async function getList() {
  listLoading.value = true
  const data = (await getRolesList(bodys.value, '')) as unknown as PageData
  list.value = data.items
  listLoading.value = false
}

function searchSku() {
  getList()
}

function openSkuDialog() {
  // 原项目未实现新增弹窗逻辑，保留按钮
}

function updateClick(_value: RoleRow) {
  // 原项目未实现编辑弹窗逻辑
}

function getdata() {
  // 权限树勾选回调，原项目仅 console.log
}

async function delClick(value: RoleRow) {
  const res = await delRoles(value.id)
  if (!res) {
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
  overflow: hidden;

  .tables {
    float: left;
  }

  .trees {
    float: left;
    margin-left: 70px;
    margin-top: -20px;
  }
}
</style>
