# 心飞聚付 · 设计规范（DESIGN.md）

本文件是 `itxinfei-pay-web` 的唯一视觉真源。页面只用下面的 token 与组件约定，禁止裸色值、裸间距、裸字号。支付后台的特殊约束：**金额与状态的视觉表达必须唯一、无歧义**。

## 技术前提

Vue 2.6 + TypeScript + vue-cli + Element-UI 2.9，SCSS 编译期主题。入口 `src/main.ts` 依次引入 `normalize.css` → `@/styles/element-variables.scss` → `@/styles/index.scss`。

## 令牌真源

`src/styles/element-variables.scss`（色板）+ `src/styles/_variables.scss`（尺寸与布局）。

| 语义 | SCSS 变量 | 值 | 用途 |
|---|---|---|---|
| 品牌主色 | `$--color-primary` | `#1890ff` | 主按钮、链接、选中态 |
| 成功 | `$--color-success` | `#13ce66` | 支付成功、对账平 |
| 警告 | `$--color-warning` | `#FFBA00` | 待补单、对账差异 |
| 危险 | `$--color-danger` | `#ff4949` | 支付失败、退款异常 |
| 信息 | `$--color-info` | `#5d5d5d` | 中性说明 |
| 正文 | `$--color-text-regular` | `#1f2d3d` | 表格与表单正文 |

## 金额规范（本仓独有）

- 金额一律右对齐、等宽数字（`font-variant-numeric: tabular-nums`），与列头对齐。
- 单位统一"元"，保留两位小数；列表不显示千分位以外的缩写（不写 "1.2w"）。
- 负数与退款用 `$--color-danger`，正数收入用 `$--color-success`，中性流水用正文色。
- 汇总卡片与明细表的小数位必须一致，避免"卡片 12345.6 / 表格 12345.60"。

## 间距 / 圆角 / 字号

- 间距只用 4 / 8 / 12 / 16 / 24 / 32；卡片内边距 24，卡片之间 16，区块之间 32。
- 圆角：按钮与输入框 4，卡片 4，弹窗 4，标签 2。
- 字号：12 辅助 / 13 紧凑 / 14 正文 / 16 区块标题 / 20 金额汇总。更大字号先建变量。

## 控件尺寸

- 表单与筛选条默认尺寸（32px）；表格内操作按钮 `size="small"`。
- 表格默认行高 46；对账页需要双行（订单号 + 渠道流水号）时用 `min-height` 撑开。

## 组件约定

- **表格**：统一 `el-table` + `el-pagination`；金额列固定宽度并对齐，操作列不默认固定。
- **状态**：订单状态用 `el-tag` 的四档（success / warning / danger / info），状态文案全站唯一，不在单页改叫法。
- **弹窗**：统一 `el-dialog`，宽度 640（配置）/ 900（明细）。
- **五态齐全**：空态、加载态、错误态、超长订单号（`show-overflow-tooltip`）、超多数据（分页）。

## 布局

- 页面骨架：`src/layout`。业务模块：账单 `bill`、数据 `data`、财务 `finance`、商户 `firm`、表单 `form`、机构 `organization`、支付 `pay`、服务 `serve`、系统 `system`、表格 `table`、登录 `login`。
- 断点：`>=1280` 侧栏常显；`<1280` 允许折叠。

## 禁则

- 不写裸色值；金额颜色只走 success / danger 两档语义色。
- 不用 `!important`；不新增 `/deep/`、`>>>` 穿透。
- 卡片不同时用 `box-shadow` 与 `1px` 描边。
- 不用渐变文字、毛玻璃、emoji 图标；不用红绿以外的颜色表达金额正负。

## 已知缺口

1. 无 28 / 32 字号变量，汇总大数字目前靠内联样式；
2. 无独立阴影等级与圆角变量，沿用 Element 默认；
3. `_svgicon.css` / `_svgicon.min.css` 与 `.scss` 并存，图标相关改动只改 `.scss`。