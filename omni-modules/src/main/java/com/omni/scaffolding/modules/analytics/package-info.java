/**
 * 埋点数据统计业务域。
 *
 * <ul>
 *   <li>管理端：应用 / 环境 / 事件与维度字典 / 报表（JWT + 权限码）</li>
 *   <li>开放端：{@code /api/open/analytics/track} 由开放 API Key 鉴权上报</li>
 *   <li>管道：Kafka 异步消费 → Redis 热指标 + ES 明细 + MySQL 预聚合</li>
 * </ul>
 */
package com.omni.scaffolding.modules.analytics;
