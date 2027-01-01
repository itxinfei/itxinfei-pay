<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI PAY" width="100%"/></p>

<h1 align="center">ITXINFEI Pay · Aggregated Payment Platform</h1>

<p align="center">
  <b>Unified API access to Alipay, WeChat Pay and other channels; online C2B/B2C and one-code multi-pay share one backend</b><br/>
  11 backend modules, 278 Java files, 56 frontend pages, 3 demo portals; Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + Dubbo 3.3.7
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-pay/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/cashier/"><b>💳 Cashier Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-pay/demo/merchant/"><b>🏪 Merchant Portal Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-pay.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-pay.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-pay.pages.dev/demo/cashier/"><b>💳 Cashier Demo</b></a> ·
  <a href="https://itxinfei-pay.pages.dev/demo/merchant/"><b>🏪 Merchant Portal Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-pay" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-pay" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-pay/releases">Releases</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-pay/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-pay/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-pay/members"><img src="https://gitee.com/itxinfei/itxinfei-pay/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos are static mock data and do not connect to real payment channels. Entry code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); the admin / cashier / merchant portals all use <code>admin / 123456</code>, prefilled — just click login. A full backend deployment follows "Deployment and dependencies". GitHub Pages is the backup mirror.</sub></p>

---

**ITXINFEI Pay (心飞聚付)** is an aggregated payment platform built on Spring Cloud Alibaba, offering merchants a one-stop payment solution:

- **Online aggregated cashier**: Alipay, WeChat Pay and other channels behind one unified API
- **Offline C2B / B2C payment**: one-code multi-pay, merchant-side scanning
- **SaaS services**: order management, store management and financial statistics
- **Ecosystem extension**: advertising, marketing and financial services

## 60 seconds: pain points → solution

| What you care about | How ITXINFEI Pay handles it |
| --- | --- |
| Merchants integrate Alipay, WeChat and many channels with different APIs | Aggregated cashier unifies the API; one integration covers multiple channels |
| Online cashier and offline QR scanning are two separate systems | Online C2B/B2C and one-code multi-pay / merchant scan share one backend |
| Orders, stores and finance data are scattered | SaaS services unify order / store / financial reporting |
| Payment links must scale horizontally and isolate failures | Spring Cloud microservices + circuit breaking and fallback |

## User portals

| Portal | Function | Implementation |
| --- | --- | --- |
| **Operations platform** | Merchant review, permission config, data monitoring | `itxinfei-pay-web` (Vue 3.5 + Element Plus) |
| **Merchant platform** | Orders, store settings, payment config | Courseware-planned portal (no standalone React project in this repo; merchant service API in `itxinfei-pay-merchant`) |
| **User app** | Payment, bill query, coupons | Courseware-planned portal (no standalone Weex/native app project in this repo) |

> Note: the frontend actually delivered in this repo is the operations console `itxinfei-pay-web` (Vue 3.5 + Element Plus, package name `itxinfei-pay-admin`). The merchant platform and user app are planned as React / Weex ends in the teaching courseware; no corresponding standalone frontend projects are included, so do not treat them as implemented features.

## Software architecture

### Technology stack

| Layer | Selection |
| --- | --- |
| **Frontend** | Vue 3.5 + Element Plus (`itxinfei-pay-web`) |
| **Gateway** | Spring Cloud Gateway (`spring-cloud-starter-gateway-server-webflux`) |
| **Services** | Spring Boot 4.0.10 + Dubbo 3.3.7 + MyBatis-Plus 3.5.18.1 |
| **Messaging** | RocketMQ (`rocketmq-spring-boot-starter` 2.3.6) |
| **Data** | MySQL 8.4 + Redis (middleware versions per deployment manual §2) + Druid 1.2.28 |
| **Middleware** | Nacos 3.3.1 (registry + config center) |
| **API docs** | springdoc-openapi 3.2.1 + swagger-annotations 2.2.38 |

### Microservice breakdown

1. **User center**: merchant registration, RBAC permission management
2. **Transaction service**: payment-order creation, status sync, reconciliation
3. **Gateway service**: API routing, rate limiting, circuit breaking, security checks
4. **Config center**: Nacos dynamic configuration
5. **Logging service**: unified log collection and exception monitoring

## Database design

> The databases and capacities below are **planning design** from the teaching courseware: this repo currently ships no SQL initialization scripts, and `pom.xml` does not introduce sharding middleware such as Sharding-JDBC. The "5M / 100M" figures are courseware capacity targets, not implemented or load-tested data volumes. In production, prepare DDL scripts yourself and choose sharding by actual scale.

| Planned database | Courseware capacity target | Core tables |
| --- | --- | --- |
| `itxinfei-pay_merchant_service` | 5M+ (planned) | Merchant table (qualification review, settlement cycle, fee rate) |
| `itxinfei-pay_transaction` | 100M+ (planned) | Order table (courseware plans time-based sharding; add a sharding component yourself) |

## Project structure

Core modules (11 Maven modules in total):

- `itxinfei-pay-cms` — content / operations management
- `itxinfei-pay-common` — shared utilities and constants
- `itxinfei-pay-gateway` — API gateway (bootstrap class `GatewayBootstrap`)
- `itxinfei-pay-merchant` — merchant service (API + implementation)
- `itxinfei-pay-merchant-application` — merchant application layer
- `itxinfei-pay-operation-application` — operations application layer
- `itxinfei-pay-payment-agent` — payment channel agent
- `itxinfei-pay-transaction` — transaction / order service
- `itxinfei-pay-uaa` — authentication and authorization
- `itxinfei-pay-user` — user center (multi-submodule, startup class under `*-service`)
- `itxinfei-pay-web` — Vue 3.5 + Element Plus operations console

## Overall business flow

1. **Merchant onboarding**: submit qualifications → approval → issue API keys
2. **Payment flow**: call aggregated cashier → choose payment method → async callback notification
3. **Reconciliation**: daily scheduled tasks compare third-party payments with local orders
4. **Profit sharing**: automatically settle commission based on transaction amount and fee rate

## Deployment and dependencies

```bash
# 1. Prepare middleware: MySQL 8.4, Redis, Nacos 3.3.1, RocketMQ (versions per deployment manual §2)
# 2. Create databases/tables: this repo ships no SQL scripts; prepare merchant and transaction schemas per "Database design"
# 3. Build and start services (Nacos first, then business services, finally gateway itxinfei-pay-gateway)
mvn clean install
# Each service produces an executable jar under its module target/, or run *Application / GatewayBootstrap in the IDE
```

> The gateway startup class is `GatewayBootstrap` in the `itxinfei-pay-gateway` module; `itxinfei-pay-user` and similar modules are multi-submodule structures whose startup classes live under the corresponding `*-service` submodule. For Nacos dataIds, ports and startup order, follow each module's `application.yml` / `bootstrap.yml`.

## Key numbers

The figures below come from the root `pom.xml` and module structure; they are engineering structure and version statistics, not load-test results:

- **Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0 / JDK 25** (per root `pom.xml`)
- Storage & ORM: **MySQL 8.4 / MyBatis-Plus 3.5.18.1 / Druid 1.2.28**
- Frontend: **Vue 3.5 + Element Plus** (`itxinfei-pay-web`, package name `itxinfei-pay-admin`)
- **11 backend Maven modules, 278 Java files, 56 Vue pages**, 3 demo portals (admin / cashier / merchant)

## Interface screenshots

> The following are real screenshots of the repo's bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15 without retouching.

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="Admin console · Workbench" width="100%">
</div>

<p align="center"><sub>Admin console · Workbench</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="Admin console · Transaction flow" width="100%">
</div>

<p align="center"><sub>Admin console · Transaction flow</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-01.png" alt="Merchant portal · Business overview" width="100%">
</div>

<p align="center"><sub>Merchant portal · Business overview</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-02.png" alt="Merchant portal · Transactions and refunds" width="100%">
</div>

<p align="center"><sub>Merchant portal · Transactions and refunds</sub></p>

## Boundaries and limitations

- The online demo uses mock data; real payment-channel integration requires merchant qualifications and keys, and the repository contains no real payment credentials.
- No load-test report or performance figures are attached; the numbers above are technology-stack and capability statistics, not performance data.
- The project is for learning and secondary-development reference, with no production-grade security audit; real fund flows require your own compliance and security assessment.

## License

Released under the Apache License 2.0; see [LICENSE](LICENSE).

## Contact

One of the ITXINFEI series projects, continuously maintained and iterated:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- Personal homepage: [https://itxinfei.github.io](https://itxinfei.github.io) (scan to visit)
  <img src="wechat-qr.jpg" alt="ITXINFEI personal homepage QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
