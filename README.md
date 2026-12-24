<p align="center"><img src="docs/brand/banner.png" alt="心飞聚付 · ITXINFEI PAY" width="100%"/></p>

<h1 align="center">心飞聚付 · itxinfei-pay</h1>

<p align="center">
  <b>聚合支付平台教学骨架：线上收银台 · 线下扫码 · 商户 SaaS · 支付渠道代理</b><br/>
  Spring Boot 4.0.10 · JDK 25 · Spring Cloud 2025.1.5 · Dubbo 3.3.7 · MyBatis-Plus · Vue 2 + Element UI · Apache-2.0
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-pay/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/cashier/"><b>💳 收银台</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/merchant/"><b>🏪 商户门户</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-pay.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-pay.pages.dev/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei-pay.pages.dev/demo/cashier/"><b>💳 收银台</b></a> ·
  <a href="https://itxinfei-pay.pages.dev/demo/merchant/"><b>🏪 商户门户</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-pay" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-pay" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-pay/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-pay/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-pay/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-pay/members"><img src="https://gitee.com/itxinfei/itxinfei-pay/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.10-6DB33F.svg?logo=springboot&logoColor=white" alt="Spring Boot 4.0.10"/>
  <img src="https://img.shields.io/badge/JDK-25-orange.svg?logo=openjdk&logoColor=white" alt="JDK 25"/>
  <img src="https://img.shields.io/badge/Dubbo-3.3.7-green.svg" alt="Dubbo 3.3.7"/>
  <img src="https://img.shields.io/badge/license-Apache--2.0-blue.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>在线演示为静态页面 mock，仅展示界面与交互，不连接真实支付渠道、不产生真实交易；入口访问码 <code>itxinfei</code>，运营后台 / 收银台 / 商户门户演示账号均为 <code>admin / 123456</code> 已预填，登录页直接点「登录」即可。完整后端需按「快速启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞聚付（itxinfei-pay）是一个**聚合支付方向的教学型微服务骨架**，围绕线上收银台、线下扫码、商户 SaaS 与支付渠道代理组织模块：网关统一入口，UAA 负责认证授权，user / merchant / transaction / payment-agent / cms 等服务拆分业务，服务间使用 Dubbo RPC 与 Nacos 注册配置，前端为 Vue 2 + Element UI 的运营 / 收银 / 商户工程。

| 维度 | 说明 |
| --- | --- |
| 定位 | 聚合支付教学骨架（收银台、扫码、商户、渠道代理、交易、运营后台），用于学习支付系统架构与二次开发 |
| 后端 | Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + Dubbo 3.3.7 + Nacos，10 个 Maven 模块、9 个可启动服务 |
| 数据与中间件 | MySQL、Redis、RocketMQ、Nacos、Druid、MyBatis-Plus；支付 SDK 含 WxJava 与 Alipay（教学接入） |
| 前端 | `itxinfei-pay-web`（包名 `itxinfei-pay-admin`）Vue 2.6 + Element UI + Vue CLI，`npm run serve` 启动 |
| 开源 | Apache-2.0，可自由使用、修改与商用 |

> **重要合规提示**：本仓是教学 / 演示骨架，**不接真实资金、不提供支付清算或资金池能力，也不构成支付牌照或金融服务**。真实收款必须通过持牌支付机构或合规收单通道，并完成商户资质、回调验签、幂等、对账、退款与风控等能力，详见「边界与限制」。

## 三条主线

1. **支付交易主线**：收银台（cashier 演示）→ 交易服务 transaction（56050）→ 支付渠道代理 payment-agent（56070，对接 WxJava / Alipay 等渠道）→ 回调与状态流转，配合 RocketMQ 异步通知与对账。
2. **商户与 SaaS 主线**：商户服务 merchant（56040）与商户应用 merchant-application（57010）管理商户、门店与应用，运营应用 operation-application（57021）与运营后台 cms（56085）提供平台运营能力。
3. **平台支撑主线**：网关 gateway（56010）统一入口，UAA（56020）认证授权，user（56030）用户体系，common 公共模块，Nacos 注册配置，Dubbo 服务调用，Redis 缓存与 MySQL 持久化。

## 关键数字

以下为 2026-12-19 对当前工作区的结构统计（非压测数据）：

- **后端结构**：根 POM 聚合 **10 个 Maven 模块**（common、cms、gateway、merchant、merchant-application、operation-application、payment-agent、transaction、uaa、user）；约 **278 个 Java 文件**、**9 个 Spring 启动类**（多为 `*Bootstrap`，cms 为 `ItxinfeiPayCmsApplication`）、约 **17 个 Controller**、**26 个 Mapper**。
- **服务端口（配置文件实测）**：gateway **56010**、uaa **56020**、user **56030**、merchant **56040**、transaction **56050**、payment-agent **56070**、cms **56085**、merchant-application **57010**、operation-application **57021**；其余配置以 Nacos 下发与启动日志为准。
- **前端工程**：`itxinfei-pay-web`（package 名 `itxinfei-pay-admin`）Vue **2.6.10** + Element UI **2.9.2** + vue-router 3 + Vuex 3 + axios 0.19 + vue-class-component / vue-property-decorator，使用 Vue CLI（`serve` / `build` / `lint` / `test:unit` / `test:e2e`）；仓库未随附 `.nvmrc`，Node 版本按 Vue CLI 与依赖要求选择。
- **数据脚本**：仓库**未随附 SQL 文件**（0 个 `.sql`），建库脚本需按实体与部署文档自行准备。
- **演示与素材**：`docs/demo/` 含 **admin / cashier / merchant** 三端静态演示（另有 assets 资源目录），`docs/screenshots/` 附 **4 张**截图，`docs/paid/` 附商业交付方案，`docs/brand/banner.png` 为项目 Banner。
- **编译验证**：2026-12-19 在本机 JDK 25 环境执行 `mvn -DskipTests compile` **EXIT=0**（10 个模块全量编译通过）。
- **许可**：Apache-2.0（见 [LICENSE](LICENSE)）。

## 为什么选它

- **支付业务域完整**：覆盖网关、认证、用户、商户、商户应用、交易、渠道代理、运营后台与运营应用，模块划分贴近聚合支付系统的常见拆分，适合学习与二次开发。
- **微服务 + RPC 组合**：Spring Cloud 2025.1.5 体系下使用 Dubbo 3.3.7 做服务间调用、Nacos 做注册配置，配合 RocketMQ、Redis、Druid、MyBatis-Plus 等主流组件。
- **多渠道接入参考**：依赖中包含 WxJava 与 Alipay SDK（项目文档标注版本 WxJava 4.8.0 / Alipay SDK 4.40.1097.ALL），可作为微信 / 支付宝渠道接入的代码参考。
- **三端演示便于沟通**：运营后台、收银台、商户门户均有静态演示站，访问码 + 演示账号即可快速理解产品形态。
- **可商用开源**：Apache-2.0 协议允许自由使用、修改与商用；支付系统定制、渠道对接与部署交付见「开源版与商业交付」。

## 界面预览

仓库自带截图位于 [docs/screenshots/](docs/screenshots/)（共 4 张，文件名以仓库实际文件为准），覆盖运营后台、收银台与商户门户等界面。

在线静态演示（访问码 `itxinfei`，`admin / 123456`）：

- [运营后台（GitHub Pages）](https://itxinfei.github.io/itxinfei-pay/demo/admin/) · [Cloudflare 镜像](https://itxinfei-pay.pages.dev/demo/admin/)
- [收银台（GitHub Pages）](https://itxinfei.github.io/itxinfei-pay/demo/cashier/) · [Cloudflare 镜像](https://itxinfei-pay.pages.dev/demo/cashier/)
- [商户门户（GitHub Pages）](https://itxinfei.github.io/itxinfei-pay/demo/merchant/) · [Cloudflare 镜像](https://itxinfei-pay.pages.dev/demo/merchant/)

> 在线演示为静态 mock，不连接真实支付渠道、不产生真实交易；完整功能以本地启动的前后端为准。

## 系统架构

后端按领域拆分为 10 个 Maven 模块，前端为独立 Vue 2 工程，演示站为纯静态页面。

```text
itxinfei-pay/
├── pom.xml                                  根 POM（Boot 4.0.10 / JDK 25 / SC 2025.1.5 / Dubbo 3.3.7）
├── itxinfei-pay-common/                     公共模块
├── itxinfei-pay-gateway/                    API 网关（56010，GatewayBootstrap）
├── itxinfei-pay-uaa/                        认证授权（56020，UAABootstrap）
├── itxinfei-pay-user/                       用户服务（56030，UserBootstrap）
├── itxinfei-pay-merchant/                   商户服务（56040，MerchantBootstrap）
├── itxinfei-pay-merchant-application/       商户应用（57010，MerchantApplicationBootstrap）
├── itxinfei-pay-transaction/                交易服务（56050，TransactionBootstrap）
├── itxinfei-pay-payment-agent/              支付渠道代理（56070，PaymentAgentBootstrap）
├── itxinfei-pay-cms/                        运营后台后端（56085，ItxinfeiPayCmsApplication）
├── itxinfei-pay-operation-application/      运营应用（57021，OperationAppBootstrap）
├── itxinfei-pay-web/                        Vue2 + Element UI 前端（包名 itxinfei-pay-admin）
├── docs/                                    demo / screenshots / paid / brand
└── .github/workflows/                      deploy-cf-pages.yml（演示站部署）
```

- **请求链路**：前端 / 收银台请求经 `gateway`（56010）统一入口，由 `uaa` 完成认证授权，再通过 Dubbo 调用 user、merchant、transaction、payment-agent 等服务；Nacos 负责注册与配置。
- **支付链路**：交易服务创建订单后由 payment-agent 适配微信 / 支付宝等渠道，支付结果经异步通知与 RocketMQ 消息驱动后续状态、对账与通知；具体渠道实现与证书配置以各模块代码和配置为准。
- **数据存储**：MySQL 持久化商户、订单、交易与渠道配置，Redis 承担缓存 / 会话等，Druid 提供连接池与监控。
- **配置安全提示**：各服务 `bootstrap.yml` / `application.yml` 中的数据库、Nacos、支付渠道密钥与证书等均为示例配置，生产部署必须替换为自有凭据、使用配置加密与最小权限，且不得将真实支付密钥 / 证书提交到仓库。
- **演示部署**：`docs/demo/` 为纯静态站，由 `.github/workflows/deploy-cf-pages.yml` 部署到 GitHub Pages / Cloudflare Pages。

## 技术栈

| 类别 | 选型（以根 POM 与各模块 pom.xml 实际声明为准） |
| --- | --- |
| 后端框架 | Spring Boot **4.0.10**、JDK **25**、Spring Cloud **2025.1.5** |
| 微服务 / RPC | Dubbo **3.3.7**、Nacos（注册与配置） |
| 持久层 | MyBatis-Plus **3.5.18.1**、MySQL **8.4**、Druid **1.2.28** |
| 消息 / 缓存 | RocketMQ Starter **2.3.6**、Redis |
| 支付 SDK（教学） | WxJava **4.8.0**、Alipay SDK **4.40.1097.ALL**（版本以 pom 为准） |
| 工具 / 文档 | MapStruct **1.6.3**、Fastjson2 **2.0.66**、Gson **2.13.2**、Guava **33.4.8**、springdoc **3.2.1**、JJWT **0.12.6**、七牛云 SDK **7.19.0** |
| 前端 | Vue **2.6.10**、Element UI **2.9.2**、vue-router 3、Vuex 3、axios 0.19、Vue CLI |
| 演示与部署 | 静态 mock 演示站、GitHub Pages + Cloudflare Pages |

> 说明：本仓前端为 Vue 2 旧技术栈（Vue CLI），与全仓 Vue 3 新主线不同；后端依赖版本以根 POM 与各模块 pom 实际声明为准，本 README 的结构数字为 2026-12-19 工作区实测。

## 快速启动

### 1. 准备中间件与数据库

按各服务配置准备 MySQL、Redis、Nacos、RocketMQ 以及 Dubbo 注册中心（以 Nacos 或配置指定的注册中心为准）。仓库**未随附 SQL 脚本**，需依据实体、Mapper 与部署文档自行创建库表并初始化基础数据。

### 2. 编译后端（JDK 25、Maven 3.9+）

```bash
mvn -f pom.xml -DskipTests compile
```

2026-12-19 本机 JDK 25 环境全量编译 **EXIT=0**。随后按「基础设施 → Nacos → gateway / uaa → user / merchant / transaction / payment-agent / cms 等业务服务」的顺序启动各 `*Bootstrap` / `*Application` 启动类；端口参考「关键数字」实测表。

### 3. 启动前端（Vue CLI）

```bash
cd itxinfei-pay-web
npm install
npm run serve      # 开发服务器（Vue CLI）
npm run build      # 生产构建
npm run lint       # 代码检查
```

前端开发服务器的代理目标与端口以 `vue.config.js` 等配置为准；生产构建产物部署到静态服务器或 Nginx，由网关统一转发后端接口。

### 4. 访问在线演示（无需本地环境）

打开 [GitHub Pages 演示站](https://itxinfei.github.io/itxinfei-pay/) 或 [Cloudflare 镜像](https://itxinfei-pay.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 查看运营后台、收银台与商户门户的静态演示；在线页面不连接真实支付渠道。

## 文档与资源

- [项目官网（GitHub Pages）](https://itxinfei.github.io/itxinfei-pay/) · [Cloudflare 镜像](https://itxinfei-pay.pages.dev/)
- [docs/demo/](docs/demo/)：admin / cashier / merchant 三端静态演示站源码。
- [docs/screenshots/](docs/screenshots/)：界面截图；[docs/paid/](docs/paid/)：商业交付说明。
- [README.en.md](README.en.md)：English README；[CHANGELOG.md](CHANGELOG.md)：版本变更。
- 仓库：[Gitee](https://gitee.com/itxinfei/itxinfei-pay) · [GitHub](https://github.com/itxinfei/itxinfei-pay) · [Releases](https://gitee.com/itxinfei/itxinfei-pay/releases)。

## 边界与限制

- **教学 / 演示定位，不接真实资金**：本仓是聚合支付系统的学习与二次开发骨架，**不提供支付清算、资金池、「二清」或任何金融牌照能力**，也不构成支付、收单或金融服务；不得直接用于真实资金清结算。
- **生产支付必须合规**：真实收款应接入持牌支付机构或合规收单通道，完成商户资质审核、支付回调验签、订单幂等、对账与差错处理、退款与风控、敏感信息加密、证书与密钥管理，并遵守支付、反洗钱与数据安全相关法律法规。
- **支付 SDK 为教学接入**：WxJava / Alipay SDK 的渠道配置、证书、回调地址与签名密钥均需在生产环境替换为真实且受控的配置；示例配置中的密钥、证书与账号不得用于生产。
- **仓库未随附 SQL**：当前 0 个 `.sql` 文件，库表结构与初始化数据需自行准备，请勿假设可直接导入即获得完整支付数据。
- **前端为 Vue 2 旧栈**：`itxinfei-pay-web` 使用 Vue 2.6 + Element UI + Vue CLI，与全仓 Vue 3 主线不同，Node 版本与依赖兼容性需按 Vue CLI 要求自行匹配；新功能建议评估迁移到 Vue 3 或在新工程中实现。
- **演示站为静态 mock**：`docs/demo/` 三端仅展示界面与交互，不连接真实支付渠道、不产生订单与资金变动；完整功能以本地启动的前后端为准。
- **无 SLA 承诺**：项目按 Apache-2.0 协议「原样」提供，不附带可用性、性能、资金安全或合规保证；正式商用与支付交付请通过具备资质的商业支持渠道确认。

## 开源版与商业交付

- 本仓源码以 **Apache-2.0** 协议开源（见 [LICENSE](LICENSE)），可自由使用、修改与商用。
- 若需要在开源版基础上提供**支付渠道对接、收银台与商户系统定制、部署实施、对账风控或整体交付**，可参考商业交付方案：
  - [在线查看方案](docs/paid/商业交付方案-pay.md)　·　[下载 Word 版](docs/paid/商业交付方案-pay.docx)
  - 咨询与报价：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)（支付类项目请先确认合规资质与接入渠道）

## 授权与联系

- 开源协议：[Apache-2.0](LICENSE)。
- 作者：心飞为你飞（itxinfei）。
- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- 微信公众号「心飞为你飞」可在官网与演示站中扫码关注（本仓 `docs/` 未随附公众号二维码图片）。

## 常见问题（FAQ）

**1. 九个服务分别是什么、端口多少？**
gateway 56010、uaa 56020、user 56030、merchant 56040、transaction 56050、payment-agent 56070、cms 56085、merchant-application 57010、operation-application 57021；启动类多为 `*Bootstrap`，cms 为 `ItxinfeiPayCmsApplication`。建议先起基础设施与 Nacos，再起 gateway / uaa，最后起业务服务。

**2. 为什么仓库里没有 SQL 脚本？**
当前仓库未随附 `.sql` 文件，库表需依据实体、Mapper 与部署文档自行创建并初始化；请勿在未核对表结构的情况下直接对接生产数据库。

**3. 前端为什么是 Vue 2？怎么启动？**
`itxinfei-pay-web` 沿用 Vue 2.6 + Element UI + Vue CLI 旧栈，进入目录执行 `npm install` 后 `npm run serve` 启动、`npm run build` 构建；Node 版本需与 Vue CLI 及依赖匹配，仓库未锁定 `.nvmrc`。

**4. 可以直接用它接真实收款吗？**
不建议，也不应直接用于真实资金清结算。本仓为教学骨架，缺少持牌收单、资金清算、合规风控与完整对账退款闭环；真实支付须通过持牌机构 / 合规通道，并完成验签、幂等、对账、加密与合规审计。

**5. Dubbo 和 Spring Cloud 是什么关系？**
后端基于 Spring Cloud 2025.1.5 体系，服务间 RPC 使用 Dubbo 3.3.7，注册与配置使用 Nacos；具体注册中心与调用方式以各模块配置为准。

**6. 在线演示怎么进？**
访问 [GitHub Pages](https://itxinfei.github.io/itxinfei-pay/) 或 [Cloudflare 镜像](https://itxinfei-pay.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 查看运营后台、收银台与商户门户的静态演示；在线页面不连接真实支付渠道。

**7. 如何编译验证后端？**
在仓库根目录执行 `mvn -DskipTests compile`，2026-12-19 本机 JDK 25 环境验证 EXIT=0；该结果仅代表本地编译通过。

**8. 支付密钥和证书应该怎么管理？**
生产环境不得把真实密钥、证书或商户私钥提交到仓库；应使用环境变量、配置中心加密或密钥管理服务，并按最小权限授权、定期轮换，同时确保回调地址与签名校验正确。

## 参与贡献

欢迎提交 Issue 与 Pull Request。提交前请阅读：

- [CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程与提交规范；
- [SECURITY.md](SECURITY.md)：安全问题披露方式；
- [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md)：社区行为约定；
- [CHANGELOG.md](CHANGELOG.md)：版本变更记录；
- [AGENTS.md](AGENTS.md)：仓库结构与协作约定。

所有仓库主分支统一为 `master`；提交邮箱使用 `itxinfei@gmail.com`。提交前请确保后端 `mvn -DskipTests compile` 通过、前端 `npm run build` 成功，并避免提交 `target/`、`node_modules/`、`dist/` 等构建产物，尤其不得提交真实支付密钥与证书。