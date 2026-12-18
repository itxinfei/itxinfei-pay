<p align="center"><img src="docs/brand/banner.png" alt="心飞聚付 · ITXINFEI PAY" width="100%"/></p>

<div align="center">

> 官网：<https://itxinfei-pay.pages.dev/> ｜ 仓库：<https://gitee.com/itxinfei/itxinfei-pay> · <https://github.com/itxinfei/itxinfei-pay>
  <h1 style="font-size: 36px;">🚀 心飞聚付</h1>
  <p><strong>聚合支付平台 | 提供线上收银台、线下扫码支付、SaaS服务及全生态金融解决方案</strong></p>

  <!-- 技术栈分组徽章（版本取自根 pom 与各模块 pom，2026-12-15 核对） -->  
  <p align="center">  
  <img alt="JDK" src="https://img.shields.io/badge/JDK-25-brightgreen">
  <img alt="Maven" src="https://img.shields.io/badge/Maven-3.9%2B-yellowgreen">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-4.0.10-blueviolet">
  <img alt="Spring Cloud" src="https://img.shields.io/badge/Spring%20Cloud-2025.1.5-orange">
  <img alt="Spring Cloud Alibaba" src="https://img.shields.io/badge/Spring%20Cloud%20Alibaba-2025.1.0.0-red">
  <img alt="Dubbo" src="https://img.shields.io/badge/Dubbo-3.3.7-green">
  <img alt="MyBatis Plus" src="https://img.shields.io/badge/MyBatis%20Plus-3.5.18.1-green">
  <img alt="MySQL" src="https://img.shields.io/badge/MySQL-8.4-blue">
  <img alt="Druid" src="https://img.shields.io/badge/Druid-1.2.28-lightgrey">
  <img alt="springdoc" src="https://img.shields.io/badge/springdoc-3.2.1-informational">
  <img alt="JJWT" src="https://img.shields.io/badge/JJWT-0.12.6-purple">
  <img alt="MapStruct" src="https://img.shields.io/badge/MapStruct-1.6.3-yellowgreen">
  <img alt="Fastjson2" src="https://img.shields.io/badge/Fastjson2-2.0.66-orange">
  <img alt="Gson" src="https://img.shields.io/badge/Gson-2.13.2-blue">
  <img alt="Guava" src="https://img.shields.io/badge/Guava-33.4.8--jre-lightblue">
  <img alt="Alipay SDK" src="https://img.shields.io/badge/Alipay%20SDK-4.40.1097.ALL-green">
  <img alt="WxJava" src="https://img.shields.io/badge/WxJava-4.8.0-purple">
  <img alt="Qiniu SDK" src="https://img.shields.io/badge/Qiniu%20SDK-7.19.0-yellow">
  <img alt="RocketMQ" src="https://img.shields.io/badge/RocketMQ%20Starter-2.3.6-orange">
  <img alt="前端" src="https://img.shields.io/badge/前端-Vue%202.6%20%2B%20Element%20UI-blueviolet">
  </p>

  <p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

  <p align="center"><sub>演示站为静态 mock 数据，不对接真实支付渠道；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台 / 收银台 / 商户门户三端演示账号均为 <code>admin / 123456</code> 已预填，登录页直接点「登录」即可。完整后端需按「部署与依赖」本地启动。GitHub Pages 为备用镜像。</sub></p>
</div>

<p align="center">
  <a href="https://itxinfei.github.io/itxinfei-pay/"><b>🌐 GitHub Pages 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/cashier/"><b>💳 收银台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/merchant/"><b>🏪 商户门户演示</b></a>
</p>

<a href="https://gitee.com/itxinfei/itxinfei-pay/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-pay/badge/star.svg?theme=gvp" alt="star"></a>

## 60 秒看懂：痛点 → 系统怎么解

| 你关心的 | 心飞聚付怎么处理 |
| --- | --- |
| 商户要同时接支付宝、微信等多渠道，接口各异 | 聚合收银台统一 API 接入，一套对接覆盖多渠道 |
| 线上收银台与线下扫码是两套系统 | 线上 C2B/B2C 与一码多付、商家扫码共用后端 |
| 订单、门店、财务数据分散 | SaaS 服务统一提供订单/门店/财务统计 |
| 支付链路要能水平扩展、故障隔离 | Spring Cloud 微服务 + 熔断容错 |

## 📌 项目简介  
**心飞聚付** 是基于 **Spring Cloud Alibaba** 技术栈开发的聚合支付平台，为商户提供一站式支付解决方案。  
**核心功能**：  
✅ **线上聚合收银台**：整合支付宝、微信等第三方支付渠道，提供统一API接入  
✅ **线下C2B/B2C支付**：支持一码多付、商家扫码等场景  
✅ **SaaS服务**：订单管理、门店管理、财务统计等基础服务  
✅ **生态扩展**：集成广告、营销、金融服务，构建移动支付全生态  

## 🌐 演示地址

- 在线演示：<https://itxinfei-pay.pages.dev/demo/>（访问码 itxinfei）


### 🎯 核心价值  
- **高可用性**：微服务架构支持水平扩展与熔断容错  
- **灵活集成**：开放API适配不同行业商户需求  
- **数据驱动**：实时交易监控与多维度报表分析  

---

## 🧩 用户端口
| 端口类型       | 功能描述                                                                 | 技术实现                  |
|----------------|--------------------------------------------------------------------------|---------------------------|
| **运营平台**   | 商户审核、权限配置、数据监控                                              | `itxinfei-pay-web`（Vue 2.6 + Element UI） |
| **商户平台**   | 订单管理、门店设置、支付配置                                                | 课件规划端（本仓当前未含独立 React 工程，商户服务 API 见 `itxinfei-pay-merchant`） |
| **用户端 App**  | 支付、账单查询、优惠券使用                                                  | 课件规划端（本仓当前未含独立 Weex/原生 App 工程） |

> 说明：本仓当前实际落地的前端为运营后台 `itxinfei-pay-web`（Vue 2.6 + Element UI，包名 `itxinfei-pay-admin`）；商户平台与用户端 App 在教学课件中规划为 React / Weex 端，仓库内未包含对应独立前端工程，请勿按已实现功能理解。

---

## 📐 软件架构  
### 技术栈全景  
| 层级         | 技术选型                                                                 |  
|--------------|--------------------------------------------------------------------------|  
| **前端**     | Vue 2.6 + Element UI（`itxinfei-pay-web`）                              |
| **网关层**   | Spring Cloud Gateway（`spring-cloud-starter-gateway-server-webflux`）    |
| **服务层**   | Spring Boot 4.0.10 + Dubbo 3.3.7 + MyBatis-Plus 3.5.18.1                |
| **消息队列** | RocketMQ（`rocketmq-spring-boot-starter` 2.3.6）                        |
| **数据层**   | MySQL 8.4 + Redis（中间件版本以部署手册 §2 为准）+ Druid 1.2.28          |
| **中间件**   | Nacos 3.3.1（注册发现 + 配置中心）                                       |
| **接口文档** | springdoc-openapi 3.2.1 + swagger-annotations 2.2.38                     |

### 微服务架构详解  
**服务划分**：  
1. **用户中心**：商户注册、权限管理（RBAC模型）  
2. **交易服务**：支付订单生成、状态同步、对账处理  
3. **网关服务**：API路由、限流熔断、安全校验  
4. **配置中心**：Nacos动态配置管理  
5. **日志服务**：统一日志采集与异常监控  

---

## 🧱 数据库设计

> 以下库表与容量为教学课件中的**规划设计**：本仓当前未内置 SQL 建表脚本，`pom.xml` 也未引入 Sharding-JDBC 等分表中间件；「500 万 / 1 亿」是课件给出的容量目标，并非本仓已实现或已压测的真实数据量。落地时需自行补建表脚本、按实际规模选型分库分表。

| 规划数据库名 | 课件容量目标 | 核心表设计 |
|-----------------------|--------------|----------------------------------------------------------------------------|
| `itxinfei-pay_merchant_service` | 500 万+（规划） | 商户表（含资质审核、结算周期、费率配置） |
| `itxinfei-pay_transaction` | 1 亿+（规划） | 订单表（课件规划按时间分表，需自行引入分表组件实现） |

---

## 📁 项目结构  
### 核心模块说明  
#### 1. **商户平台应用** (`itxinfei-pay-merchant-application`)  
- 前端界面：React实现商户后台管理  
- 接口调用：通过OpenFeign消费商户服务API  

#### 2. **商户服务API** (`itxinfei-pay-merchant-api`)  
- 定义接口：`MerchantService`、`StoreService`  
- 依赖项：Swagger生成API文档，MyBatis Plus简化DAO操作  

#### 3. **商户服务实现** (`itxinfei-pay-merchant-service`)  
- 核心逻辑：商户注册审核、门店管理、权限分配  
- 数据缓存：Redis存储商户配置（如支付渠道、费率）  

---

## 📊 整体业务流程  
1. **商户入驻**：提交资质 → 审核通过 → 分配API密钥  
2. **支付流程**：调用聚合收银台 → 选择支付方式 → 异步回调通知  
3. **对账机制**：每日定时任务对比三方支付与本地订单数据  
4. **分润计算**：基于交易金额与费率自动结算佣金  

---

## 📦 部署与依赖  
### 快速部署指南
```bash
# 1. 准备依赖中间件：MySQL 8.4、Redis、Nacos 3.3.1、RocketMQ（版本以部署手册 §2 为准）
# 2. 建库建表：本仓未内置 SQL 脚本，需按「数据库设计」自行准备商户库与交易库
# 3. 构建并启动微服务（先注册中心 Nacos，再各业务服务，最后网关 itxinfei-pay-gateway）
mvn clean install
# 各服务在对应模块 target/ 下生成可执行 jar，或用 IDE 运行 *Application / GatewayBootstrap
```

> 网关启动类为 `itxinfei-pay-gateway` 模块的 `GatewayBootstrap`；`itxinfei-pay-user` 等模块为多子模块结构，启动类位于对应 `*-service` 子模块。具体 Nacos dataId、端口与启动顺序以各模块 `application.yml` / `bootstrap.yml` 为准。

## 关键数字

以下版本数字来自仓库 README 的技术栈徽章，可核对（非压测数据）：

- 技术栈：**Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0 / JDK 25**（以根 `pom.xml` 为准）
- 存储与 ORM：**MySQL 8.4 / MyBatis-Plus 3.5.18.1 / Druid 1.2.28**
- 前端：**Vue 2.6 + Element UI**（`itxinfei-pay-web`，包名 `itxinfei-pay-admin`）
- 业务端口：线上收银台、**线下 C2B/B2C**、SaaS 服务三类能力

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="运营后台 · 交易流水" width="100%">
</div>

<p align="center"><sub>运营后台 · 交易流水</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-01.png" alt="商户门户 · 经营概览" width="100%">
</div>

<p align="center"><sub>商户门户 · 经营概览</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-02.png" alt="商户门户 · 交易与退款" width="100%">
</div>

<p align="center"><sub>商户门户 · 交易与退款</sub></p>

## 边界与限制

- 在线演示为 mock 数据，支付渠道对接需真实商户资质与密钥，仓库不含任何真实支付凭据。
- 未附压测报告与性能数字；上文数字是技术栈与能力统计，不是性能数据。
- 项目用于学习与二次开发参考，未做生产级安全审计；真实资金链路需自行完成合规与安全评估。

## License

本项目基于 Apache-2.0 开源协议发布，详见 [LICENSE](LICENSE)。

## 联系

心飞系列项目之一，持续维护与迭代；有问题欢迎直接交流：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="wechat-qr.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-pay.md)　|　[下载 Word 版](docs/paid/商业交付方案-pay.docx)
- 咨询与报价：itxinfei@gmail.com
