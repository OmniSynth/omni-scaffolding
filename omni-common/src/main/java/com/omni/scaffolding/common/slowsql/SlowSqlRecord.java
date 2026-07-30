package com.omni.scaffolding.common.slowsql;

/**
 * 慢 SQL 记录（采集侧组装，持久化侧消费）。
 *
 * @param sqlText     SQL 文本（可能已截断）
 * @param costMs      执行耗时（毫秒）
 * @param datasource  动态数据源键，如 master / slave
 * @param traceId     链路追踪 ID，可空
 * @param requestUri  触发请求 URI，可空
 * @param username    当前用户名，可空
 */
public record SlowSqlRecord(
        String sqlText,
        long costMs,
        String datasource,
        String traceId,
        String requestUri,
        String username
) {
}
