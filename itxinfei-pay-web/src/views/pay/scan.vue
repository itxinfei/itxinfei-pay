/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：扫码弹窗（摄像头 + 二维码识别，原生 JS 调用 qrcode-decoder）
 */
<template>
  <el-dialog :model-value="vis" @update:model-value="handleVisibleChange" @open="opend" :append-to-body="true" width="500px" @close="closeDialog">
    <video ref="videoRef" id="video" autoplay style="background: #cccccc;" width="400px" height="300px" v-show="!isshow"></video>
    <canvas ref="canvasRef" id="canvas" style="display:none;background-color:#F00000;" width="400px" height="300px"></canvas>
    <img src="" alt="" ref="imgsRef" v-show="isshow">
    <template #footer class="dialog-footer" ref="aa">
      <el-button type="primary" @click="getCodes">拍照</el-button>
      <el-button type="primary" @click="ensureDialog">确定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import QrcodeDecoder from 'qrcode-decoder'
import { BscanC } from '@/api/pay'

const props = defineProps<{
  visible: boolean
  body: string
  totalAmount: string
}>()

const emit = defineEmits<{
  (e: 'update:visible', value: boolean): void
  (e: 'close-dialogStatus', value: boolean): void
}>()

const videoRef = ref<HTMLVideoElement>()
const canvasRef = ref<HTMLCanvasElement>()
const imgsRef = ref<HTMLImageElement>()
const isshow = ref(false)
const codes = ref('')
const appId = ref('')
const storeId = ref('')
const subjects = ref('')
const form = ref<Record<string, unknown>>({})
const vis = ref(false)
let authCode = ''
let mediaStreamTrack: MediaStreamTrack | null = null

watch(
  () => props.visible,
  (newValue) => {
    vis.value = newValue
  }
)

function handleVisibleChange(val: boolean) {
  emit('update:visible', val)
}

function getVideo() {
  const errocb = (code: string) => {
    alert(code)
  }
  const nav = navigator as unknown as {
    getUserMedia?: (constraints: { video: boolean }, success: (stream: MediaStream) => void, error: (code: string) => void) => void
    webkitGetUserMedia?: (constraints: { video: boolean }, success: (stream: MediaStream) => void, error: (code: string) => void) => void
  }
  if (nav.getUserMedia) {
    nav.getUserMedia({ video: true }, (stream: MediaStream) => {
      if (videoRef.value) {
        videoRef.value.srcObject = stream
        videoRef.value.play()
      }
      mediaStreamTrack = stream.getTracks()[0] || null
    }, errocb)
  } else if (nav.webkitGetUserMedia) {
    nav.webkitGetUserMedia({ video: true }, (stream: MediaStream) => {
      if (videoRef.value) {
        ;(videoRef.value as unknown as { srcObject: string }).srcObject = (window as unknown as { webkitURL: { createObjectURL: (s: MediaStream) => string } }).webkitURL.createObjectURL(stream)
        videoRef.value.play()
      }
      mediaStreamTrack = stream.getTracks()[0] || null
    }, errocb)
  }
}

function opend() {
  appId.value = localStorage.getItem('appId') || ''
  storeId.value = localStorage.getItem('storeId') || ''
  setTimeout(() => {
    getVideo()
  }, 0)
}

async function bScanC() {
  form.value.body = props.body
  form.value.appId = appId.value
  form.value.storeId = storeId.value
  form.value.authCode = authCode
  form.value.totalAmount = props.totalAmount
  await BscanC(form.value)
}

function getCodes() {
  isshow.value = true
  catchCode()
  if (mediaStreamTrack) {
    mediaStreamTrack.stop()
  }
}

function ensureDialog() {
  emit('update:visible', false)
  getCode()
  setTimeout(() => {
    bScanC()
  }, 1000)
}

function catchCode() {
  if (canvasRef.value) {
    const context = canvasRef.value.getContext('2d')
    if (context && videoRef.value && imgsRef.value) {
      context.drawImage(videoRef.value, 0, 0, 400, 300)
      imgsRef.value.src = canvasRef.value.toDataURL('image/png')
      form.value.file = dataURLtoFile(imgsRef.value.src, 'aaa')
    }
  }
}

function closeDialog() {
  emit('close-dialogStatus', true)
}

function getObjectURL(file: File) {
  const w = window as unknown as {
    createObjectURL?: (file: File) => string
    URL?: { createObjectURL: (file: File) => string }
    webkitURL?: { createObjectURL: (file: File) => string }
  }
  if (w.createObjectURL !== undefined) {
    return w.createObjectURL(file)
  }
  if (w.URL !== undefined) {
    return w.URL.createObjectURL(file)
  }
  if (w.webkitURL !== undefined) {
    return w.webkitURL.createObjectURL(file)
  }
  return null
}

function getCode() {
  const file = form.value.file as File | undefined
  if (!file) return
  const qr = new QrcodeDecoder()
  const url = getObjectURL(file)
  if (!url) return
  qr.decodeFromImage(url).then((res) => {
    authCode = res.data
  })
}

function dataURLtoFile(dataurl: string, filename: string): File {
  const arr = dataurl.split(',')
  const mime = arr[0].match(/:(.*?);/)?.[1] || 'image/png'
  const bstr = atob(arr[1])
  const n = bstr.length
  const u8arr = new Uint8Array(n)
  let i = n
  while (i--) {
    u8arr[i] = bstr.charCodeAt(i)
  }
  return new File([u8arr], filename, { type: mime })
}
</script>
