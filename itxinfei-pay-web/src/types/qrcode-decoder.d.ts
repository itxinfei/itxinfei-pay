/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-pay
 * 描述：qrcode-decoder 第三方库类型声明（库本身未提供 .d.ts）
 */
declare module 'qrcode-decoder' {
  interface QrcodeDecoderResult {
    data: string
    location: {
      topLeftCoord: { x: number; y: number }
      topRightCoord: { x: number; y: number }
      bottomLeftCoord: { x: number; y: number }
      bottomRightCoord: { x: number; y: number }
    }
  }

  class QrcodeDecoder {
    decodeFromImage(src: string): Promise<QrcodeDecoderResult>
    decode(src: string): Promise<QrcodeDecoderResult>
  }

  export = QrcodeDecoder
}
