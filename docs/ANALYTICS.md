# 数据统计使用说明

本文说明如何在 Omni Scaffolding 中启用埋点统计、配置第三方接入，以及在管理端查看报表与明细。

---

## 1. 功能概览

| 能力 | 说明 |
|------|------|
| 多系统隔离 | **应用** → **环境**（如 `dev` / `prod`）；数据按环境隔离 |
| 第三方上报 | 开放 API `POST /api/open/analytics/track`，`X-Api-Key` 鉴权 |
| 实时/近实时指标 | 当日 PV、近似 UV（Redis）；趋势与 TopN 走预聚合表 |
| 行为明细 | Elasticsearch 检索用户行为流（需开启 ES） |
| 管理端菜单 | 侧栏「数据统计」：应用管理 / 数据报表 / 事件明细 |

数据流（简要）：

```text
第三方 SDK/服务 → 开放 API（202 受理）→ Kafka → 写 Redis 热指标 + ES 明细
                                              → 定时刷 MySQL 小时/日预聚合
管理端报表 ← MySQL / Redis；明细 ← ES
```

---

## 2. 启用前准备

### 2.1 中间件开关

**上报与事件明细**要求同时开启 Kafka 与 Elasticsearch：

```bash
OMNI_KAFKA_ENABLED=true
OMNI_ELASTICSEARCH_ENABLED=true
```

可选配置：

| 环境变量 | 默认值 | 说明 |
|----------|--------|------|
| `OMNI_KAFKA_ANALYTICS_TOPIC` | `omni.analytics.events` | 埋点 Topic |
| `OMNI_KAFKA_ANALYTICS_DLQ_TOPIC` | `omni.analytics.events.dlq` | 死信 Topic |
| `OMNI_KAFKA_ANALYTICS_PARTITIONS` | `12` | 自动建 Topic 分区数 |
| `OMNI_ELASTICSEARCH_ANALYTICS_PREFIX` | `analytics-events` | 明细索引前缀 |

说明：

- **应用 / 环境 / 字典** 的增删改查：不依赖 Kafka/ES，开库即可用。
- **数据报表**：读 MySQL 预聚合 + 当日 Redis；管道未开时只能看到历史刷盘数据或空。
- **事件明细**：必须 `OMNI_ELASTICSEARCH_ENABLED=true`。

本地可用 Compose 的 kafka / elasticsearch profile 启动中间件（见项目 `docker-compose.yml`）。

### 2.2 数据库迁移

确保已执行埋点相关 Flyway（`V6` 及后续修补脚本）。重启后端后 Flyway 会自动迁移；若曾手动执行过旧脚本，按报错处理 checksum / 跑 `V7`、`V8` 即可。

### 2.3 菜单与权限

迁移会写入「数据统计」菜单，并授权给 `ADMIN` 角色。其它角色需在「角色管理」中勾选对应权限：

| 权限码 | 用途 |
|--------|------|
| `analytics:app:list` / `query` / `add` / `edit` / `remove` | 应用、环境、字典、Key 绑定 |
| `analytics:report:list` / `query` | 数据报表 |
| `analytics:event:list` / `query` | 事件明细 |

登录后若看不到菜单：重新登录以刷新权限缓存，或确认当前角色已授权。

---

## 3. 管理端操作（推荐顺序）

### 3.1 创建应用

路径：**数据统计 → 应用管理**

1. 点击「新增」，填写应用编码（全局唯一）、名称、状态。
2. 编码创建后尽量不要改业务含义；停用后可通过状态关闭。

一个「应用」对应一个第三方业务系统（如 App A、小程序 B）。

### 3.2 创建环境

在应用列表点击「环境」：

1. 填写环境编码（如 `dev` / `staging` / `prod`）与名称。
2. 创建成功后会自动登记默认**受控维度**：`channel`、`os`、`platform`、`appVersion`。
3. **环境编码创建后不可改**（避免历史数据键漂移）；可改名称/状态。

**重要**：`dev` 与 `prod` 数据完全隔离，查询时必须选对环境。

### 3.3 配置开放客户端并绑定

上报不走管理端 JWT，走开放 API Key：

1. 打开 **开放管理 → 客户端管理**，新建客户端（按需配置 IP 白名单、QPS、日限额）。
2. 创建时会一次性返回 `apiKey`（`oak_...`），请妥善保存。
3. 在 **开放管理 → 接口目录** 中确认存在端点：  
   `POST /api/open/analytics/track`（编码一般为 `open.analytics.track`）。
4. 编辑该客户端，**勾选绑定**上述埋点上报端点。
5. 回到 **数据统计 → 应用管理 → 环境**，选中目标环境，选择该开放客户端并「绑定」。

约束：

- **一个开放客户端只能绑定一个埋点环境**。
- 上报时由 Key 反查环境，调用方**不能伪造** `appId` / `envId`。

### 3.4 事件字典与受控维度（可选但建议）

在环境详情抽屉中：

| 配置 | 作用 |
|------|------|
| 事件字典 | 登记业务事件名与显示名（如 `page_view` → 页面浏览），便于运营识别 |
| 受控维度 | 仅登记过且启用的维度会进入预聚合与「维度 TopN」 |

自定义属性可放在上报的 `props` 中：会进 ES 明细，**默认不参与全量预聚合**（防止高基数撑爆聚合表）。若要对某字段做 TopN，请把它设计为受控维度并在上报顶层字段中带上（见下文字段说明）。

### 3.5 查看数据报表

路径：**数据统计 → 数据报表**

1. 选择应用、环境、事件名（如 `page_view`）。
2. 可选日期范围、维度键（如 `channel`）。
3. 点击「查询」：

| 区块 | 含义 |
|------|------|
| PV | 事件次数 |
| UV（约） | 独立用户近似值（HyperLogLog，非精确去重） |
| 趋势 | 按日（或后端支持的小时粒度）序列 |
| 维度 TopN | 按受控维度拆解的 PV/UV 排行 |

查询会强制带 `envId`；跨环境不会混算。

### 3.6 查看事件明细

路径：**数据统计 → 事件明细**

1. 选择应用、环境；可按 `userId`、事件名、日期筛选。
2. 明细依赖 Elasticsearch；未开启 ES 时接口会提示开启开关。
3. 明细默认限制时间窗（最长约 31 天），避免大范围扫索引。

---

## 4. 第三方上报接口

### 4.1 基本约定

| 项 | 值 |
|----|-----|
| URL | `{baseUrl}/api/open/analytics/track` |
| Method | `POST` |
| Header | `X-Api-Key: {创建客户端时返回的 apiKey}` |
| Content-Type | `application/json` |
| 成功状态码 | **202 Accepted**（表示已受理入队，不是已同步写完 ES） |
| 批量上限 | 单次最多 **100** 条 |

### 4.2 请求体示例

```json
{
  "events": [
    {
      "eventId": "550e8400-e29b-41d4-a716-446655440000",
      "eventName": "page_view",
      "eventTime": 1721952000000,
      "userId": "u_123",
      "anonymousId": "a_xxx",
      "sessionId": "s_xxx",
      "channel": "douyin",
      "device": {
        "os": "android",
        "model": "Pixel",
        "brand": "google"
      },
      "app": {
        "version": "1.2.0",
        "platform": "app"
      },
      "props": {
        "page": "/home",
        "skuId": "99"
      },
      "context": {
        "ip": "1.2.3.4",
        "ua": "Mozilla/5.0 ..."
      }
    }
  ]
}
```

### 4.3 字段说明

| 字段 | 必填 | 说明 |
|------|------|------|
| `eventId` | 是 | 客户端生成的唯一 ID；同环境 48h 内重复上报会记入 `skipped`（幂等） |
| `eventName` | 是 | 事件名，如 `page_view`、`click_buy` |
| `eventTime` | 否 | 毫秒时间戳；不传则用服务端受理时间 |
| `userId` / `anonymousId` | 二选一 | 至少填一个，用于 UV 与用户明细 |
| `sessionId` | 否 | 会话 ID（二期漏斗/会话分析预留） |
| `channel` | 否 | 渠道；默认受控维度 |
| `device.os` | 否 | 操作系统；默认受控维度 `os` |
| `app.platform` | 否 | 平台；默认受控维度 `platform` |
| `app.version` | 否 | 版本；默认受控维度 `appVersion` |
| `props` | 否 | 自定义 JSON；进明细，不默认全量预聚合 |
| `context.ip` / `ua` | 否 | 上下文，便于排查 |

系统自动注入（调用方无需也不能指定）：`envId`、`appId`、`clientId`、`ingestTime`。

### 4.4 响应示例

```json
{
  "code": 0,
  "message": "成功",
  "data": {
    "envId": 1234567890,
    "appId": 9876543210,
    "accepted": 1,
    "skipped": 0
  },
  "traceId": "..."
}
```

| 字段 | 说明 |
|------|------|
| `accepted` | 本次新受理条数（已入 Kafka） |
| `skipped` | 幂等去重跳过条数 |

### 4.5 curl 示例

```bash
curl -X POST 'http://localhost:8080/api/open/analytics/track' \
  -H 'X-Api-Key: oak_你的密钥' \
  -H 'Content-Type: application/json' \
  -d '{
    "events": [{
      "eventId": "demo-001",
      "eventName": "page_view",
      "userId": "u_demo",
      "channel": "organic",
      "device": { "os": "ios" },
      "app": { "version": "1.0.0", "platform": "app" },
      "props": { "page": "/home" }
    }]
  }'
```

期望：HTTP **202**，`data.accepted >= 1`。

### 4.6 接入建议

1. **批量上报**：客户端攒批（≤100）再发，降低 QPS 与网络开销。
2. **稳定 eventId**：用 UUID；重试时复用同一 `eventId`，避免重复计 PV。
3. **身份字段**：登录态带 `userId`；未登录带 `anonymousId`。
4. **受控维度**：需要报表拆解的字段走顶层约定字段；长尾属性放 `props`。
5. **限流**：遵守开放客户端的 QPS / 日限额；被拒时退避重试。

---

## 5. 常见问题

| 现象 | 可能原因 | 处理 |
|------|----------|------|
| 上报提示管道未开启 | 未开 Kafka/ES | 设置两个 `OMNI_*_ENABLED=true` 并重启 |
| 上报 401/403 | Key 错误、未绑端点、未绑环境、IP 不在白名单 | 检查开放客户端与环境绑定 |
| 上报 429 | 触发 QPS/日限 | 调大限额或降速/批量 |
| 报表一直为 0 | 未消费、环境选错、事件名不一致 | 查 Kafka/消费日志；确认 env 与 `eventName` |
| 明细查不了 | ES 未开或索引未建 | 开启 ES；先有成功上报再查 |
| 管理端菜单白屏 | 前端未注册路由 | 使用含 `/analytics/*` 路由的前端版本并硬刷新 |
| UV 与业务对不上 | 一期为近似 UV | 界面「约」为设计如此；精确 UV 属二期能力 |
| 侧栏无「数据统计」 | 未迁移或无权限 | 确认 Flyway V6+、角色权限，重新登录 |

排障时可带上响应里的 `traceId` 对照后端日志。

---

## 6. 容量与运维提示（简）

- 报表走预聚合，不要对海量明细做任意维度即时 group-by。
- ES 索引按日切分：`analytics-events-{envId}-{yyyy.MM.dd}`（Asia/Shanghai）；建议配置 ILM（如热 7 天 / 温 30 天）。
- 高峰写入依赖 Kafka 分区与多实例消费；脚手架单体在日亿级内、维度可控时可支撑，更高量级见二期 OLAP 方案。

一期常见验收口径：峰值约 3k～5k EPS 可消化、近 7 日趋势/Top 渠道秒级、不同环境数据互不可见。

---

## 7. 相关入口速查

| 入口 | 路径 |
|------|------|
| 应用 / 环境 / 字典 | 管理端 → 数据统计 → 应用管理 |
| 报表 | 管理端 → 数据统计 → 数据报表 |
| 明细 | 管理端 → 数据统计 → 事件明细 |
| 开放 Key / 端点 | 管理端 → 开放管理 |
| 上报 API | `POST /api/open/analytics/track` |
| 开发规范 | 仓库根目录 [AGENTS.md](../AGENTS.md) |
