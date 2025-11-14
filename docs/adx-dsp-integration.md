# 懋诚ADX-DSP 实时竞价接口

> 面向计划与懋诚ADX实时竞价平台对接的 DSP（Demand-Side Platform）技术团队。

---

## 1\. 前言

### 1.1 简介

懋诚ADX为外部 DSP 提供实时竞价（RTB）接口，支持公开竞价与 PMP/PD 保量场景。本文档阐述从商务对接、联调到上线的流程，并详细定义 BidRequest / BidResponse、监测、价格加密及异常处理策略。

### 1.2 名词说明

| 缩写 | 说明 |
| --- | --- |
| Adx | 懋诚广告交易平台 |
| DSP | 需求方平台，用于处理竞价请求并返回出价 |
| PMP/PD | 私有化交易（Programmatic Guaranteed / Preferred Deal） |
| QPS | 每秒请求数（Queries Per Second） |
| RTB | 实时竞价（Real-Time Bidding） |

---

## 2\. 对接流程

### 2.1 阶段说明

| 阶段 | DSP 方工作 | 懋诚ADX 支持 |
| --- | --- | --- |
| 商务评估 | 提交资质、投放能力、流量类型 | 商务引入、确认合作模式 |
| 同步资料 | 填写竞价域名、出价上限、监测域名、QPS 等 | 配置白名单、广告位、价格宏、结算信息 |
| 文档开发 | 按本文档实现请求解析与响应构造 | 提供测试账号、示例请求响应 |
| 联调测试 | 验证胜出回调、监测、价格加密、超时时间 | 提供调试日志、协助问题定位 |
| 正式投放 | 切换正式流量，监控核心指标 | 配置产线流量及监控告警 |
| 数据结算 | 对账曝光/点击/消耗及其他 KPI | 提供日报/周报、结算明细 |

---

## 3\. 程序化对接要求

### 3.1 通信方式

*   Adx 主动向 DSP 下发 HTTP POST 请求；
*   默认使用公网 HTTPS，源域名 `adx.ycfog.com`，端口 443；
*   DSP 需支持 SNI/TLS1.2+，建议配置证书校验与双向白名单。

### 3.2 编码方式

*   请求与响应均为 UTF-8 编码的 JSON 文本；
*   建议启用压缩（gzip）以降低带宽，若启用请在响应头中显式声明。

### 3.3 HTTP 请求头

| Header | 值 | 说明 |
| --- | --- | --- |
| `Content-Type` | `application/json; charset=utf-8` | 必选 |
| `Connection` | `keep-alive` | 建议保持长连接 |
| `Accept-Encoding` | `gzip` | 可选，提升传输效率 |
| `X-Request-Id` | 唯一请求标识 | 便于故障排查 |

### 3.4 HTTP 响应

*   DSP 必须在 450 ms 内返回 HTTP 200，并附带有效 JSON；
*   4xx/5xx 状态码视为未填充，不会重试；
*   可选响应头：`Content-Encoding: gzip`、`Cache-Control: no-cache`。

### 3.5 超时时间与容量

| 项目 | 要求 |
| --- | --- |
| DSP 响应超时 | ≤ 300 ms，推荐 150 ms 内返回 |
| 峰值 QPS | 以双方沟通的容量配置为准，如需扩容提前 1 个工作日申请 |
| 可用性 | 近 7 日 HTTP 5xx 比例 \< 0.05% |

### 3.6 安全约束

*   建议 DSP 侧校验来源 IP/域名；
*   可在 HTTP Header 中设置签名（例如 HMAC），由双方约定；
*   若涉及素材、监测域名替换，可向技术支持申请域名映射列表。

---

## 4\. BidRequest 定义

### 4.1 顶层结构

| 字段 | 类型 | 必填 | 描述 |
| --- | --- | --- | --- |
| `id` | string | 是 | 本次竞价请求唯一 ID |
| `imp` | array | 是 | 曝光位列表，至少一项 |
| `app` | object | 是 | 媒体应用信息 |
| `device` | object | 是 | 设备信息，需提供可识别 ID |
| `user` | object | 否 | 用户画像数据 |
| `test` | int | 否 | 1=测试流量，0/缺省=正式流量 |
| `nocheck` | int | 否 | 1=跳过黑名单，仅联调使用 |
| `at` | int | 否 | 拍卖模式，固定返回 2（第二价格） |
| `tmax` | int | 否 | 媒体端超时阈值（ms） |
| `dealid` | string | 否 | 私有交易 ID |
| `isDividedinto` | bool | 否 | true 表示按分成结算 |
| `isFixedPrice` | bool | 否 | true 表示固定价模式 |

### 4.2 曝光位 `imp[]`

| 字段 | 类型 | 必填 | 描述 |
| --- | --- | --- | --- |
| `id` | string | 是 | 曝光位请求 ID |
| `tagid` | int | 是 | 懋诚ADX广告位 ID |
| `type` | int | 是 | 1-Banner、2-开屏、3-插屏、4-原生、5-激励视频 |
| `bidfloor` | int | 否 | 底价（分），缺省按配置底价或分成规则 |
| `dplink` | int | 否 | 0/1，是否支持 DeepLink |
| `banner` | object | 条件 | `type`\=1/2/3 时必填 |
| `video` | object | 条件 | `type`\=4/5 时必填 |
| `pmp` | object | 否 | 私有化交易配置 |
| `ext` | object | 否 | 扩展字段（如搜索词 `queryWord`） |

#### `banner`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `w` / `h` | int | 期望展示宽高（px） |
| `wmin` / `hmin` / `wmax` / `hmax` | int | 尺寸范围（可选） |
| `iamount` | int | 素材张数（单图/多图） |
| `mimes` | array | 支持的图片类型，如 `image/jpg` |

#### `video`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `w` / `h` | int | 播放容器宽高（px） |
| `minduration` / `maxduration` | int | 视频最短 / 最长时长（秒） |
| `mimes` | array | 支持的视频格式，如 `video/mp4` |

#### `pmp`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `private_auction` | int | 0=公开竞价，1=私有竞价 |
| `deals[]` | array | 私有化交易列表 |

`deals[]`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `id` | string | 交易唯一 ID |
| `bidfloor` | int | 底价（分） |
| `at` | int | 1=第一价格、2=第二价格、3=固定价 |

### 4.3 设备 `device`

| 字段 | 类型 | 必填 | 描述 |
| --- | --- | --- | --- |
| `ua` | string | 是 | User-Agent |
| `ip` | string | 是 | 终端外网 IP |
| `devicetype` | int | 是 | 0-未知、1-手机、2-平板、3-电视 |
| `make` / `model` | string | 是 | 设备厂商 / 型号 |
| `os` | string | 是 | `ANDROID` / `IOS` 等 |
| `osv` | string | 是 | 操作系统版本 |
| `h` / `w` | int | 是 | 屏幕高 / 宽（px） |
| `carrier` | int | 是 | 46000-移动、46001-联通、46003-电信、0-未知 |
| `connectiontype` | int | 是 | 0-未知、1-以太网、2-WiFi、3~7-蜂窝网络 |
| `did` / `didmd5` | string | 否 | IMEI 明文 / MD5 |
| `oaid` / `oaidmd5` | string | 否 | OAID 明文 / MD5 |
| `idfa` / `idfamd5` | string | 否 | iOS IDFA |
| `idfv` | string | 否 | iOS IDFV |
| `caid` / `caid_version` | string | 否 | CAID 及版本 |
| `dpid` / `dpidmd5` | string | 否 | Android ID |
| `mac` / `macmd5` | string | 否 | MAC 地址 |
| `geo` | object | 否 | 地理位置（见下） |
| 其他 | \- | 否 | 包括 `bootmark`、`hmscore` 等，可按需扩展 |

`geo`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `lat` / `lon` | double | 经纬度 |
| `type` | int | 1=GPS/定位服务，2=IP |
| `country` / `region` / `city` | string | 国家/地区/城市 |
| `llt` | string | 定位与请求的时间差（分钟） |

### 4.4 媒体 `app` 与用户 `user`

`app`

| 字段 | 类型 | 必填 | 描述 |
| --- | --- | --- | --- |
| `id` | string | 否 | 媒体应用 ID |
| `name` | string | 是 | 应用名称 |
| `bundle` | string | 是 | 包名/BundleId |
| `ver` | string | 是 | 应用版本 |
| `storeurl` | string | 否 | 应用商店地址 |
| `paid` | int | 否 | 0=免费、1=付费 |
| `keywords` | string | 否 | 应用关键词 |

`user`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `id` | string | 媒体侧用户 ID |
| `yob` | int | 出生年份（YYYY） |
| `gender` | string | `M`/`F`/`O` |
| `keywords` | string | 兴趣标签，逗号分隔 |
| `installedAppPkgList` | array | 已安装应用包名 |

### 4.5 请求示例

```
{
  "id": "b6f6f7f9b9b0409db15f6f7062b67cad",
  "test": 0,
  "tmax": 280,
  "imp": [
    {
      "id": "imp-1",
      "tagid": 1001203,
      "type": 4,
      "bidfloor": 600,
      "video": {
        "w": 720,
        "h": 1280,
        "minduration": 15,
        "maxduration": 30,
        "mimes": ["video/mp4"]
      },
      "ext": {
        "queryWord": "休闲游戏"
      }
    }
  ],
  "app": {
    "name": "示例应用",
    "bundle": "com.example.demo",
    "ver": "3.2.1"
  },
  "device": {
    "ua": "Mozilla/5.0 (Linux; Android 12; MIX 4 Build/SKQ1.211006.001)",
    "ip": "39.85.141.130",
    "devicetype": 1,
    "make": "Xiaomi",
    "model": "MIX 4",
    "os": "ANDROID",
    "osv": "12",
    "h": 2400,
    "w": 1080,
    "ppi": 440,
    "carrier": 46000,
    "connectiontype": 2,
    "oaidmd5": "6eb00f69069b6896c0a7ec3ad364b2e8",
    "geo": {
      "lat": 31.227,
      "lon": 121.470,
      "type": 1,
      "country": "CHN",
      "region": "上海",
      "city": "上海"
    }
  },
  "user": {
    "id": "u-292019",
    "gender": "M",
    "keywords": "体育,手游"
  }
}
```

---

## 5\. BidResponse 定义

### 5.1 顶层字段

| 字段 | 类型 | 必填 | 描述 |
| --- | --- | --- | --- |
| `id` | string | 是 | 回填请求 ID（复制 BidRequest.id） |
| `bidid` | string | 是 | DSP 生成的响应 ID，用于日志追踪 |
| `impid` | string | 是 | 对应曝光位 ID |
| `basePrice` | int | 是 | DSP 出价（单位：0.0000001 RMB） |
| `nurl` | string | 否 | 胜出通知 URL（可与 `nurls` 二选一） |
| `nurls` | array | 否 | 胜出通知 URL 列表 |
| `lurl` | string | 否 | 竞价失败回调 URL |
| `creative` | object | 是 | 创意信息（见下） |
| `tracking` | array | 否 | 监测事件列表 |
| `trackingHeader` | array | 否 | 需自定义 Header 的监测列表 |
| `dealid` | string | 否 | 私有交易 ID |
| `adid` / `crid` | string | 否 | DSP 广告/创意 ID |
| `clkDomain` | string | 否 | 指定点击域名（可选） |

> 注：`bidPrice`、`rofit` 等字段由懋诚ADX内部计算，DSP 无需返回。

### 5.2 `creative` 对象

| 字段 | 类型 | 必填 | 描述 |
| --- | --- | --- | --- |
| `clickUrl` | string | 是 | 点击或下载地址（支持宏替换） |
| `deeplink` | string | 否 | DeepLink 调起地址 |
| `clickurlHeader` | object | 否 | 带 Header 的点击地址，结构同 `HeaderUrl` |
| `mini_program_id` / `mini_program_path` | string | 否 | 微信小程序参数 |
| `imgUrl` | array | 否 | 图文素材 URL 列表 |
| `width` / `height` | int | 否 | 图片宽/高 |
| `videoUrl` | string | 否 | 视频素材 URL |
| `videoWidth` / `videoHeight` | int | 否 | 视频分辨率 |
| `duration` | int | 否 | 视频时长（秒） |
| `title` | string | 否 | 创意标题 |
| `textDesc` | string | 否 | 创意描述 |
| `logoUrl` / `logoSource` | string | 否 | 品牌 Logo 及来源 |
| `appPkg` | string | 否 | 下载包名 |
| `appName` | string | 否 | 应用名称 |
| `appDownUrl` | string | 否 | APK 下载链接 |
| `appIconUrl` | string | 否 | 应用 Icon |
| `appVersionCode` / `appVersionName` | string | 否 | 版本号/名称 |
| `appPublisher` | string | 否 | 开发者 |
| `appUserRights` / `appPrivacyAgreement` | string | 否 | 权限、隐私政策链接 |
| `md5` | string | 否 | 素材或 APK MD5 |
| `oppoChannel` | string | 否 | OPPO 渠道编号（如需） |

### 5.3 监测结构

`tracking[]`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `event` | string | 事件类型（见第 7 章） |
| `urls` | array | 对应监测上报 URL 列表 |

`trackingHeader[]`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `event` | string | 事件类型 |
| `header_urls` | array | `HeaderUrl` 列表 |

`HeaderUrl`

| 字段 | 类型 | 描述 |
| --- | --- | --- |
| `url` | string | 上报地址 |
| `headers` | array | 自定义 Header：`{"key":"X-Header","value":"xxx"}` |

### 5.4 响应示例

```
{
  "id": "b6f6f7f9b9b0409db15f6f7062b67cad",
  "bidid": "dsp-202511070001",
  "impid": "imp-1",
  "basePrice": 128000000,
  "nurl": "https://dsp.example.com/win?req_id=${AUCTION_ID}&price=__DSP_PRICE__",
  "lurl": "https://dsp.example.com/loss?req_id=${AUCTION_ID}&reason=${LOSS_REASON}",
  "creative": {
    "clickUrl": "https://landing.example.com/c/abc123?cid=__AUCTION_ID__",
    "deeplink": "exampleapp://open/detail?id=123",
    "title": "热门休闲手游",
    "textDesc": "全新版本上线，限时领取大礼包",
    "imgUrl": ["https://cdn.example.com/img/creative_001.jpg"],
    "width": 720,
    "height": 1280,
    "videoUrl": "https://cdn.example.com/video/creative_001.mp4",
    "videoWidth": 720,
    "videoHeight": 1280,
    "duration": 23,
    "appPkg": "com.example.game",
    "appName": "示例游戏",
    "appDownUrl": "https://cdn.example.com/apk/example.apk",
    "appPrivacyAgreement": "https://www.example.com/privacy"
  },
  "tracking": [
    {
      "event": "WIN",
      "urls": ["https://dsp.example.com/win_track?req=__AUCTION_ID__&price=__DSP_PRICE__"]
    },
    {
      "event": "IMP",
      "urls": ["https://dsp.example.com/imp?imp=__AUCTION_IMP_ID__&ts=__TS__"]
    },
    {
      "event": "CLICK",
      "urls": ["https://dsp.example.com/click?imp=__AUCTION_IMP_ID__&ts=__TS__&downx=__DOWN_X__"]
    }
  ]
}
```

> 价格单位：1 表示 0.0000001 元，上例 128000000 代表 12.8 元。

---

## 6\. 价格加密

*   懋诚ADX 会根据广告位配置的 `priceMacro` 将 DSP 返回的 `basePrice` 加密后写入 `nurl`/`tracking` 等链接；
*   默认使用 AES + URL-safe Base64，与 Google AdX 价格加密流程兼容，DSP 可参照示例自行解密；
*   若需私有加密算法，可联系技术支持提供密钥及样例。

---

## 7\. 监测与宏定义

### 7.1 常见监测事件

| 事件 | 场景说明 |
| --- | --- |
| `WIN` | 竞价胜出（即时回调） |
| `IMP` | 广告曝光 |
| `CLICK` | 广告点击 |
| `VIDEO_START` / `VIDEO_END` | 视频播放开始 / 结束 |
| `VIDEO_CLICK` | 视频互动点击 |
| `VIDEO_ONE_QUARTER` / `VIDEO_HALF` / `VIDEO_THREE_QUARTER` | 25% / 50% / 75% 进度 |
| `VIDEO_MUTE` / `VIDEO_UNMUTE` | 视频静音 / 取消静音 |
| `VIDEO_PAUSE` / `VIDEO_REPLAY` | 视频暂停 / 继续播放 |
| `DP_SUCC` / `DP_FAIL` | DeepLink 唤起成功 / 失败 |
| `DOWN_START` / `DOWN_END` | 应用下载开始 / 完成 |
| `INSTALL_START` / `INSTALL_END` | 应用安装开始 / 完成 |
| `CLOSE` | 广告关闭 |

### 7.2 宏占位符

| 宏 | 含义 |
| --- | --- |
| `__AUCTION_ID__` | BidRequest.id |
| `__AUCTION_IMP_ID__` | 当前曝光位 ID |
| `__AUCTION_PRICE__` | 胜出价（分） |
| `__DSP_PRICE__` | DSP 出价（加密后） |
| `__TS__` / `__TS_S__` | 时间戳（毫秒 / 秒） |
| `__WIDTH__` / `__HEIGHT__` | 实际展示宽高 |
| `__DOWN_X__` / `__DOWN_Y__` / `__UP_X__` / `__UP_Y__` | 相对坐标 |
| `__PNT_DOWN_X__` / `__PNT_DOWN_Y__` / `__PNT_UP_X__` / `__PNT_UP_Y__` | 屏幕绝对坐标 |
| `__LATITUDE__` / `__LONGITUDE__` | 经纬度 |
| `__SLD__` | 交互类型（点击、摇一摇等） |

> 如需额外宏请提供列表，经确认后可以扩展。

---

## 8\. 异常处理与对账

*   DSP 返回空体、解析失败或超时视为未填充；
*   当 `basePrice < bidfloor + rofit` 时，系统会认为出价不足并触发 `lurl`（如配置）；
*   建议 DSP 胜出回调返回 HTTP 200，其它状态会被记录并可配置重试（默认 3 次，间隔 100 ms）；
*   建议双方建立日报/周报机制，对比曝光、点击、消耗及转化等指标，误差控制在 5% 以内。

---