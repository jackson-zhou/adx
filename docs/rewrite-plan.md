# AdX 现代化重写迁移方案

## 目标

- 统一技术栈：后端 Java 21 + Spring Boot 3.3，前端 React 18 + Ant Design 5。
- 复用既有数据库与核心业务数据，逐步淘汰旧版代码。
- 构建可持续交付的容器化与 CI/CD 流程。

## 模块概览

| 模块 | 状态 | 说明 |
| ---- | ---- | ---- |
| `adx-rtb` | 开发中 | 实时竞价、投放计划 API、探活接口，已提供 MySQL/Redis 连接与 REST 骨架。 |
| `adx-frontend` | 开发中 | 登录、仪表盘、投放管理界面；通过 Axios + React Query 访问新 API。 |
| `adx-admin` | 未启动 | 运营后台 API，计划与 `adx-rtb` 共用鉴权与网关。 |

## 数据复用策略

1. **数据库**：沿用旧库，`application.yml` 通过环境变量注入 `DB_URL/DB_USERNAME/DB_PASSWORD`，建议配合 Flyway 编写增量脚本。
2. **缓存**：Redis 连接参数亦通过环境变量传入，Compose 默认暴露 `redis:6379`。
3. **配置**：敏感信息集中在部署层（Compose/K8s Secret），代码库不存储凭据。

## API 现状

- `/api/probe/*`：DB/Redis 探活。
- `/api/campaigns/active`、`/api/campaigns/{id}`：投放计划读取，使用 `JdbcTemplate` 直接访问表 `ad_campaign`。
- `/api/bid/decide`：竞价决策示例，后续将接入实时曝光/点击策略。

前端通过 `VITE_API_BASE_URL` 指向 `adx-rtb` 服务，登录页面暂以内置 token 模拟，待后端鉴权实现后切换为真实接口。

## 容器化与 CI/CD

- `infra/docker-compose.yml`：一次性启动 MySQL、Redis、后端、前端。
- `adx-rtb/Dockerfile`：多阶段构建 Spring Boot JAR。
- `adx-frontend/Dockerfile`：Node 构建 + Nginx 托管。
- `.github/workflows/ci.yml`：在 `rewrite-modern-stack` 分支运行 Maven 测试与前端构建。

## 测试与上线步骤

1. `mvn -B test` / `npm run build` 通过。
2. `docker compose up --build` 验证容器化部署。
3. 接入真实数据库，执行 Flyway 脚本检查结构差异。
4. 补齐鉴权、日志、监控后进行预生产回归。
5. 将生产流量切换到新集群，确认无误后删除 `bak/` 目录。

## 后续待办

- [ ] 实现 `adx-admin` 模块及统一鉴权。
- [ ] 编写 Flyway 迁移脚本与种子数据。
- [ ] 将竞价决策与监控链路对接 Kafka/Prometheus。
- [ ] 增加端到端测试、性能压测与报警策略。

