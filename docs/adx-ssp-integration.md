# 懋诚Adx-SSP 对接指南

> 适用对象：需要与 Adx 实时竞价平台（`adx-rtb` 工程）进行程序化广告对接的 SSP 团队。

---

## 1\. 接入概览

*   **服务名称**：`adx-rtb`
*   **外部访问域名**：`https://adx.ycfog.com`
*   **核心能力**：接收媒体竞价请求 → 校验与规则命中 → 并发调度 DSP → 统一排序与收益计算 → 返回创意与监测
*   **基础流程**：
    1.  SSP 向 Adx `/alliance/bid`（或 `/alliance/gzip`）提交竞价请求；
    2.  Adx 将请求转换为内部 `BidRequest`，执行全局与广告位匹配（`GlobalMatch`、`SlotMatch`）；
    3.  `BiddingServiceImpl` 并发调用 DSP（`RequestServiceManager`），聚合 `BidResponse`；
    4.  过滤关键字、计算利润（`ScoringAndRank`），生成媒体侧响应；
    5.  SSP 渲染创意并按返回的监测链路回传曝光、点击等事件。
*   **异常回退**：
    *   无填充 → `HTTP 204`（响应体为空）；
    *   服务错误 → `HTTP 500` + `nbr` 错误码；
    *   合法请求但无 DSP 返回 → 视为无填充。

---

## 2\. 服务端点与传输要求

线上统一使用 `https://adx.ycfog.com` 作为访问域名（默认 443 端口，无需额外端口拼接）。

| 模块 | 请求路径 | 方法 | 编码 | 说明 |
| --- | --- | --- | --- | --- |
| 常规请求 | `/alliance/bid` | POST | `application/json` | 标准竞价入口 |
| 压缩请求 | `/alliance/gzip` | POST | JSON + `Content-Encoding:gzip` | 与 `/bid` 等价，体积优化 |

**HTTP 头建议**

*   `Content-Type: application/json; charset=utf-8`
*   `Content-Encoding: gzip`（仅对 `/alliance/gzip` 生效）
*   `X-SSP-ID`、`X-Trace-Id` 等自定义头便于排障（推荐）

**时延要求**

*   媒体端 `tmax` 建议 ≤ 300 ms，保留 50 ms 网络缓冲；
*   服务端单个 DSP 请求超时为 450 ms（`bid.executor.timeout` 配置）；
*   建议对 `HTTP 5xx` 执行指数退避重试，对 `204` 不重试。

---

## 3\. 请求报文定义（`AllianceBidReq`）

### 3.1 顶层字段

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `id` | string | 是 | 请求唯一 ID |
| `version` | string | 是 | 接口版本，固定 `1.0.0` |
| `imp` | array | 是 | 曝光位列表，至少 1 个 |
| `app` | object | 是 | 媒体应用信息 |
| `device` | object | 是 | 设备信息，需携带有效 ID |
| `user` | object | 否 | 用户画像，可选 |
| `test` | int | 否 | 0=正式，1=测试（不计费） |
| `tmax` | int | 否 | 媒体侧超时时间（ms），默认 300 |

### 3.2 `imp`（曝光位）结构

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `id` | string | 是 | 曝光位请求 ID |
| `tagid` | int | 是 | Adx 配置的广告位 ID |
| `type` | int | 是 | 1-Banner、2-开屏、3-插屏、4-原生、5-激励视频 |
| `bidfloor` | int | 否 | 底价（分）。未传则沿用配置 |
| `dplink` | int | 否 | DeepLink 支持标记（0/1） |
| `banner` | object | 条件 | `type`\=1/2/3 时必填 |
| `video` | object | 条件 | `type`\=4/5 时必填 |
| `pmp` | object | 否 | 私有化交易参数 |
| `ext` | object | 否 | 扩展字段（如搜索词 `queryWord`） |

`**banner**` **字段**

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `w`/`h` | int | 期望宽高（px） |
| `wmin`/`hmin`/`wmax`/`hmax` | int | 尺寸范围控制 |
| `iamount` | int | 图片数量（单图/三图等） |
| `mimes` | array | 支持的 MIME 类型，例：`image/jpg` |

`**video**` **字段**

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `w`/`h` | int | 播放容器宽高（px） |
| `minduration` | int | 最短时长（秒） |
| `maxduration` | int | 最长时长（秒） |
| `mimes` | array | 视频格式，例：`video/mp4` |

### 3.3 `app` 信息

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `id` | string | 是 | 媒体应用 ID |
| `name` | string | 是 | 应用名称 |
| `bundle` | string | 是 | 包名（Android）/BundleId（iOS） |
| `ver` | string | 是 | 版本号 |

### 3.4 `device` 信息

*   至少提供任一可识别 ID：`did`、`didmd5`、`oaid`、`oaidmd5`、`idfa`、`idfv`、`caid`。
*   建议同步提供网络、地理位置等上下文数据，以提升定向效果。

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `ip` | string | 是 | 终端外网 IP |
| `ua` | string | 是 | User-Agent |
| `devicetype` | int | 是 | 0-未知、1-手机、2-平板 |
| `make` / `model` | string | 否 | 设备厂商 / 型号 |
| `os` / `osv` | string | 是 | 操作系统及版本（`ANDROID`/`IOS`） |
| `connectiontype` | int | 否 | 0-未知、1-以太网、2-WiFi、3~7-移动网络 |
| `carrier` | int | 否 | 46000-移动、46001-联通、46003-电信 |
| `did`/`didmd5` | string | 否 | IMEI 明文 / MD5 |
| `oaid`/`oaidmd5` | string | 否 | OAID 明文 / MD5 |
| `idfa`/`idfamd5` | string | 否 | iOS IDFA |
| `idfv` | string | 否 | iOS IDFV |
| `caid` | string | 否 | 中国广告协会设备标识 |
| `dpid`/`dpidmd5` | string | 否 | Android ID |
| `mac`/`macmd5` | string | 否 | MAC 地址 |
| `geo` | object | 否 | {`lat`,`lon`,`type`,`city`,`region`} |
| 其余扩展字段 | \- | 否 | 支撑特定渠道统计（参见 `AllianceDeviceReqBean`） |

### 3.5 `user` 信息

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `id` | string | 媒体用户 ID |
| `yob` | int | 出生年份（YYYY） |
| `gender` | string | 性别：`M`/`F`/`O` |
| `keywords` | string | 兴趣标签，逗号分隔 |
| `installedAppPkgList` | array | 已安装应用包名 |

### 3.6 请求示例

```
{
  "id": "202501010001",
  "version": "1.0.0",
  "test": 0,
  "tmax": 280,
  "app": {
    "id": "21905",
    "name": "化妆教程",
    "bundle": "com.example.app",
    "ver": "1.0.0"
  },
  "device": {
    "ip": "39.85.141.130",
    "ua": "Mozilla/5.0 (Linux; U; Android 7.1.1; zh-CN; HM NOTE 1LTE)",
    "devicetype": 1,
    "make": "Xiaomi",
    "model": "HM NOTE 1LTE",
    "os": "ANDROID",
    "osv": "7.1.1",
    "connectiontype": 2,
    "carrier": 46000,
    "did": "866032025851425",
    "didmd5": "6eb00f69069b6896c0a7ec3ad364b2e8",
    "oaidmd5": "d41d8cd98f00b204e9800998ecf8427e",
    "geo": {"lat": 35.0, "lon": 116.0, "type": 1}
  },
  "imp": [
    {
      "id": "slot-1",
      "tagid": 1001203,
      "type": 4,
      "bidfloor": 500,
      "video": {
        "w": 720,
        "h": 1280,
        "minduration": 15,
        "maxduration": 30,
        "mimes": ["video/mp4"]
      },
      "ext": {"queryWord": "美妆教程"}
    }
  ]
}
```

---

## 4\. 响应报文定义（`AllianceBidRes`）

### 4.1 HTTP 状态码

| 状态码 | 说明 |
| --- | --- |
| `200` | 正常返回，`seatbid` 可能为空 |
| `204` | 无填充，响应体为空 |
| `400` | 请求解析或参数错误 |
| `500` | 服务内部错误，`nbr` 指示原因 |

### 4.2 顶层字段

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `id` | string | 是 | 回填请求 ID |
| `bidid` | string | 是 | Adx 响应 ID |
| `seatbid` | array | 否 | 竞价结果集合（当前仅返回一组） |
| `nbr` | int | 否 | 错误码：1-技术错误、2-非法请求、3-爬虫、4-可疑、5-IP 风险等 |
| `timing` | long | 否 | 服务耗时（毫秒），用于联调统计 |

### 4.3 `seatbid[0].bid[]` 字段

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `id` | string | 是 | 填充唯一标识 |
| `impid` | string | 是 | 对应请求曝光位 ID |
| `price` | int | 是 | 媒体结算价（分） |
| `dealid` | string | 否 | 私有交易 ID |
| `ad_type` | int | 是 | 1-文本、2-图片、3-图文、4-视频 |
| `title` / `desc` | string | 否 | 创意文案 |
| `images` | array | 否 | 图片素材列表（含宽高） |
| `video` | object | 否 | 视频素材信息（URL、宽高、时长等） |
| `app` | object | 否 | 下载类信息（包名、大小等） |
| `clickurl` | string | 是 | 点击落地页 |
| `clickurl_header` | object | 否 | 带 Header 的点击 URL（`is_tracking_header=1` 时） |
| `deeplink` | string | 否 | DeepLink |
| `mini_program_id`/`mini_program_path` | string | 否 | 微信小程序唤起信息 |
| `isdown` | int | 是 | 是否下载类（0/1） |
| `isdeep` | int | 是 | 是否 DeepLink（0/1） |
| `ismin` | int | 是 | 是否小程序（0/1） |
| `tracking` | array | 否 | 监测事件列表（事件 + URL） |
| `tracking_header` | array | 否 | 带 Header 的监测链接 |
| `nurl` | string | 是 | 胜出通知 URL |
| `macro` | int | 是 | 宏替换类型：0-通用，1-广点通扩展 |
| `oppoChannel` | string | 否 | OPPO 渠道编号 |
| `adid` | string | 否 | 广告主创意 ID |

### 4.4 响应示例

```
{
  "id": "202501010001",
  "bidid": "0c02db9dad9b4c4e98986bc4d3e1a3c9",
  "seatbid": [
    {
      "bid": [
        {
          "id": "a8c3567692984eb9a36e39b75e0f0ef3",
          "impid": "slot-1",
          "price": 620,
          "ad_type": 3,
          "title": "新手必学美妆课堂",
          "desc": "30 天轻松掌握专业化妆技巧",
          "images": [
            {"url": "https://cdn.example.com/creative/img1.jpg", "w": 720, "h": 1280}
          ],
          "clickurl": "https://landing.example.com/c/abc123",
          "deeplink": "example://open/detail/abc123",
          "isdown": 0,
          "isdeep": 1,
          "ismin": 0,
          "tracking": [
            {"event": "WIN", "urls": ["https://trk.adx.com/win?..."]},
            {"event": "IMP", "urls": ["https://trk.adx.com/imp?..."]},
            {"event": "CLICK", "urls": ["https://trk.adx.com/click?..."]}
          ],
          "nurl": "https://trk.adx.com/win?..."
        }
      ]
    }
  ],
  "timing": 128
}
```

---

## 5\. 监测与宏替换

*   **监测事件**：`tracking`/`tracking_header` 对应 `EventTypeEnum`，覆盖竞价、曝光、点击、视频进度、DeepLink 成功/失败、下载流程等。
*   **带 Header 的监测**：当 `is_tracking_header=1`，需按返回的 `header_urls` 设置请求头后上报。
*   **胜出通知**：`nurl` 必须在竞价胜出后立即回调，可自定义重试策略。
*   **宏替换**：常用宏如下（完整列表参见 `MacroEnum`）：
    *   `__AUCTION_ID__`：BidRequest.id
    *   `__AUCTION_BID_ID__`：BidResponse.bidid
    *   `__AUCTION_IMP_ID__`：BidRequest.imp.id
    *   `__AUCTION_PRICE__`：DSP 胜出价（分）
    *   `__TS__` / `__TS_S__`：毫秒/秒时间戳
    *   `__WIDTH__` / `__HEIGHT__`、`__DOWN_X__` / `__DOWN_Y__` 等交互宏
*   **扩展数据**：监测 URL 中的 `ext` 为 AES 加密载荷，媒体侧仅需透传。

---

## 6\. 价格与收益说明

*   `price` 为 Adx 给媒体的结算价（分）。若采用纯分成且 DSP 返回价需结算，可能出现 `price=0` 的情况，请结合 `nurl` 宏解析实际收益。
*   `dealid` 用于私有化交易（PDB/PMP）；上线前需与商务配置一致。
*   内部字段 `bidPrice`、`winPrice`、`bidDspPrice` 等均以分或 1e-7 RMB 计价，媒体只需关注 `price` 与监测宏。

---

## 7\. 超时、并发与风控

*   **响应时限**：建议媒体端在 `tmax` 内完成响应；若超时，可能无法参与竞价。
*   **无填充策略**：关键字过滤或 DSP 无返回时直接 204；客户端应视为正常流程。
*   **性能监控**：`timing` 字段用于观察单次耗时，超过 300 ms 的请求会在服务端日志中记录。
*   **用户频控**：对于特定 DSP（如 ID=2030），Adx 会记录填充/未填充用户并执行限流；媒体侧应避免对同一用户短时间重复请求。

---

## 8\. 域名与安全策略

*   若广告位开启域名替换（`replaceDomainStatus=true`），Adx 会在响应前把素材与监测域名统一替换为公网域名：
    *   上报域名：`https://adx.ycfog.com/rd/rep/`
    *   素材域名：`https://adx.ycfog.com/rd/mat/`
*   请确保客户端可以访问上述域名，并放通对应 IP。
*   推荐在接入层增加 TLS/HTTPS、防重放和 IP 白名单等安全机制。
*   建议在生产环境配置调用频率上限，避免触发平台自保护。

---

## 9\. 联调流程与上线检查表

1.  核对广告位 `tagid`、素材尺寸、底价等配置；
2.  发送测试请求，确认设备 ID、网络、Geo 等关键字段完整；
3.  验证响应中的创意、`price`、`macro` 填充正确；
4.  逐一触发监测事件，确保 `WIN → IMP → CLICK` 及视频进度上报返回 `HTTP 200`；
5.  覆盖 DeepLink、小程序、下载类广告等特殊场景；
6.  检查 `timing`、填充率、超时率（目标 \< 5%），并比对收益数据；
7.  完成联合测试报告后安排上线，首日重点监控监测回调与收益波动。

---

## 附录 A：常见监测事件

| 事件 | 场景说明 |
| --- | --- |
| `WIN` | 竞价胜出回调 |
| `IMP` | 广告曝光 |
| `CLICK` | 广告点击 |
| `VIDEO_START` / `VIDEO_END` | 视频播放开始 / 结束 |
| `VIDEO_CLICK` | 视频内点击交互 |
| `VIDEO_ONE_QUARTER` / `VIDEO_HALF` / `VIDEO_THREE_QUARTER` | 视频播放 25% / 50% / 75% 进度 |
| `VIDEO_MUTE` / `VIDEO_UNMUTE` | 视频静音 / 取消静音 |
| `VIDEO_PAUSE` / `VIDEO_REPLAY` | 视频暂停 / 重新播放 |
| `DP_SUCC` / `DP_FAIL` | DeepLink 唤起成功 / 失败 |
| `DOWN_START` / `DOWN_END` | 应用开始下载 / 下载完成 |
| `INSTALL_START` / `INSTALL_END` | 应用开始安装 / 安装完成 |
| `CLOSE` | 广告关闭 |

如需更多事件类型，请联系平台技术支持获取最新列表与说明。

---