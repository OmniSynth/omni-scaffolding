package com.omni.scaffolding.infra.slowsql;

import com.alibaba.druid.filter.FilterEventAdapter;
import com.alibaba.druid.proxy.jdbc.ResultSetProxy;
import com.alibaba.druid.proxy.jdbc.StatementProxy;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.omni.scaffolding.common.persistence.DataSourceKeys;
import com.omni.scaffolding.common.slowsql.SlowSqlPersist;
import com.omni.scaffolding.common.slowsql.SlowSqlRecord;
import com.omni.scaffolding.common.trace.TraceContext;
import com.omni.scaffolding.config.SlowSqlProperties;
import com.omni.scaffolding.security.SecurityUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Druid 慢 SQL 采集 Filter：超阈值时调用 {@link SlowSqlPersist} 入库。
 *
 * <p>Bean 名须与 {@code spring.datasource.dynamic.druid.proxy-filters} 一致。
 */
@Slf4j
@Component("slowSqlDruidFilter")
@RequiredArgsConstructor
public class SlowSqlDruidFilter extends FilterEventAdapter {

    private static final String TABLE_GUARD = "sys_slow_sql_log";
    private static final ThreadLocal<Boolean> REENTRANT = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private final SlowSqlProperties properties;
    private final ObjectProvider<SlowSqlPersist> persistProvider;

    @Override
    protected void statementExecuteAfter(StatementProxy statement, String sql, boolean firstResult) {
        recordIfSlow(statement, sql);
    }

    @Override
    protected void statementExecuteQueryAfter(StatementProxy statement, String sql, ResultSetProxy resultSet) {
        recordIfSlow(statement, sql);
    }

    @Override
    protected void statementExecuteUpdateAfter(StatementProxy statement, String sql, int updateCount) {
        recordIfSlow(statement, sql);
    }

    @Override
    protected void statementExecuteBatchAfter(StatementProxy statement, int[] result) {
        String sql = statement.getLastExecuteSql();
        if (sql == null || sql.isBlank()) {
            sql = statement.getBatchSql();
        }
        recordIfSlow(statement, sql);
    }

    private void recordIfSlow(StatementProxy statement, String sql) {
        if (!properties.isEnabled()) {
            return;
        }
        if (Boolean.TRUE.equals(REENTRANT.get())) {
            return;
        }
        if (sql == null || sql.isBlank()) {
            return;
        }
        if (sql.toLowerCase().contains(TABLE_GUARD)) {
            return;
        }
        long costMs = statement.getLastExecuteTimeNano() / 1_000_000L;
        if (costMs < properties.getThresholdMillis()) {
            return;
        }
        SlowSqlPersist persist = persistProvider.getIfAvailable();
        if (persist == null) {
            return;
        }

        String truncated = truncate(sql, properties.getMaxSqlLength());
        String ds = DynamicDataSourceContextHolder.peek();
        if (ds == null || ds.isBlank()) {
            ds = DataSourceKeys.MASTER;
        }
        SlowSqlRecord record = new SlowSqlRecord(
                truncated,
                costMs,
                ds,
                TraceContext.getTraceId(),
                currentRequestUri(),
                SecurityUtils.getUsername());
        REENTRANT.set(Boolean.TRUE);
        try {
            persist.record(record);
        } catch (Exception ex) {
            log.warn("slow sql persist failed: {}", ex.getMessage());
        } finally {
            REENTRANT.remove();
        }
    }

    private static String truncate(String sql, int max) {
        if (max <= 0 || sql.length() <= max) {
            return sql;
        }
        return sql.substring(0, max);
    }

    private static String currentRequestUri() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            return null;
        }
        HttpServletRequest request = attrs.getRequest();
        return request == null ? null : request.getRequestURI();
    }
}
