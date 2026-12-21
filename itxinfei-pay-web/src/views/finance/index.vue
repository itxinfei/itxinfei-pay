/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：账户中心页
 */
<template>
  <div class="finance-container">
    <div class="bg">
      <div class="personalInfo">
        <img src="/img/head.png" alt="">
        <div>
          <p>你好，{{ username }}</p>
          <p>账号：{{ mobile }}</p>
          <p><span>服务到期时间:2025.12.30</span><button>续费</button><button>升级</button></p>
        </div>
      </div>

      <div class="content">
        <div>
          <h3>基础信息</h3>
          <p><span>企业名称：</span><span>{{ list.merchantName }}</span></p>
          <p><span>企业营业执照号：</span><span>{{ list.merchantNo }}</span></p>
          <p><span>企业地址：</span><span>{{ list.merchantAddress }}</span></p>
        </div>
        <div>
          <h3>行业类型</h3>
          <p><span>行业类型：</span><span>{{ list.merchantType }}</span></p>
        </div>

        <div>
          <h3>证件上传</h3>
          <div>
            <div class="firm">
              <p>企业营业执照</p>
              <img :src="list.businessLicensesImg" alt="">
            </div>
            <div class="card">
              <p>企业法人身份证</p>
              <img :src="list.idCardAfterImg" alt="">
              <img :src="list.idCardFrontImg" alt="">
            </div>
          </div>
        </div>
        <div>
          <h4>联系人信息</h4>
          <p><span>联系人：</span><span>{{ list.username }}</span></p>
          <p><span>联系人电话：</span><span>{{ list.mobile }}</span></p>
          <p><span>联系人地址：</span><span>{{ list.contactsAddress }}</span></p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getList } from '@/api/finance'

interface MerchantInfo {
  merchantName: string
  merchantNo: string
  merchantAddress: string
  merchantType: string
  businessLicensesImg: string
  idCardAfterImg: string
  idCardFrontImg: string
  username: string
  mobile: string
  contactsAddress: string
}

const list = ref<MerchantInfo>({
  merchantName: '',
  merchantNo: '',
  merchantAddress: '',
  merchantType: '',
  businessLicensesImg: '',
  idCardAfterImg: '',
  idCardFrontImg: '',
  username: '',
  mobile: '',
  contactsAddress: ''
})
const username = ref('')
const mobile = ref('')

onMounted(async () => {
  username.value = localStorage.getItem('username') || ''
  mobile.value = localStorage.getItem('mobile') || ''
  await getLists()
})

async function getLists() {
  const res = (await getList()) as unknown as MerchantInfo
  list.value = { ...list.value, ...res }
}
</script>

<style lang="scss" scoped>
.finance-container {
  width: 100%;
  height: 100%;

  .bg {
    width: 1200px;
    height: 100%;
    margin: 0 auto;
    background: var(--card-bg) url('/img/bg.png') no-repeat top center;
    overflow: hidden;

    .content {
      padding: 0 100px;

      div {
        width: 100%;
        margin-top: var(--space-3);
      }

      div:not(:nth-of-type(1)) {
        border-top: 1px solid rgba(228, 231, 237, 1);
      }

      .firm {
        img {
          width: 200px;
          height: 100px;
        }
      }

      .card {
        img {
          width: 200px;
          height: 100px;
          margin-right: 10px;
        }
      }
    }

    .personalInfo {
      width: 100%;
      height: 289px;

      img {
        float: left;
        margin-left: 150px;
        margin-top: 98px;
      }

      div {
        float: left;
        color: #ffffff;
        margin-left: 31px;
        margin-top: 98px;

        p:nth-child(1) {
          font-size: 24px;
          line-height: 0;
        }

        p:nth-child(2) {
          font-size: 16px;
        }

        p:nth-child(3) {
          font-size: 16px;
          margin-top: 39px;

          span {
            opacity: 0.6;
          }

          button:nth-child(2) {
            width: 84px;
            height: 36px;
            background: rgba(243, 41, 113, 1);
            border-radius: 18px;
            margin-left: 30px;
            border: none;
            opacity: 1;
            color: #ffffff;
          }

          button:nth-child(3) {
            width: 84px;
            height: 36px;
            background: rgba(25, 137, 250, 1);
            border-radius: 18px;
            margin-left: 20px;
            border: none;
            opacity: 1;
            color: #ffffff;
          }
        }
      }
    }
  }
}
</style>
