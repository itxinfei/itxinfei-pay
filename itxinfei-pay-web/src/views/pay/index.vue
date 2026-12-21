/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：支付应用管理 - 应用列表
 */
<template>
  <div class="app-container">
    <h3>我的支付</h3>
    <el-row type="flex" justify="end" class="add">
      <el-button type="primary" size="medium" @click="openTaskDialog">创建应用</el-button>
    </el-row>
    <el-table
      style="width: 100%"
      :data="list"
      :header-cell-style="headerCellStyle"
    >
      <el-table-column align="center" label="应用ID">
        <template #default="scope">
          <span>{{ scope.row.appId }}</span>
        </template>
      </el-table-column>

      <el-table-column align="center" label="应用名称">
        <template #default="scope">
          <span>{{ scope.row.appName }}</span>
        </template>
      </el-table-column>

      <el-table-column align="center" label="应用公钥">
        <template #default="scope">
          <span>{{ scope.row.publicKey }}</span>
        </template>
      </el-table-column>

      <el-table-column label="获取支付参数" width="150" align="center">
        <template #default="scope">
          <el-button @click="getDetail(scope.row)" type="text" size="small">获取</el-button>
        </template>
      </el-table-column>

      <el-table-column label="操作" width="150" align="center">
        <template #default="scope">
          <el-button @click="handleClick(scope.row)" type="text" size="small">编辑</el-button>
          <el-button @click="setData(scope.row)" type="text" size="small">配置</el-button>
        </template>
      </el-table-column>
    </el-table>

    <GetPayParams :dialog-visible.sync="dialogVisible" :app-id="appIds" />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getAppList } from '@/api/pay'
import GetPayParams from '@/views/pay/getPayParams.vue'

interface AppItem {
  appId: string
  appName: string
  publicKey: string
}

const router = useRouter()
const list = ref<AppItem[]>([])
const dialogVisible = ref(false)
const appIds = ref('')

const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(async () => {
  await getList()
})

async function getList() {
  const data = await getAppList()
  list.value = data as unknown as AppItem[]
}

function openTaskDialog() {
  router.push({ path: '/pay/set/0/0' })
}

function handleClick(value: AppItem) {
  router.push({ path: `/pay/set/${value.appId}/0` })
}

function getDetail(value: AppItem) {
  dialogVisible.value = true
  appIds.value = value.appId
}

function setData(value: AppItem) {
  router.push({ path: `/pay/set/${value.appId}/1` })
}
</script>

<style lang="scss" scoped>
.app-container {
  width: 1200px;
  margin: 0 auto;
  padding: 42px 44px;
  background: var(--card-bg);
  height: 100%;

  .add {
    margin-bottom: var(--space-2);
  }
}
</style>
