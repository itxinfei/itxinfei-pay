<div align="center">  

> 官网：<https://itxinfei-pay.pages.dev/> ｜ 仓库：<https://gitee.com/itxinfei/itxinfei-pay> · <https://github.com/itxinfei/itxinfei-pay>
  <h1 style="font-size: 36px;">🚀 心飞聚付</h1>  
  <p><strong>聚合支付平台 | 提供线上收银台、线下扫码支付、SaaS服务及全生态金融解决方案</strong></p>  

  <!-- 技术栈分组徽章 -->  
  <p align="center">  
  <img alt="JDK" src="https://img.shields.io/badge/JDK-1.8%2B-brightgreen">
  <img alt="Maven" src="https://img.shields.io/badge/Maven-3.x%2B-yellowgreen">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-2.1.3.RELEASE-blueviolet">
  <img alt="Spring Cloud" src="https://img.shields.io/badge/Spring%20Cloud-Greenwich.RELEASE-orange">
  <img alt="MyBatis Plus" src="https://img.shields.io/badge/MyBatis%20Plus-3.1.0-green">
  <img alt="MySQL" src="https://img.shields.io/badge/MySQL-8.0.11-red">
  <img alt="Druid" src="https://img.shields.io/badge/Druid-1.1.16-lightgrey">
  <img alt="Lombok" src="https://img.shields.io/badge/Lombok-1.18.0-yellow">
  <img alt="Swagger" src="https://img.shields.io/badge/Swagger-2.9.2-blue">
  <img alt="JWT" src="https://img.shields.io/badge/JWT-1.0.9.RELEASE-purple">
  <img alt="OAuth2" src="https://img.shields.io/badge/OAuth2-2.1.3.RELEASE-teal">
  <img alt="MapStruct" src="https://img.shields.io/badge/MapStruct-1.3.0.Final-yellowgreen">
  <img alt="Fastjson" src="https://img.shields.io/badge/Fastjson-1.2.47-orange">
  <img alt="Gson" src="https://img.shields.io/badge/Gson-2.8.2-blue">
  <img alt="Guava" src="https://img.shields.io/badge/Guava-25.0--jre-lightblue">
  <img alt="Commons Lang" src="https://img.shields.io/badge/Commons%20Lang-2.6-brown">
  <img alt="ShardingSphere" src="https://img.shields.io/badge/ShardingSphere-4.0.0--RC1-blue">
  <img alt="Alipay SDK" src="https://img.shields.io/badge/Alipay%20SDK-3.7.73.ALL-green">
  <img alt="WeChat Pay SDK" src="https://img.shields.io/badge/WeChat%20Pay%20SDK-3.4.0-purple">
  <img alt="Qiniu SDK" src="https://img.shields.io/badge/Qiniu%20SDK-7.2.25-yellow">
  <img alt="RocketMQ" src="https://img.shields.io/badge/RocketMQ-2.0.2-orange">
  <img alt="OkHttp" src="https://img.shields.io/badge/OkHttp-3.9.1-red">
  <img alt="Redis" src="https://img.shields.io/badge/Redis-2.1.3.RELEASE-green">
  <img alt="前端" src="https://img.shields.io/badge/前端-Vue%20+%20React%20+%20Weex-blueviolet">  
</div>  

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
| **运营平台**   | 商户审核、权限配置、数据监控                                              | Vue + Spring Boot Admin   |  
| **商户平台**   | 订单管理、门店设置、支付配置                                                | React + Ant Design        |  
| **用户端App**  | 支付、账单查询、优惠券使用                                                  | Weex + WebSocket实时通知  |  

---

## 📐 软件架构  
### 技术栈全景  
| 层级         | 技术选型                                                                 |  
|--------------|--------------------------------------------------------------------------|  
| **前端**     | Vue + React + Weex + ECharts                                           |  
| **网关层**   | Spring Cloud Gateway + Sentinel                                         |  
| **服务层**   | Spring Boot 2.7 + Dubbo 3.0 + MyBatis Plus                              |  
| **消息队列** | RocketMQ 4.9                                                            |  
| **数据层**   | MySQL 8.0 + Redis 6.2 + Sharding-JDBC                                  |  
| **中间件**   | Nacos 2.1 + XXL-JOB                                                     |  
| **监控**     | Prometheus + Grafana + SkyWalking                                       |  

### 微服务架构详解  
**服务划分**：  
1. **用户中心**：商户注册、权限管理（RBAC模型）  
2. **交易服务**：支付订单生成、状态同步、对账处理  
3. **网关服务**：API路由、限流熔断、安全校验  
4. **配置中心**：Nacos动态配置管理  
5. **日志服务**：统一日志采集与异常监控  

---

## 🧱 数据库设计  
| 数据库名              | 数据量级     | 核心表设计                                                                 |  
|-----------------------|--------------|----------------------------------------------------------------------------|  
| `itxinfei-pay_merchant_service` | 500万+       | 商户表（含资质审核、结算周期、费率配置）                                    |  
| `itxinfei-pay_transaction`      | 1亿+         | 订单表（按时间分表，Sharding-JDBC实现）                                     |  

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
# 1. 安装依赖中间件
docker-compose up -d

# 2. 初始化数据库
mysql -u root -p itxinfei-pay_merchant < sql/init_merchant.sql

# 3. 启动微服务
mvn clean install && java -jar itxinfei-pay-gateway.jar
```

## 关键数字

以下版本数字来自仓库 README 的技术栈徽章，可核对（非压测数据）：

- 技术栈：**Spring Boot 2.1.3 / Spring Cloud Greenwich.RELEASE / JDK 1.8+**
- 存储与 ORM：**MySQL 8.0.11 / MyBatis Plus 3.1.0**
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
