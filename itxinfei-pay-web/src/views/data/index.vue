/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：数据看板页（占位，原项目为静态表格）
 */
<template>
  <div class="data-container">
    <h3>数据看板</h3>
    <el-table
      v-loading="listLoading"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
    >
      <el-table-column align="center" label="总交易额"><template #default="scope"><span>1</span></template></el-table-column>
      <el-table-column align="center" label="退款金额"><template #default="scope"><span>2</span></template></el-table-column>
      <el-table-column align="center" label="成功交易金额"><template #default="scope"><span>3</span></template></el-table-column>
      <el-table-column align="center" label="手续费"><template #default="scope"><span>4</span></template></el-table-column>
      <el-table-column align="center" label="净收入"><template #default="scope"><span>5</span></template></el-table-column>
      <el-table-column align="center" label="发起笔数"><template #default="scope"><span>6</span></template></el-table-column>
      <el-table-column align="center" label="退款笔数"><template #default="scope"><span>234</span></template></el-table-column>
      <el-table-column align="center" label="成功笔数"><template #default="scope"><span>234</span></template></el-table-column>
      <el-table-column align="center" label="转化率"><template #default="scope"><span>234</span></template></el-table-column>
      <el-table-column align="center" label="平均订单金额"><template #default="scope"><span>234</span></template></el-table-column>
      <el-table-column align="center" label="平均费率"><template #default="scope"><span>234</span></template></el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'

const listLoading = ref(false)
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }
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
