# AdX 全量部署指南

> 适用于当前仓库（Java 21 + Spring Boot 3.3.x）全功能环境，包含 RTB、Admin、XXL-Job 调度中心、React 前端、Vue 前端以及依赖的 MySQL / Redis / ClickHouse。

---

## 1. 仓库结构概览

| 模块 | 描述 | 对应 Docker 镜像 |
| --- | --- | --- |
| `adx-rtb` | 实时竞价服务（com.dezhong.adx.rtb 全量） | `adx-rtb:latest` |
| `adx-admin` | 管理后台（账户、报表、合同、日志等） | `adx-admin:latest` |
| `adx-job-admin` | XXL-Job 调度中心（任务管理、日志） | `adx-job-admin:latest` |
| `adx-frontend` | React/Vite 演示前端 | `adx-frontend:latest` |
| `adx-frontend-vue` | 旧版 Vue 全量运营后台 | `adx-frontend-vue:latest` |
| `infra/docker-compose.yml` | 一站式本地/测试环境模板 | - |

---

## 2. 外部依赖

| 组件 | 版本 | 备注 |
| --- | --- | --- |
| MySQL | 8.4（可兼容 5.7+） | 存储 RTB/Admin/Job 数据 |
| Redis | 7.4 | 缓存、限流、事件队列 |
| ClickHouse | 23.x | 报表聚合、日志分析 |
| OSS（可选） | 阿里 OSS 或兼容 S3 | 文件上传（创意、导入模板等） |
| XXL-Job Executor | 参考 `adx-job-admin` 文档 | 若需要远程调度 Worker |

---

## 3. 配置文件

### 3.1 RTB (`adx-rtb/src/main/resources`)

- `application.yml`：公共配置（端口、MyBatis、管理端点）。
- `application-dev.yml`：示例开发环境，包含：
  - `spring.datasource`（MySQL 连接）
  - `spring.redis`
  - `clickhouse.datasource`
  - `xxl.job` 客户端配置
  - 自定义业务域（`domain.*`, `oss.*`, `report.*` 等）
- `redis.script/*`：Lua 脚本（限流、黑名单等）。
- `mapper/*`：MyBatis XML。
- `qqwry.dat`：IP 库。

> 生产环境：推荐将 `application.yml` 切换为 `application-prod.yml`（可基于 dev 改写），敏感信息通过环境变量或配置中心注入。

### 3.2 Admin (`adx-admin/src/main/resources`)

- `application.yml`：多数据源、Redis、邮件、OSS、xxl-job、ClickHouse 等基础配置。
- `application-dev.yml`：示例开发环境覆盖所有模块。
- `mapper/`：MyBatis XML。
- `templates/`：邮件/导出模板。
- `META-INF/additional-spring-configuration-metadata.json`：自定义配置元数据。

### 3.3 Job Admin (`adx-job-admin/src/main/resources`)

- `application.yml`、`application-dev.yml`：运营后台地址、登录账户、调度器端口。
- `mybatis-mapper/*`, `templates/*`, `static/*`：XXL-Job 自带资源。

### 3.4 前端

- React 版：`.env` 或 Docker 环境变量 `VITE_API_BASE_URL`。
- Vue 版：`.env.development` / `.env.production` 或 Docker 环境变量 `VUE_APP_BASE_API`。

---

## 4. 构建与打包

### 4.1 后端

```bash
cd adx-rtb && mvn clean package -DskipTests
cd adx-admin && mvn clean package -DskipTests
cd adx-job-admin && mvn clean package -DskipTests   # 若需完整测试需提前启动执行器
```

对应 Docker 镜像：

```bash
docker build -t adx-rtb:latest ./adx-rtb
docker build -t adx-admin:latest ./adx-admin
docker build -t adx-job-admin:latest ./adx-job-admin
```

### 4.2 前端

```bash
cd adx-frontend && npm install && npm run build && docker build -t adx-frontend:latest .
cd adx-frontend-vue && npm install --legacy-peer-deps && npm run build && docker build -t adx-frontend-vue:latest .
```

---

## 5. docker-compose 启动

```bash
cd infra
docker compose up -d
```

默认暴露端口：

| 服务 | 端口 |
| --- | --- |
| MySQL | 3306 |
| Redis | 6379 |
| ClickHouse HTTP / TCP | 8123 / 9000 |
| RTB | 18080 |
| Admin | 18081 |
| Job Admin | 18082 |
| React 前端 | 5173 |
| Vue 前端 | 8070 |

> 如需连接本地 IDE 调试，可把容器网络端口映射到宿主机，再在 `application-dev.yml` 中使用 `host.docker.internal`。

---

## 6. 数据初始化

1. **MySQL**
   - 导入旧系统的 schema（`dev.sql` + 增量脚本）。
   - 初始化业务表（账户、DSP、广告位、合同、预算等）。
2. **Redis**
   - 根据 `report.*` 配置预热必要 Key（如黑名单、限流计数、事件队列）。
3. **ClickHouse**
   - 建表：参考旧系统脚本（通常位于运维脚本或 `docs` 中）。
   - 执行定时任务，从 MySQL/Redis 抽取数据。
4. **XXL-Job**
   - 启动 `adx-job-admin`，登录管理端（默认用户名密码可在 `application.yml` 查阅）。
   - 注册执行器：在 Admin/RTB `application-dev.yml` 中配置 `xxl.job.admin.addresses` & `xxl.job.executor.*`。
   - 初始化 Job：可通过导入数据库表或 UI 手动创建。

---

## 7. 联调与验证

1. **RTB**
   - 使用 `forward_microengine_request.json` 或 `tmp_microengine_request.json` 发送测试请求，确认 DSP 适配器回包、日志写入、Redis 队列正常。
   - 验证 Report/Tracking/Redirect 接口返回与旧系统一致。
2. **Admin**
   - 登录 React 或 Vue 前端，检查账号、DSP、广告位、创意、合同、报表、日志、任务等页面是否可用。
   - 下载报表、导入模板、文件上传验证。
3. **Job**
   - 在 Job Admin 创建/触发任务，如：索引加载、报表聚合、Redis Key 重置、异常预警。
   - 检查执行日志/报警邮件。
4. **监控**
   - Prometheus/Grafana：接入 `adx-rtb` 与 `adx-admin` 暴露的指标。
   - Sentinel/日志：观察限流、异常告警是否落库/发送。

---

## 8. 生产建议

- **配置中心**：将数据库、Redis、OSS、密钥等放入统一配置中心或密钥管理服务；Docker 仅注入非敏感参数。
- **日志与监控**：接入 ELK/ClickHouse + Grafana，替换或同步旧系统的日志与报表口径。
- **CI/CD**：建议在构建阶段完成单元测试、集成测试、静态检查，生成版本化镜像。
- **灰度策略**：RTB 与 Admin 均支持多实例部署，可通过 Nginx/LB 进行流量切分，逐步替换旧系统。

---

如需补充特定环境（测试 / 预发布 / 生产）的配置示例，可在本指南基础上新增对应章节，以便团队快速落地。 

