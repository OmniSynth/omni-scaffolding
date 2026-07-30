package com.omni.scaffolding.modules.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

/**
 * 慢 SQL 日志实体（追加写，物理删除）。
 */
@Getter
@Setter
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
}
