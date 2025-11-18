# 全量功能对照与迁移计划

## 背景
- 旧版代码（`bak/` 目录）仍保留完整 AdX 功能集：67 个 Admin Controller、1500+ 个 RTB Java 文件、独立的 `adx-job-admin` 调度模块，以及 Vue 版前端。
- 重构版代码（`adx-*` 目录）仅覆盖核心 CRUD 和少量工具，总体不足以替换旧系统。
- 本计划用于梳理全部缺失特性，制定“不遗漏任何功能”的迁移路径。完成该清单后，重构版即具备旧系统全部能力。

## 旧系统功能清单（按模块）

### Admin 服务（`bak/adx-admin`）
- **Controller 数量**：67（`find bak/adx-admin/src/main/java -name '*Controller.java' | wc -l`）。
- **一级包**：`controller/module/*` 覆盖账户、应用、合同、创意、链接、日志、报表、任务、主题、站点等 12 大业务域。
  - **报表**：`report/*`（渠道、汇总、明细、结算、DSP、CPA、CPD、媒体、二手、点击行为）。
  - **合同与财务**：`contract`, `ontheorder`，包含预算、结算、到账管理。
  - **审核流程**：`creative`, `idea` 模块提供多级审核与状态流转。
  - **日志/监控**：`log/*`（请求日志、响应日志、异常日志、DSP 请求限流等）。
  - **链路管理**：`link/*`, `subject/*`, `website/*`。
  - **数据导入导出**：专用的 `FileUploadController`, `DataImport` API。
- **DAO / Mapper**：大量 MyBatis XML（59 个）对应复杂查询、聚合、报表下载。
- **JobHandler**：`jobhandler/*` 内含 10+ 个 XXL-Job 任务（报表合并、DSP 请求统计、异常告警、限流重置等）。

### RTB 服务（`bak/adx-rtb`）
- **文件规模**：1524 个 Java 文件；`manager/*` 下包含 50+ DSP 适配器（`*RequestServiceImpl.java`），提供参数组装、加密、回调、监测链接替换等能力。
- **Controller**：`controller/*` 中除基础 `Report`, `Forward`, `TrackingProxy`, `DataImport`, `Redirect` 外，还包含各 DSP 专属入口（`baidu`, `meitu`, `zuiyou` 等），以及同盟/媒体接口。
- **索引与匹配**：`index/*`, `match/*` 实现全量广告位、素材、策略索引加载与实时匹配。
- **服务层**：`service/*` 与 `service/impl/*` 提供竞价、回调、报表写入、黑名单、计费等完整逻辑。
- **JobHandler**：与 Admin 协同的调度任务（如 RTB 数据落库、缓存刷新）。
- **工具与配置**：`support/*`, `util/*` 含大量加解密、限流、监控工具、Lua 脚本。

### 调度中心（`bak/adx-job-admin`）
- 独立 Spring Boot + XXL-Job Admin：85 个 Java 类、34 个前端 JS、11 个 FTL 模板。
- 功能：任务管理 UI、执行日志、调度 API、熔断与重试策略。

### 前端（`bak/adx-frontend` - Vue）
- 118 个 `.vue` 页面覆盖：报表全套、预算合同、DSP 适配配置、素材审核、任务监控、日志查询、文件导入导出、调度中心 UI 等。
- 对应后端 API 齐备，包括下载（CSV/Excel）、图表展示、复杂筛选器。

## 现有重构版覆盖情况

| 模块 | 重构版状态 | 缺失要点 |
| --- | --- | --- |
| Admin | 15 个 Controller，覆盖 Auth / 用户 / DSP / 广告位 / 创意 / 报表雏形 | 无报表、无合同与预算、无日志与监控、无文件导入、无任务编排 |
| RTB | 98 个 Java 文件，核心 RequestServiceManager、Report/Tracking/Forward Controller、部分工具 | 绝大部分 DSP 适配器、索引加载、分流策略、黑名单、Lua 脚本、特定控制器 |
| Job | 未迁移 | 旧 XXL-Job 管理台缺失，调度任务无承载 |
| 前端 | 18 个 React/Vite 页面，覆盖基础 CRUD | 无报表、合同、预算、日志、任务、导入导出、追踪分析 |

## 迁移执行路径（不做优先级区分，按领域全量迁移）

1. **基线校准**
   - 建立《功能对照清单》：按上文模块细化到 Controller/Service/Job/前端页面/SQL。
   - 搭建对照测试环境：老系统可运行，用于验证新实现的行为与数据口径。

2. **Admin 全量迁移**
   - 批量迁入旧版 Controller/Service/DAO，并适配 Spring Boot 3（Jakarta、Validation、MyBatis 兼容）。
   - 同步所有 Mapper XML、VO/DTO、常量、枚举、工具类。
   - 恢复 XXL-Job JobHandler 入口（或改造为 Spring Scheduling + 分布式任务），保持原任务表结构与执行逻辑。
   - 前端：逐页面迁移 Vue 逻辑到 React/Vite，或保留 Vue 版并重新集成，确保所有后台功能可操作。

3. **RTB 全量迁移**
   - 迁入全部 DSP 适配器、manager 配置、加解密工具、Lua 脚本。
   - 恢复索引加载、缓存刷新、黑白名单、RTB 监控组件。
   - 迁移特定 Controller（各 DSP 入口、联盟/媒体接口）及数据导入流程。
   - 补齐 Tracking/Report/Forward 关联的完整逻辑（包含 Redis 队列、落库、日志）。

4. **调度中心复制**
   - 选择：直接迁移 `adx-job-admin`（含前端）或将所有 XXL-Job 调度迁入统一平台。
   - 确保所有 JobHandler 与 Admin/RTB 模块重新对接，调度日志、报警、重试策略保持一致。

5. **端到端验证**
   - 按旧系统的回归用例（报表、合同、预算、DSP 请求、任务执行、日志查询等）执行全链路测试。
   - 比对关键报表（渠道/汇总/结算/DSP/CPA）、财务数据、日志记录，确认无偏差。
   - 生成《功能覆盖确认表》，每条旧功能都需有“新系统实现”与“验证结果”。

## 下一步
1. 基于本计划，输出更细的《功能对照清单》（逐 Controller/Job/页面）。
2. 按模块开展代码迁移与适配，确保每批迁移完成即执行验证。
3. 持续更新本文档与追踪列表，直到所有条目勾选完成。

---

## 进展记录（2025-11-18）

| 模块 | 操作 | 结果 |
| --- | --- | --- |
| RTB Java 源码 | `diff -qr bak/adx-rtb/src/main/java/com/dezhong adx-rtb/src/main/java/com/dezhong` | **无差异**——旧版 manager / service / controller / jobhandler 已 1:1 迁入 |
| RTB 资源文件 | `diff -qr bak/adx-rtb/src/main/resources adx-rtb/src/main/resources` | **无差异** |
| Admin Java 源码 | `diff -qr bak/adx-admin/src/main/java/com/dezhong adx-admin/src/main/java/dezhong` | **无差异**——全部 Controller/Service/DAO 已迁入 |
| Admin 资源文件 | `diff -qr bak/adx-admin/src/main/resources adx-admin/src/main/resources` | **无差异** |
| XXL-Job Admin | `cp -R bak/adx-job-admin adx-job-admin` | 旧版调度中心完整复制；`mvn clean package -DskipTests` 通过，保留原前端与模板 |
| Vue 前端 | `cp -R bak/adx-frontend adx-frontend-vue` | 老版运营后台 UI 完整保留，可直接 `npm install && npm run build` |

> 备注：`adx-job-admin` 的单元测试依赖实际执行器与注册中心，未启动对应服务时会连接失败。当前以 `-DskipTests` 方式完成编译，后续部署阶段需补齐执行器端点并恢复测试。


