/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：往来对账页（运营平台）
 */
<template>
  <div class="bill-container">
    <h3>应用财务对账</h3>
    <el-table
      v-loading="listLoading"
      :data="list"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
      v-if="isshow"
    >
      <el-table-column align="center" label="日期">
        <template #default="scope">
          <span>{{ scope.row.transactionTime }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="收入(元)">
        <template #default="scope">
          <span>{{ scope.row.income }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="笔数">
        <template #default="scope">
          <span>{{ scope.row.incomeNo }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="支出(元)">
        <template #default="scope">
          <span>{{ scope.row.expense }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="笔数">
        <template #default="scope">
          <span>{{ scope.row.expenseNo }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="应结金额">
        <template #default="scope">
          <span>{{ scope.row.payAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100" align="center">
        <template #default="scope">
          <el-button @click="detailClick(scope.row)" type="text" size="small">查看明细</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-table
      v-loading="listLoading"
      :data="detailList"
      fit
      highlight-current-row
      :header-cell-style="headerCellStyle"
      style="width: 100%"
      v-if="!isshow"
    >
      <el-table-column align="center" label="订单号">
        <template #default="scope">
          <span>{{ scope.row.tradeNo }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="交易时间">
        <template #default="scope">
          <span>{{ scope.row.transactionTime }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="渠道">
        <template #default="scope">
          <span>{{ scope.row.payChannel }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="订单金额">
        <template #default="scope">
          <span>{{ scope.row.totalAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="实付金额">
        <template #default="scope">
          <span>{{ scope.row.paymentAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="手续费">
        <template #default="scope">
          <span>{{ scope.row.fee }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="实收金额">
        <template #default="scope">
          <span>{{ scope.row.receiveAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="支付状态">
        <template #default="scope">
          <span>{{ scope.row.tradeState }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100" align="center">
        <template #default="scope">
          <el-button @click="backList()" type="text" size="small">返回列表</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useMoney, useMoneyDetail } from '@/api/bill'

interface BillRow {
  transactionTime: string
  income: string
  incomeNo: string
  expense: string
  expenseNo: string
  payAmount: string
  tradeNo: string
  payChannel: string
  totalAmount: string
  paymentAmount: string
  fee: string
  receiveAmount: string
  tradeState: string
}

const list = ref<BillRow[]>([])
const isshow = ref(true)
const detailList = ref<BillRow[]>([])
const listLoading = ref(false)
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(() => {
  getList()
})

async function getList() {
  listLoading.value = true
  list.value = (await useMoney()) as unknown as BillRow[]
  listLoading.value = false
}

async function detailClick(value: BillRow) {
  isshow.value = false
  listLoading.value = true
  detailList.value = (await useMoneyDetail(value.transactionTime)) as unknown as BillRow[]
  listLoading.value = false
}

function backList() {
  isshow.value = true
}
</script>

<style lang="scss" scoped>
.bill-container {
  width: 1200px;
  margin: 0 auto;
  padding: 42px 44px;
  background: var(--card-bg);
  height: 100%;
}
</style>
