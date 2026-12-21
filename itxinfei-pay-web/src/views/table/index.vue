/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：表格示例页（占位，原项目引用了不存在的 articles API）
 */
<template>
  <div class="app-container">
    <el-table
      v-loading="listLoading"
      :data="list"
      element-loading-text="Loading"
      border
      fit
      highlight-current-row
    >
      <el-table-column align="center" label="ID" width="95">
        <template #default="scope">
          {{ scope.$index }}
        </template>
      </el-table-column>
      <el-table-column label="Title">
        <template #default="scope">
          {{ scope.row.title }}
        </template>
      </el-table-column>
      <el-table-column label="Author" width="180" align="center">
        <template #default="scope">
          <span>{{ scope.row.author }}</span>
        </template>
      </el-table-column>
      <el-table-column label="Pageviews" width="110" align="center">
        <template #default="scope">
          {{ scope.row.pageviews }}
        </template>
      </el-table-column>
      <el-table-column label="Status" width="110" align="center">
        <template #default="scope">
          <el-tag :type="statusFilter(scope.row.status)">
            {{ scope.row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column align="center" prop="created_at" label="Created at" width="250">
        <template #default="scope">
          <el-icon><Clock /></el-icon>
          <span>{{ formatTime(scope.row.timestamp) }}</span>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { Clock } from '@element-plus/icons-vue'

interface ArticleRow {
  title: string
  author: string
  pageviews: number
  status: string
  timestamp: string
}

const list = ref<ArticleRow[]>([])
const listLoading = ref(true)

const statusMap: Record<string, 'success' | 'info' | 'danger'> = {
  published: 'success',
  draft: 'info',
  deleted: 'danger'
}

function statusFilter(status: string): 'success' | 'info' | 'danger' {
  return statusMap[status] || 'info'
}

function formatTime(timestamp: string): string {
  if (!timestamp) return ''
  return new Date(timestamp).toISOString()
}

onMounted(() => {
  // 原项目引用了不存在的 articles API，此处留空列表
  listLoading.value = false
})
</script>
