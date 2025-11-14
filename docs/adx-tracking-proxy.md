## Tracking Proxy 设计说明

### 背景

*   DSP 返回的监测链接会直接暴露预算来源与落地域名。
*   监测链接可能在竞价后被缓存很久，存在被篡改和重放的风险。
*   需要支持 ADX 侧统一统计、风控以及密钥轮换。

### 方案概述

**Token 化**

*   MicroEngine 适配器不再直接返回 DSP 链接，而是生成 `https://adx.ycfog.com:8082/trk/proxy?token=...`。
*   `token` 使用 AES-GCM 加密，负载中包含：请求 ID、imp ID、bid ID、事件类型、序号、DSP 原始 URL、时间戳。

**配置项** (`application-dev.yml`)

*   `secret`：Base64 编码的密钥，支持 16/24/32 字节。
*   `ttl-seconds`：token 有效期，默认 2 小时。
*   建议按日或按周轮换密钥，轮换时同时保留旧密钥以确保平滑过渡。

**代理端点** (`GET /trk/proxy`)

*   解密 token、校验 TTL，失败时返回 `410 Gone`。
*   校验通过则 302 重定向到 DSP 原始 URL（宏保持原样，延续原先逻辑）。
*   未来可在此处追加风控、频控、日志打点等。

**扩展要点**

*   代理链接仍追加到媒体原有的监测数组中，兼容现有 `ReportUrl` 统计。
*   若需要脱离 Redis 的 token 存储，可直接使用该方案（所有信息均在 token 中，无状态）。
*   为避免过期重放，建议媒体端尽量在实时曝光后立即触发监测。

### 连带影响

*   `MicroEngineAdapter` 内部的 tracking URL 已全部改写为代理地址。
*   新增 `TrackingTokenService` 负责 token 编解码。
*   新增 `TrackingProxyController` 对外暴露代理 API。
*   单元测试：`TrackingTokenServiceTest` 验证加解密与过期逻辑。

如需在其他 DSP 复用该逻辑，只需调用 `TrackingTokenService.buildProxyUrls` 即可。\*\*\* End Patch

```
adx:
  tracking-proxy:
    base-url: http://adx.ycfog.com:8082/trk/proxy
   secret: UHJveHlTZWNyZXRLZXkwMQ==
    ttl-seconds: 7200
    fallback-url: http://adx.ycfog.com:8082/trk/error
```