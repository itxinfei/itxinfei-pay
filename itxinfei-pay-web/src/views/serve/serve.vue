/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：支付渠道管理列表
 */
<template>
  <div class="data-container">
    <h3>支付渠道管理</h3>
    <el-table
      v-loading="listLoading"
      :data="list"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
    >
      <el-table-column align="center" label="支付ID">
        <template #default="scope">
          <span>{{ scope.row.id }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="支付名称">
        <template #default="scope">
          <span>{{ scope.row.channelName }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="支付编码">
        <template #default="scope">
          <span>{{ scope.row.channelCode }}</span>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { channelList } from '@/api/serve'

interface ChannelRow {
  id: string
  channelName: string
  channelCode: string
}

const list = ref<ChannelRow[]>([])
const listLoading = ref(false)
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(() => {
  getList()
})

async function getList() {
  listLoading.value = true
  list.value = (await channelList()) as unknown as ChannelRow[]
  listLoading.value = false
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
