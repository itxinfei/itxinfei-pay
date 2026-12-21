/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：应用交易总览（路由中已注释，保留实现）
 */
<template>
  <div class="bill-container">
    <h3>应用交易总览</h3>
    <el-date-picker
      v-model="value1"
      type="daterange"
      range-separator="~"
      value-format="yyyy-MM-dd"
      @change="changes"
      start-placeholder="开始日期"
      end-placeholder="结束日期"
    />
    <p>汇总数据</p>
    <el-table :data="list" fit highlight-current-row border stripe style="width: 100%">
      <el-table-column align="center" label="总交易额"><template #default="scope"><span>{{ scope.row.totalAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="退款金额"><template #default="scope"><span>{{ scope.row.refundAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="成功交易金额"><template #default="scope"><span>{{ scope.row.successAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="手续费"><template #default="scope"><span>{{ scope.row.fee }}</span></template></el-table-column>
      <el-table-column align="center" label="净收入"><template #default="scope"><span>{{ scope.row.incomeAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="发起笔数"><template #default="scope"><span>{{ scope.row.requestNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="退款笔数"><template #default="scope"><span>{{ scope.row.refundNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="成功笔数"><template #default="scope"><span>{{ scope.row.successNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="转化率"><template #default="scope"><span>{{ scope.row.conversion }}</span></template></el-table-column>
      <el-table-column align="center" label="平均订单金额"><template #default="scope"><span>{{ scope.row.avgAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="平均费率"><template #default="scope"><span>{{ scope.row.avgRate }}</span></template></el-table-column>
    </el-table>

    <p>各渠道交易数据</p>
    <el-table :data="channelList" fit highlight-current-row border stripe style="width: 100%">
      <el-table-column align="center" label="渠道名称"><template #default="scope"><span>{{ scope.row.channelName }}</span></template></el-table-column>
      <el-table-column align="center" label="总交易额"><template #default="scope"><span>{{ scope.row.totalAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="退款金额"><template #default="scope"><span>{{ scope.row.refundAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="成功交易金额"><template #default="scope"><span>{{ scope.row.successAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="手续费"><template #default="scope"><span>{{ scope.row.fee }}</span></template></el-table-column>
      <el-table-column align="center" label="净收入"><template #default="scope"><span>{{ scope.row.incomeAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="发起笔数"><template #default="scope"><span>{{ scope.row.requestNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="退款笔数"><template #default="scope"><span>{{ scope.row.refundNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="成功笔数"><template #default="scope"><span>{{ scope.row.successNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="转化率"><template #default="scope"><span>{{ scope.row.conversion }}</span></template></el-table-column>
      <el-table-column align="center" label="平均订单金额"><template #default="scope"><span>{{ scope.row.avgAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="平均费率"><template #default="scope"><span>{{ scope.row.avgRate }}</span></template></el-table-column>
    </el-table>

    <p>各应用交易数据</p>
    <el-table :data="typeList" fit highlight-current-row border stripe style="width: 100%">
      <el-table-column align="center" label="应用名称"><template #default="scope"><span>{{ scope.row.appName }}</span></template></el-table-column>
      <el-table-column align="center" label="总交易额"><template #default="scope"><span>{{ scope.row.totalAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="退款金额"><template #default="scope"><span>{{ scope.row.refundAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="成功交易金额"><template #default="scope"><span>{{ scope.row.successAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="手续费"><template #default="scope"><span>{{ scope.row.fee }}</span></template></el-table-column>
      <el-table-column align="center" label="净收入"><template #default="scope"><span>{{ scope.row.incomeAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="发起笔数"><template #default="scope"><span>{{ scope.row.requestNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="退款笔数"><template #default="scope"><span>{{ scope.row.refundNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="成功笔数"><template #default="scope"><span>{{ scope.row.successNumber }}</span></template></el-table-column>
      <el-table-column align="center" label="转化率"><template #default="scope"><span>{{ scope.row.conversion }}</span></template></el-table-column>
      <el-table-column align="center" label="平均订单金额"><template #default="scope"><span>{{ scope.row.avgAmount }}</span></template></el-table-column>
      <el-table-column align="center" label="平均费率"><template #default="scope"><span>{{ scope.row.avgRate }}</span></template></el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useUserStore } from '@/store/modules/user'
import { getDealCollect, getAllDealFromAppType, getAllDealFromChannel } from '@/api/pay'

const userStore = useUserStore()
const list = ref<unknown[]>([])
const typeList = ref<unknown[]>([])
const channelList = ref<unknown[]>([])
const form = ref({ endTime: '', merchantId: 0, startTime: '' })
const value1 = ref<string[]>([])

onMounted(() => {
  getList()
  getClassList()
})

async function getList() {
  list.value = []
  form.value.merchantId = userStore.tenantId
  const res = await getDealCollect(form.value)
  list.value.push(res)
  value1.value = []
}

async function getClassList() {
  typeList.value = (await getAllDealFromAppType()) as unknown as unknown[]
  channelList.value = (await getAllDealFromChannel()) as unknown as unknown[]
}

function changes() {
  if (value1.value.length === 2) {
    form.value.endTime = value1.value[1]
    form.value.startTime = value1.value[0]
  }
  getList()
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
