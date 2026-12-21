/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：应用设置（分步：基础信息 → 服务类型 → 配置参数）
 */
<template>
  <div class="pay-container">
    <h3>应用设置</h3>
    <el-steps :active="step" simple style="margin-top: 20px">
      <el-step title="基础信息" @click="goOne" />
      <el-step title="服务类型" @click="goTwo" />
      <el-step title="配置参数" @click="goThree" />
    </el-steps>

    <div class="oneStep" v-show="step === 0">
      <el-form ref="formRef" :model="forms" label-width="120px">
        <el-form-item label="应用名称：">
          <el-input placeholder="请输入应用名称" v-model="forms.appName" />
        </el-form-item>
        <el-form-item label="应用公钥：">
          <el-input placeholder="请输入应用公钥" v-model="forms.publicKey" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="save" round>保存</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div v-show="step === 1 && godeploy === true" class="twoStep">
      <el-table
        :data="serveList"
        fit
        stripe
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
        <el-table-column label="操作" width="300" align="center">
          <template #default="scope">
            <el-button @click="startService(scope.row)" type="text" size="small" :disabled="scope.row.state">开启服务</el-button>
            <el-button @click="setRealParams(scope.row)" type="text" size="small" :disabled="!scope.row.state">配置实际支付渠道</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div class="threeStep" v-show="step === 2">
      <el-table
        :data="realList"
        fit
        stripe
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
        <el-table-column label="操作" width="150" align="center">
          <template #default="scope">
            <el-button @click="setParam(scope.row)" type="text" size="small">配置参数</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="setParams">
        <el-form ref="formRef" :model="form" label-width="140px" v-show="!isWx && showParam">
          <el-form-item label="配置名称：" class="firstItem">
            <el-input placeholder="请输入配置名称" v-model="setName" />
            <el-select v-model="values" placeholder="调用配置" class="elSelect">
              <el-option
                v-for="item in options"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="支付宝公钥：">
            <el-input placeholder="请输入支付宝公钥" v-model="form.alipayPublicKey" />
          </el-form-item>
          <el-form-item label="APP私钥：">
            <el-input placeholder="请输入APP私钥" v-model="form.rsaPrivateKey" />
          </el-form-item>
          <el-form-item label="支付宝APPID：">
            <el-input placeholder="请输入支付宝APPID" v-model="form.appId" />
          </el-form-item>
          <el-form-item label="同步通知地址">
            <el-input placeholder="请输入同步通知地址" v-model="form.returnUrl" />
          </el-form-item>
          <el-form-item label="异步通知地址">
            <el-input placeholder="请输入异步通知地址" v-model="form.notifyUrl" />
          </el-form-item>
          <el-form-item class="btnParent">
            <el-button type="primary" @click="onSubmit" round class="btn">保存</el-button>
          </el-form-item>
        </el-form>

        <el-form ref="formRef" :model="wxform" label-width="140px" v-show="isWx && showParam">
          <el-form-item label="配置名称：" class="firstItem">
            <el-input placeholder="请输入配置名称" v-model="setNames" />
            <el-select v-model="values" placeholder="调用配置" class="elSelect">
              <el-option
                v-for="item in options"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="微信appId：">
            <el-input placeholder="请输入appId" v-model="wxform.appID" />
          </el-form-item>
          <el-form-item label="应用秘钥：">
            <el-input placeholder="请输入应用秘钥" v-model="wxform.appSecret" />
          </el-form-item>
          <el-form-item label="微信安全码Key：">
            <el-input placeholder="请输入安全码" v-model="wxform.key" />
          </el-form-item>
          <el-form-item label="异步通知地址：">
            <el-input placeholder="请输入同步通知地址" v-model="wxform.returnUrl" />
          </el-form-item>
          <el-form-item label="商户ID：">
            <el-input placeholder="请输入合作者PID" v-model="wxform.mchID" />
          </el-form-item>
          <el-form-item label="支付秘钥：">
            <el-input placeholder="请输入支付秘钥" v-model="wxform.payKey" />
          </el-form-item>
          <el-form-item class="btnParent">
            <el-button type="primary" @click="wxSubmit" round class="btn">保存</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>

    <div v-show="step === 3 && !open" class="openBox">
      <el-button @click="opens" type="danger">确认开启</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, type FormInstance } from 'element-plus'
import {
  createApp,
  getServiceType,
  boundRoad,
  getAppList,
  updateApp,
  searchIsBindService
} from '@/api/pay'
import {
  setParams,
  getAllPayChannel,
  getPayChannelFromPayCode,
  getPayChannelIncludeOnlyPayParams,
  updateRealPayParam
} from '@/api/channel'

interface ChannelItem {
  id: string
  channelName: string
  channelCode: string
  state: boolean
}

interface FormState {
  appId: string
  rsaPrivateKey: string
  notifyUrl: string
  returnUrl: string
  url: string
  chareset: string
  format: string
  alipayPublicKey: string
  signtype: string
}

interface WxFormState {
  appID: string
  appSecret: string
  key: string
  mchID: string
  payKey: string
  returnUrl: string
}

const route = useRoute()
const router = useRouter()

const step = ref(0)
const open = ref(false)
const setName = ref('')
const setNames = ref('')
const godeploy = ref(true)
const godeploys = ref(false)
const options = ref([
  { value: '选项1', label: '支付宝web' },
  { value: '选项2', label: '微信移动端' }
])
const serveList = ref<ChannelItem[]>([])
const filterData = ref<unknown[]>([])
const values = ref('')
const dialogVisible = ref(false)
const realParam = ref(false)
const form = ref<FormState>({
  appId: '',
  rsaPrivateKey: '',
  notifyUrl: '',
  returnUrl: '',
  url: 'https://openapi.alipaydev.com/gateway.do',
  chareset: 'UTF-8',
  format: 'json',
  alipayPublicKey: '',
  signtype: 'RSA2'
})
const wxform = ref<WxFormState>({
  appID: '',
  appSecret: '',
  key: '',
  mchID: '',
  payKey: '',
  returnUrl: ''
})
const realList = ref<ChannelItem[]>([])
const code = ref('')
const appIds = ref('')
const payCodes = ref<string[]>([])
const setParasData = ref<Record<string, string | number | null>>({
  channelName: '',
  param: '',
  payChannel: '',
  platformChannelCode: '',
  appId: '',
  id: null
})
const forms = ref({
  appName: '',
  publicKey: '',
  merchantId: '',
  notifyUrl: '',
  appId: ''
})
const realForm = ref({
  appId: '',
  platformChannel: '',
  payChannel: ''
})
const realParams = ref<Record<string, unknown>>({})
const isWx = ref(false)
const showParam = ref(false)
const paramId = ref('')
const paramStep = ref('')
const AllData = ref<Record<string, unknown>[]>([])
const filterDatas = ref<Record<string, unknown>[]>([])
const isB2c = ref(false)
const isC2b = ref(false)

const formRef = ref<FormInstance>()
const headerCellStyle = { color: 'var(--sidebar-active)', background: 'var(--header-bg)' }

onMounted(() => {
  paramId.value = route.params.id as string
  paramStep.value = route.params.step as string
  step.value = Number(paramStep.value)
  if (paramId.value === '0') {
    // 新建应用
  } else {
    getAppLists()
    appIds.value = paramId.value
    getHigh()
  }
})

async function getHigh() {
  const ret = await searchIsBindService(paramId.value, 'shanju_b2c')
  isB2c.value = ret !== 0
  const rets = await searchIsBindService(paramId.value, 'shanju_c2b')
  isC2b.value = rets !== 0
  serveList.value = (await getAllPayChannel()) as unknown as ChannelItem[]
  serveList.value.forEach((item) => {
    if (item.channelCode === 'shanju_b2c') {
      item.state = isB2c.value
    } else {
      item.state = isC2b.value
    }
  })
}

async function getAppLists() {
  AllData.value = (await getAppList()) as unknown as Record<string, unknown>[]
  filterDatas.value = AllData.value.filter((item) => {
    return item.appId === paramId.value
  })
  const item = filterDatas.value[0]
  if (item) {
    forms.value.appName = item.appName as string
    forms.value.publicKey = item.publicKey as string
    forms.value.appId = item.appId as string
    forms.value.notifyUrl = item.notifyUrl as string
    forms.value.merchantId = item.merchantId as string
  }
}

async function onSubmit() {
  setParasData.value.channelName = setName.value
  setParasData.value.appId = appIds.value
  setParasData.value.payChannel = code.value
  setParasData.value.param = JSON.stringify(form.value)
  if (form.value.appId === '' || form.value.rsaPrivateKey === '' || form.value.notifyUrl === '' || form.value.returnUrl === '' || form.value.alipayPublicKey === '') {
    ElMessage({ type: 'error', message: '必填项不能为空!' })
    return
  }
  if (paramId.value === '0') {
    await setParams(setParasData.value)
    ElMessage({ type: 'success', message: '添加成功!' })
    router.push('/pay/index')
  } else {
    if (Object.keys(realParams.value).length === 0) {
      await setParams(setParasData.value)
      ElMessage({ type: 'success', message: '添加成功!' })
      router.push('/pay/index')
    } else {
      setParasData.value.id = realParams.value.id as string
      await updateRealPayParam(setParasData.value)
      ElMessage({ type: 'success', message: '修改成功!' })
      router.push('/pay/index')
    }
  }
}

async function wxSubmit() {
  setParasData.value.channelName = setNames.value
  setParasData.value.appId = appIds.value
  setParasData.value.payChannel = code.value
  if (wxform.value.appID === '' || wxform.value.appSecret === '' || wxform.value.key === '' || wxform.value.mchID === '' || wxform.value.payKey === '' || wxform.value.returnUrl === '') {
    ElMessage({ type: 'error', message: '必填项不能为空!' })
    return
  }
  setParasData.value.param = JSON.stringify(wxform.value)
  if (paramId.value === '0') {
    await setParams(setParasData.value)
    ElMessage({ type: 'success', message: '添加成功!' })
    router.push('/pay/index')
  } else {
    if (Object.keys(realParams.value).length === 0) {
      await setParams(setParasData.value)
      ElMessage({ type: 'success', message: '添加成功!' })
      router.push('/pay/index')
    } else {
      setParasData.value.id = realParams.value.id as string
      await updateRealPayParam(setParasData.value)
      ElMessage({ type: 'success', message: '修改成功!' })
      router.push('/pay/index')
    }
  }
}

async function startService(value: ChannelItem) {
  value.state = true
  payCodes.value = []
  payCodes.value.push(value.channelCode)
  await boundRoad(appIds.value, payCodes.value.join(','))
}

async function setParam(value: ChannelItem) {
  showParam.value = true
  code.value = value.channelCode

  if (paramId.value !== '0') {
    realForm.value.appId = appIds.value
    realForm.value.payChannel = code.value
    realParams.value = (await getPayChannelIncludeOnlyPayParams(realForm.value.appId, realForm.value.platformChannel, realForm.value.payChannel)) as unknown as Record<string, unknown>
  }

  setTimeout(() => {
    if (value.channelCode === 'WX_JSAPI' || value.channelCode === 'WX_MICROPAY') {
      if (Object.keys(realParams.value).length !== 0) {
        if (value.channelCode === realParams.value.payChannel) {
          setNames.value = realParams.value.channelName as string
          const param = JSON.parse(realParams.value.param as string) as unknown as WxFormState
          wxform.value.appID = param.appID
          wxform.value.appSecret = param.appSecret
          wxform.value.key = param.key
          wxform.value.mchID = param.mchID
          wxform.value.payKey = param.payKey
          wxform.value.returnUrl = param.returnUrl
        }
      }
      isWx.value = true
    } else {
      if (Object.keys(realParams.value).length !== 0) {
        if (value.channelCode === realParams.value.payChannel) {
          setName.value = realParams.value.channelName as string
          const param = JSON.parse(realParams.value.param as string) as unknown as FormState
          form.value.appId = param.appId
          form.value.rsaPrivateKey = param.rsaPrivateKey
          form.value.notifyUrl = param.notifyUrl
          form.value.returnUrl = param.returnUrl
          form.value.alipayPublicKey = param.alipayPublicKey
        }
      }
      isWx.value = false
    }
  }, 10)
}

function opens() {
  open.value = true
}

async function save() {
  if (paramId.value === '0') {
    const res = (await createApp(forms.value)) as unknown as Record<string, unknown>
    appIds.value = res.appId as string
    await getServeType()
  } else {
    const res = (await updateApp(forms.value)) as unknown as Record<string, unknown>
    appIds.value = res.appId as string
    const ret = await searchIsBindService(paramId.value, 'shanju_b2c')
    isB2c.value = ret !== 0
    const rets = await searchIsBindService(paramId.value, 'shanju_c2b')
    isC2b.value = rets !== 0
    serveList.value = (await getAllPayChannel()) as unknown as ChannelItem[]
    serveList.value.forEach((item) => {
      if (item.channelCode === 'shanju_b2c') {
        item.state = isB2c.value
      } else {
        item.state = isC2b.value
      }
    })
  }
  step.value = 1
}

function goOne() {
  step.value = 0
}

async function goTwo() {
  step.value = 1
  godeploy.value = true
  showParam.value = false

  if (paramId.value !== '0') {
    const ret = await searchIsBindService(paramId.value, 'shanju_b2c')
    isB2c.value = ret !== 0
    const rets = await searchIsBindService(paramId.value, 'shanju_c2b')
    isC2b.value = rets !== 0
    serveList.value = (await getAllPayChannel()) as unknown as ChannelItem[]
    serveList.value.forEach((item) => {
      if (item.channelCode === 'shanju_b2c') {
        item.state = isB2c.value
      } else {
        item.state = isC2b.value
      }
    })
  }
}

function goThree() {
  step.value = 2
  godeploy.value = false
}

async function getServeType() {
  serveList.value = (await getAllPayChannel()) as unknown as ChannelItem[]
  serveList.value.forEach((item) => {
    item.state = false
  })
}

async function setRealParams(value: ChannelItem) {
  setParasData.value.platformChannelCode = value.channelCode
  realForm.value.platformChannel = value.channelCode
  step.value = 2

  realList.value = (await getPayChannelFromPayCode(value.channelCode)) as unknown as ChannelItem[]

  if (value.channelCode === 'shanju_c2b') {
    realParam.value = true
  }
}
</script>

<style lang="scss" scoped>
.pay-container {
  width: 1200px;
  margin: 0 auto;
  padding: 42px 44px;
  background: var(--card-bg);
  height: auto;

  .oneStep {
    width: 330px;
    margin: 0 auto;
    margin-top: 125px;

    button {
      width: 120px;
      margin-top: 50px;
    }
  }

  .twoStep {
    margin-top: var(--space-3);
  }

  .threeStep {
    width: 100%;
    margin: 0 auto;
    margin-top: var(--space-3);

    input {
      width: 340px;
    }

    h3 {
      text-align: center;
      margin: 50px 0 60px 0;
    }

    .firstItem {
      position: relative;

      .elSelect {
        position: absolute;
        right: 60px;
        top: 0px;

        input {
          width: 100px;
        }
      }
    }
  }

  .openBox {
    button {
      width: 150px;
      height: 50px;
      display: block;
      margin: 0 auto;
      margin-top: 200px;
    }
  }
}

.setParams {
  width: 650px;
  margin: 0 auto;
  margin-top: 35px;
}

.btnParent {
  .btn {
    margin-left: 100px;
  }
}
</style>
