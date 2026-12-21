/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：开始支付页（C扫B / B扫C）
 */
<template>
  <div class="start-container">
    <h2>开启支付</h2>
    <el-row type="flex" justify="end" class="add" />
    <p>您好，如果您已正确配置支付参数，可以使用以下服务类型开启支付，请选择：</p>
    <el-button type="primary" size="medium" @click="openSkuDialog">设置默认支付方式</el-button>
    <div class="content">
      <el-form ref="formRef" :model="form" label-width="140px">
        <el-form-item label="订单详情">
          <el-input placeholder="请输入订单详情" v-model="form.subject" />
        </el-form-item>
        <el-form-item label="订单金额">
          <el-input placeholder="请输入金额" v-model="form.totalAmount" type="number" @input="BlurText" />
        </el-form-item>
      </el-form>
      <div class="stepOne">
        <p class="center">
          <img src="/img/ctob.png" alt="" v-if="!isCode" class="imgs">
          <img :src="codes" alt="" v-if="isCode" class="imgs2">
        </p>
        <p>C扫B</p>
        <el-button type="primary" @click="cTob">生成二维码</el-button>
      </div>
      <div class="stepOne">
        <p class="center">
          <img src="/img/btoc.png" alt="" class="imgs">
        </p>
        <p>B扫C</p>
        <el-button type="primary" @click="bToc">下单开启扫码</el-button>
      </div>
    </div>

    <SetMo :dialog-visible.sync="dialogVisible" @get-app-id="getAppIds" @get-store-id="getStoreIds" />
    <CTob :dialog-visible.sync="dialogVisible1" :code="codes" />
    <BToc :dialog-visible.sync="dialogVisible2" :subject="form.subject" :total-amount="form.totalAmount" />
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage, type FormInstance } from 'element-plus'
import SetMo from '@/views/pay/setMo.vue'
import BToc from '@/views/pay/bToc.vue'
import CTob from '@/views/pay/cTob.vue'
import { getCsaoBCode } from '@/api/pay'

const dialogVisible = ref(false)
const dialogVisible1 = ref(false)
const dialogVisible2 = ref(false)
const isCode = ref(false)
const appId = ref('')
const storeId = ref('')
const codes = ref('')
const form = ref({
  totalAmount: '',
  subject: ''
})

const formRef = ref<FormInstance>()

function openSkuDialog() {
  dialogVisible.value = true
}

function BlurText(e: string) {
  if (Number(e) < 0) {
    ElMessage.warning('不能输入负数')
    form.value.totalAmount = ''
  }
}

async function cTob() {
  appId.value = localStorage.getItem('appId') || ''
  storeId.value = localStorage.getItem('storeId') || ''
  if (appId.value === '' || storeId.value === '') {
    ElMessage.error('请设置默认支付方式')
    return
  }
  if (form.value.subject === '' || form.value.totalAmount === '') {
    ElMessage({ type: 'error', message: '必填项不能为空!' })
    return
  }
  isCode.value = true
  codes.value = (await getCsaoBCode(appId.value, storeId.value, form.value.subject, form.value.totalAmount)) as unknown as string
}

function bToc() {
  appId.value = localStorage.getItem('appId') || ''
  storeId.value = localStorage.getItem('storeId') || ''
  if (appId.value === '' || storeId.value === '') {
    ElMessage.error('请设置默认支付方式')
    return
  }
  dialogVisible2.value = true
}

function getAppIds(value: string) {
  appId.value = value
}

function getStoreIds(value: string) {
  storeId.value = value
}
</script>

<style lang="scss" scoped>
.start-container {
  width: 1200px;
  margin: 0 auto;
  padding: 42px 44px;
  background: var(--card-bg);
  height: 1000px;
}

.content {
  margin-top: 20px;

  &>p {
    font-size: 14px;
    color: var(--text-body);
    line-height: 40px;
  }

  input {
    width: 100%;
  }

  .el-form {
    width: 35%;
    margin: 0 auto;
  }

  .stepOne {
    float: left;
    width: 250px;
    text-align: center;
    margin-left: 240px;
    margin-top: 50px;

    p {
      font-size: 14px;
      color: var(--text-secondary);
      margin-top: 70px;
    }

    .center {
      margin-top: 20px;
      margin-left: 40px;
      width: 182px;
      height: 191px;
      background: var(--el-color-primary-light-9);

      .imgs {
        margin-top: 40px;
      }
    }
  }
}
</style>
