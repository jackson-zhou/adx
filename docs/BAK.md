# AdX 技术文档（双层结构：小结 + 技术详情）

> 小结：这套 AdX 是“预算接单—流量出货—对账结算—扣量拿利”的中枢。当前已能用后台手动扣量管利润；未来可加“流量质量评分 + 动态扣量 + 扶持提醒”，把钱挣得更稳更可控。

---

## 1. 引言与目的

- 文档目的：说明 AdX 如何承接预算与流量、如何记账与扣量；并给出质量评估、动态策略、部署运维的落地方案。
- 使用场景：当前为单预算 + 单流量主场景，弱化多方实时竞价，聚焦调度、结算与利润管理。

> 小结：现在就能投、能看账、能扣量赚钱；后续还能更聪明地“该扣就扣、该扶就扶”。

---

## 2. 架构概览（示意图 + 说明）

![图 1 架构概览](diagrams/diagram01.svg)

[下载 PNG](diagrams/diagram01.png)

- 实时层：`adx-rtb/` 接预算与流量请求，生成原始曝光、点击、收入、支出。
- 策略层：规划中的策略引擎，承载扣量、分层、质量评分。
- 数据层：MySQL 存储核心报表表，日志仓用于大数据分析。
- 运营层：`adx-admin` + `adx-frontend` 提供可视化配置、报表、扣量、对账。

> 小结：一头接预算，一头接流量，中间做策略与记账；后台即可“看账、改扣量、导出”。

---

## 3. 数据流程（现状与增强）

![图 2 数据流程](diagrams/diagram02.svg)

[下载 PNG](diagrams/diagram02.png)

- 关键表：
  - `web_report_ledger`：按广告位 + 日期汇总，持有原始/预期指标、扣量比例、分成比例、操作者信息。
  - `web_report_detail`：明细级记录，支持单条扣量与备注。
  - `web_report_channel` / `web_report_dist`：渠道、媒体维度的聚合。

> 小结：原始数据与扣量后的预期数据双轨保存，既能赚钱又能对账。

---

## 4. 功能模块概览

![图 3 功能模块](diagrams/diagram03.svg)

[下载 PNG](diagrams/diagram03.png)

- 每个模块建议配一张后台截图或接口示意（后续补充），提升视觉效果。

---

## 5. 扣量机制（现状）与示意

### 5.1 后台入口

- 页面：`adx-frontend/src/views/manage/account/detail/index.vue`（扣量设置弹窗）。
- API：
  - `PUT /report/detail/buckle` → `ReportDetailServiceImpl.buckle(...)`（单条明细）。
  - `PUT /report/detail/deduction`（内部调用）→ `KnotDateServiceImpl.deductionLedger(...)`（按比例批量）。

### 5.2 数据写入流程

![图 4 扣量写入流程](diagrams/diagram04.svg)

[下载 PNG](diagrams/diagram04.png)

- 批量扣量：按比例重算 `show_smt_expected`、`clk_smt_expected`、`expenses_expected` 等字段。
- 手工扣量：直接改写目标明细的预期值并记录备注。

> 小结：两种扣量方式都保留原始值与预期值，核账时可追溯。

---

## 6. 扣量策略落地示例

### 6.1 当日扣量案例

| 指标                         | 原始值 | 扣量 15% 后预期值 | 说明                         |
|------------------------------|--------|-------------------|------------------------------|
| 展示数 `show_smt`            | 1,000  | 850               | 扣量比例 0.85                |
| 点击数 `clk_smt`             | 120    | 102               | 同比缩放                     |
| 收入 `income` (元)           | 500    | 500               | 收入保持不变                 |
| 支出 `expenses` (元)         | 300    | 255               | 分成比例 0.51 → 500 × 0.51  |
| 分成比例 `divided_into`      | 0.51   | 0.51              | 记录供审计                   |
| 扣量比例 `deduction`         | 0.85   | 0.85              | 记录供审计                   |
| 操作者 `set_show_name`       | 张三   | 张三              | 保留操作者                   |
| 操作时间 `set_show_time`     | 18:05  | 18:05             | 保留操作时间                 |

> 流程：后台输入扣量比例 → 系统写入 `web_report_ledger` 预期字段 → 导出“原始 vs 预期”报表对账。

### 6.2 策略引擎规划图

![图 5 扣量策略引擎](diagrams/diagram05.svg)

[下载 PNG](diagrams/diagram05.png)

- 分层示意表：

| 广告主等级 | 评估标准                          | 建议扣量区间 | 运营动作                          |
|------------|-----------------------------------|--------------|-----------------------------------|
| S          | ROI ≥ 150%，回款稳定              | 5% - 8%      | 保持稳定，重点客户                |
| A          | ROI 100% - 150%，无重大投诉       | 8% - 12%     | 主要利润贡献                      |
| B          | ROI 70% - 100%，待扶持            | 12% - 18%    | 搭配扶持策略 + 辅助优化           |
| C          | ROI < 70%，或存在风险标签         | 18% - 25%    | 严格控制，必要时暂停或降级        |

---

## 7. 流量质量与扶持流程

![图 6 质量与扶持流程](diagrams/diagram06.svg)

[下载 PNG](diagrams/diagram06.png)

- 扶持期动作：降低扣量 + 提供素材/定向建议 + A/B 测试。
- 复盘：对扶持案例做周报，成功则恢复扣量，失败则转入风控。

> 小结：质量评分支撑“扣得准”，扶持流程确保“该扶就扶”。

---

## 8. 监控、预警与对账

![图 7 监控与对账流程](diagrams/diagram07.svg)

[下载 PNG](diagrams/diagram07.png)

- 推荐指标：
  - 扣量：日扣量、扣量率、超阈值客户列表。
  - 利润：净利润、毛利率、ROAS、ARPU。
  - 风控：异常点击、作弊标签命中率、媒体投诉率。
- 对账流程：
  - 每日导出原始/预期数据对比 → 媒体/广告主对账 → 留存盖章。
  - 异常触发 → 复核 → 调整策略或回滚 → 记录闭环。

---

## 9. MVP 成果与迭代路线

### 9.1 MVP（已完成）
- 手工扣量（比例 + 单条）、报表导出、审计留痕。
- 日常对账流程、基础监控面板。

### 9.2 短期迭代（1-2 个月）
- 按广告主/媒体分层的批量扣量。
- 质量评分初版（规则阈值）。
- 扣量异常告警。
- 预期收益：利润率 +3~5%，异常扣量 -20%。
- 风险：策略过严导致合作紧张 → 需预设回滚。

### 9.3 中期迭代（3-6 个月）
- 策略引擎服务化（支持多维权重配置）。
- 扶持工作台（自动生成优化建议）。
- 指标看板与周报自动化。
- 预期收益：毛利 +8~12%，续投率 +10%。
- 风险：策略复杂度增加 → 需完善配置管理与测试。

---

## 10. 部署与资源建议

![图 8 部署拓扑](diagrams/diagram08.svg)

[下载 PNG](diagrams/diagram08.png)

- 基础资源：
  - `adx-rtb`：4C8G × 2，支持横向扩容。
  - `adx-admin`：2C4G。
  - MySQL：4C16G（主库）+ 只读副本。
  - 日志：对象存储保留 ≥30 天热数据。
- 运维建议：
  - Docker/K8s 或者轻量容器化部署。
  - 蓝绿/灰度以便策略调整时平滑上线。
  - 关键配置（扣量比例、策略脚本）应备份并建立审批流。

---

## 11. 代码锚点速查

- 批量扣量：`adx-admin/src/main/java/.../KnotDateServiceImpl.java#deductionLedger`
- 批量 SQL：`adx-admin/src/main/resources/mapper/ReportLedgerMapper.xml#deductionLedger`
- 单条扣量：`adx-admin/src/main/java/.../ReportDetailServiceImpl.java#buckle`
- 报表实体：`adx-admin/src/main/java/.../dao/entity/ReportLedger.java`
- 前端表单：`adx-frontend/src/views/manage/account/detail/index.vue`
- API 调用：`adx-frontend/src/api/manage/account/detail.js`
- 任务/调度：`adx-job-admin/`（可扩展监控、自动化任务）

---

## 12. 附录

### 12.1 字段速查

| 字段                      | 说明                               | 类型    | 所属表              |
|---------------------------|------------------------------------|---------|---------------------|
| `show_smt`                | 原始展示数                         | INT     | `web_report_ledger` |
| `show_smt_expected`       | 扣量后展示数                       | INT     | `web_report_ledger` |
| `clk_smt` / `clk_smt_expected` | 原始/预期点击数               | INT     | `web_report_ledger` |
| `income` / `income_expected`   | 收入原始/预期（乘 1e7 存储）| BIGINT  | `web_report_ledger` |
| `expenses` / `expenses_expected` | 支出原始/预期             | BIGINT  | `web_report_ledger` |
| `deduction`               | 扣量比例（0~1）                    | DECIMAL | `web_report_ledger` |
| `divided_into`            | 分成比例                           | DECIMAL | `web_report_ledger` |
| `remark`                  | 运营备注                           | VARCHAR | `web_report_detail` |

### 12.2 接口速查

- `PUT /report/detail/buckle`：单条明细调整。
- `PUT /report/detail/is/right`：对账标记。
- `GET /report/detail/select`：明细报表查询。
- （规划）`POST /strategy/deduction/rules`：策略规则配置。

---

### 结语

- 现在：已经可以通过后台“手工或批量扣量”并保留原始数据，确保对账透明。
- 未来：引入质量评分与策略引擎，实现“扣得精准、扶得及时、赚得可控”，并配套监控、预警与运维保障。

