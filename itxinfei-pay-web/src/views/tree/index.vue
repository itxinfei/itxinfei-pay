/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：树形过滤示例页
 */
<template>
  <div class="app-container">
    <el-input
      v-model="filterText"
      placeholder="Filter keyword"
      style="margin-bottom:30px;"
    />
    <el-tree
      ref="treeRef"
      :data="data2"
      :props="defaultProps"
      :filter-node-method="filterNode"
      class="filter-tree"
      default-expand-all
    />
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import type { ElTree } from 'element-plus'

interface TreeNode {
  id: number
  label: string
  children?: TreeNode[]
}

const filterText = ref('')
const treeRef = ref<InstanceType<typeof ElTree>>()

const data2 = ref<TreeNode[]>([
  {
    id: 1,
    label: 'Level one 1',
    children: [{
      id: 4,
      label: 'Level two 1-1',
      children: [{ id: 9, label: 'Level three 1-1-1' }, { id: 10, label: 'Level three 1-1-2' }]
    }]
  },
  {
    id: 2,
    label: 'Level one 2',
    children: [{ id: 5, label: 'Level two 2-1' }, { id: 6, label: 'Level two 2-2' }]
  },
  {
    id: 3,
    label: 'Level one 3',
    children: [{ id: 7, label: 'Level two 3-1' }, { id: 8, label: 'Level two 3-2' }]
  }
])

const defaultProps = { children: 'children', label: 'label' }

function filterNode(value: string, data: TreeNode): boolean {
  if (!value) return true
  return Boolean(data.label && data.label.indexOf(value) !== -1)
}

watch(filterText, (value) => {
  treeRef.value?.filter(value)
})
</script>
