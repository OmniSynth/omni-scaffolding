package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 慢 SQL 日志实体（追加写，物理删除）。
 */
@Entity
@Table(name = "sys_slow_sql_log")
public class SysSlowSqlLog {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * SQL 文本（可能截断）。
     */
    @Lob
    @Column(name = "sql_text", nullable = false, columnDefinition = "TEXT")
    private String sqlText;
    /**
     * 执行耗时（毫秒）。
     */
    @Column(name = "cost_ms", nullable = false)
    private Long costMs;
    /**
     * 动态数据源键：master / slave。
     */
    @Column(length = 32)
    private String datasource;
    /**
     * 链路追踪 ID。
     */
    @Column(name = "trace_id", length = 64)
    private String traceId;
    /**
     * 触发请求 URI。
     */
    @Column(name = "request_uri", length = 255)
    private String requestUri;
    /**
     * 当时登录用户名。
     */
    @Column(length = 64)
    private String username;
    /**
     * 记录时间。
     */
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * SQL 文本（可能截断）。
     */
    public String getSqlText() {
        return this.sqlText;
    }

    /**
     * 执行耗时（毫秒）。
     */
    public Long getCostMs() {
        return this.costMs;
    }

    /**
     * 动态数据源键：master / slave。
     */
    public String getDatasource() {
        return this.datasource;
    }

    /**
     * 链路追踪 ID。
     */
    public String getTraceId() {
        return this.traceId;
    }

    /**
     * 触发请求 URI。
     */
    public String getRequestUri() {
        return this.requestUri;
    }

    /**
     * 当时登录用户名。
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * 记录时间。
     */
    public Instant getCreatedAt() {
        return this.createdAt;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * SQL 文本（可能截断）。
     */
    public void setSqlText(final String sqlText) {
        this.sqlText = sqlText;
    }

    /**
     * 执行耗时（毫秒）。
     */
    public void setCostMs(final Long costMs) {
        this.costMs = costMs;
    }

    /**
     * 动态数据源键：master / slave。
     */
    public void setDatasource(final String datasource) {
        this.datasource = datasource;
    }

    /**
     * 链路追踪 ID。
     */
    public void setTraceId(final String traceId) {
        this.traceId = traceId;
    }

    /**
     * 触发请求 URI。
     */
    public void setRequestUri(final String requestUri) {
        this.requestUri = requestUri;
    }

    /**
     * 当时登录用户名。
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * 记录时间。
     */
    public void setCreatedAt(final Instant createdAt) {
        this.createdAt = createdAt;
    }
}
