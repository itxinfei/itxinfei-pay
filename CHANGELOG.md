f9c1423|2026-12-10|docs: README 中的旧包路径同步为 com.itxinfei- `f9c1423` 2026-12-10 docs: README 中的旧包路径同步为 com.itxinfei

## v0.1.1（2026-12-25）

### 修复

- fix: 依赖对齐gson2.14.0与jjwt0.13.0
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- refactor: commons-lang 迁移 commons-lang3
- chore: 同步 lockfile（依赖去 ^/~ 钉版后）
- chore: 前端依赖去 ^/~，钉精确版本
- chore: 补 .nvmrc，固定 Node 24.16.0
- chore: 去除整仓 -SNAPSHOT，版本转正式（规范禁止 SNAPSHOT）
- chore: 忽略前端构建产物 dist 目录
- refactor(ui): 收银台前端由 vue-cli 迁移到 vite，移除 babel/postcss 与环境配置
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- docs: 补 .github issue/PR 模板（+bug/feat/pr）

