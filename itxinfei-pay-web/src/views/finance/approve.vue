/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：资质申请页（企业认证 + 证件上传）
 */
<template>
  <div class="approve-container">
    <h2>资质申请</h2>
    <el-form ref="formRef" :model="form" label-width="140px" class="froms">
      <h3>基础信息</h3>
      <el-form-item label="企业名称">
        <el-input v-model="form.merchantName" placeholder="请输入企业名称" />
      </el-form-item>
      <el-form-item label="企业营业执行编号">
        <el-input v-model="form.merchantNo" placeholder="请输入执行编号" />
      </el-form-item>
      <el-form-item label="企业地址">
        <el-input v-model="form.merchantAddress" type="textarea" :rows="5" placeholder="请输入企业地址" />
      </el-form-item>
      <hr>
      <h3>行业类型</h3>
      <el-form-item label="行业类型">
        <el-select placeholder="请选择行业类型" v-model="form.merchantType">
          <el-option label="教育" value="教育" />
          <el-option label="科学研究" value="科学研究" />
          <el-option label="零售" value="零售" />
        </el-select>
      </el-form-item>
      <hr>
      <h3>证件上传</h3>
      <el-form-item label="上传企业证明" class="files">
        <el-upload
          class="avatar-uploader"
          action="#"
          :show-file-list="false"
          :on-success="handleAvatarSuccess"
          :http-request="uploadImg"
        >
          <img v-if="imageUrl" :src="imageUrl" class="avatar">
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
      </el-form-item>
      <el-form-item label="上传法人身份证" class="idCard">
        <el-upload
          class="avatar-uploader1"
          action="#"
          :show-file-list="false"
          :on-success="handleAvatarSuccess1"
          :http-request="uploadImg1"
        >
          <img v-if="imageUrl1" :src="imageUrl1" class="avatar1">
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
        <el-upload
          class="avatar-uploader2"
          action="#"
          :show-file-list="false"
          :on-success="handleAvatarSuccess2"
          :http-request="uploadImg2"
        >
          <img v-if="imageUrl2" :src="imageUrl2" class="avatar2">
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
      </el-form-item>
      <hr class="clear">
      <h3>联系人信息</h3>
      <el-form-item label="联系人">
        <el-input v-model="form.username" placeholder="请输入联系人" />
      </el-form-item>
      <el-form-item label="联系人地址">
        <el-input type="textarea" :rows="5" placeholder="请输入联系人地址" v-model="form.contactsAddress" />
      </el-form-item>
      <el-form-item>
        <el-button @click="cancel">取消</el-button>
        <el-button @click="submit" type="primary">提交</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, type FormInstance, type UploadRequestOptions } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { setApprove, upload } from '@/api/finance'
import { getList } from '@/api/finance'

const router = useRouter()
const formRef = ref<FormInstance>()

interface ApproveForm {
  contactsAddress: string
  merchantAddress: string
  merchantName: string
  merchantNo: number
  merchantType: string
  password: string
  tenantId: number | null
  idCardAfterImg: string
  idCardFrontImg: string
  businessLicensesImg: string
  auditStatus: string
  username: string
  id: number
}

const form = ref<ApproveForm>({
  contactsAddress: '',
  merchantAddress: '',
  merchantName: '',
  merchantNo: 0,
  merchantType: '',
  password: '',
  tenantId: null,
  idCardAfterImg: '',
  idCardFrontImg: '',
  businessLicensesImg: '',
  auditStatus: '',
  username: '',
  id: 0
})
const imageUrl = ref('')
const imageUrl1 = ref('')
const imageUrl2 = ref('')

onMounted(() => {
  getLists()
})

async function getLists() {
  const res = (await getList()) as unknown as Partial<ApproveForm>
  if (res) {
    form.value.contactsAddress = res.contactsAddress || ''
    form.value.merchantAddress = res.merchantAddress || ''
    form.value.merchantName = res.merchantName || ''
    form.value.merchantNo = res.merchantNo || 0
    form.value.merchantType = res.merchantType || ''
    imageUrl1.value = res.idCardFrontImg || ''
    imageUrl.value = res.businessLicensesImg || ''
    imageUrl2.value = res.idCardAfterImg || ''
    form.value.username = res.username || ''
  }
}

function handleAvatarSuccess(_res: unknown, file: { raw: Blob }) {
  imageUrl.value = URL.createObjectURL(file.raw)
}

function handleAvatarSuccess1(_res: unknown, file: { raw: Blob }) {
  imageUrl1.value = URL.createObjectURL(file.raw)
}

function handleAvatarSuccess2(_res: unknown, file: { raw: Blob }) {
  imageUrl2.value = URL.createObjectURL(file.raw)
}

async function uploadImg(params: UploadRequestOptions) {
  const formData = new FormData()
  formData.append('file', params.file)
  const res = (await upload(formData)) as unknown as string
  form.value.businessLicensesImg = res
}

async function uploadImg1(params: UploadRequestOptions) {
  const formData = new FormData()
  formData.append('file', params.file)
  const res = (await upload(formData)) as unknown as string
  form.value.idCardFrontImg = res
}

async function uploadImg2(params: UploadRequestOptions) {
  const formData = new FormData()
  formData.append('file', params.file)
  const res = (await upload(formData)) as unknown as string
  form.value.idCardAfterImg = res
}

async function submit() {
  await setApprove(form.value)
  router.push('/finance/index')
}

function cancel() {
  router.back()
}
</script>

<style lang="scss" scoped>
.approve-container {
  width: 1200px;
  margin: 0 auto;
  background: var(--card-bg);
  padding: 42px 44px;

  .clear {
    clear: both;
  }

  .froms {
    padding: 40px 40px;

    input {
      width: 250px;
    }

    .el-textarea {
      width: 400px;
    }
  }

  .avatar-uploader .el-upload,
  .avatar-uploader1 .el-upload,
  .avatar-uploader2 .el-upload {
    border: 1px dashed var(--border-color);
    border-radius: var(--radius-md);
    cursor: pointer;
    position: relative;
    overflow: hidden;
  }

  .avatar-uploader .el-upload:hover,
  .avatar-uploader1 .el-upload:hover,
  .avatar-uploader2 .el-upload:hover {
    border-color: var(--brand);
  }

  .avatar-uploader {
    width: 350px;

    .avatar-uploader-icon {
      font-size: 28px;
      color: var(--text-secondary);
      width: 178px;
      height: 370px;
      line-height: 370px;
      text-align: center;
    }
  }

  .avatar {
    width: 178px;
    height: 370px;
    display: block;
  }

  .avatar-uploader-icon {
    font-size: 28px;
    color: var(--text-secondary);
    width: 178px;
    height: 178px;
    line-height: 178px;
    text-align: center;
  }

  .avatar1,
  .avatar2 {
    width: 178px;
    height: 178px;
    display: block;
  }

  .files {
    float: left;
  }

  .idCard {
    float: left;
    margin-left: 10px;
  }

  hr {
    display: block;
    margin: 50px 0 50px 0;
    color: rgb(248, 242, 242);
  }
}
</style>
