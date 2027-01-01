### 支付渠道代理工程
- 支付渠道代理服务API(itxinfei-pay-payment-agent-api) 定义支付渠道代理服务提供的接口
- 支付渠道代理服务(itxinfei-pay-payment-agent-service) 实现支付渠道代理服务的所有接口

### 微信支付凭据配置（仓库内不保存字面值）

两条入口，凭据都不入库：

- **渠道代理（本模块，正规支付链路）**：参数由支付消息携带的 `WXConfigParam` 传入（`appId` / `appSecret` / `mchId` / `key` / `returnUrl`），调用方在发起支付时提供；接口定义见 `itxinfei-pay-payment-agent-api` 的 `PayChannelAgentService`。
- **transaction-service 演示入口 `WxPayController`**：走配置中心或环境变量注入（Nacos 组 `ITXINFEI_PAY_GROUP`，也支持 `WX_PAY_*` 环境变量）：

  | 配置键 | 含义 |
  | --- | --- |
  | `wx.pay.app-id` | 公众号/开放平台 AppID |
  | `wx.pay.mch-id` | 商户号 |
  | `wx.pay.app-secret` | 公众号接口密码（换取 access_token） |
  | `wx.pay.api-v2-key` | APIv2 密钥（统一下单签名） |
  | `wx.pay.oauth-callback-url` | 网页授权回调地址 |
  | `wx.pay.h5-base-url` | H5 前端基址，可空；为空时重定向走当前主机相对路径 |

  必填项缺失时相关接口直接抛错，不会带着空值去请求微信接口。该控制器仅为联调演示，生产环境建议下线或加访问控制。