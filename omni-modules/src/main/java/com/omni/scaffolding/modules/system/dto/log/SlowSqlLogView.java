package com.omni.scaffolding.modules.system.dto.log;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;

/**
 * 慢 SQL 日志读模型。
 */
public class SlowSqlLogView {
    /**
     * 主键。
     */
    private Long id;
    /**
     * SQL 文本。
     */
    private String sqlText;
    /**
     * 执行耗时（毫秒）。
     */
    private Long costMs;
    /**
     * 数据源键。
     */
    private String datasource;
    /**
     * 链路追踪 ID。
     */
    private String traceId;
    /**
     * 触发请求 URI。
     */
    private String requestUri;
    /**
     * 当时登录用户名。
     */
    private String username;
    /**
     * 记录时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Instant createdAt;

    /** 无参构造，供反序列化使用。 */
    public SlowSqlLogView() {
    }

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * SQL 文本。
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
     * 数据源键。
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
     * SQL 文本。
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
     * 数据源键。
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    public void setCreatedAt(final Instant createdAt) {
        this.createdAt = createdAt;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof SlowSqlLogView)) return false;
        final SlowSqlLogView other = (SlowSqlLogView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$costMs = this.getCostMs();
        final java.lang.Object other$costMs = other.getCostMs();
        if (this$costMs == null ? other$costMs != null : !this$costMs.equals(other$costMs)) return false;
        final java.lang.Object this$sqlText = this.getSqlText();
        final java.lang.Object other$sqlText = other.getSqlText();
        if (this$sqlText == null ? other$sqlText != null : !this$sqlText.equals(other$sqlText)) return false;
        final java.lang.Object this$datasource = this.getDatasource();
        final java.lang.Object other$datasource = other.getDatasource();
        if (this$datasource == null ? other$datasource != null : !this$datasource.equals(other$datasource)) return false;
        final java.lang.Object this$traceId = this.getTraceId();
        final java.lang.Object other$traceId = other.getTraceId();
        if (this$traceId == null ? other$traceId != null : !this$traceId.equals(other$traceId)) return false;
        final java.lang.Object this$requestUri = this.getRequestUri();
        final java.lang.Object other$requestUri = other.getRequestUri();
        if (this$requestUri == null ? other$requestUri != null : !this$requestUri.equals(other$requestUri)) return false;
        final java.lang.Object this$username = this.getUsername();
        final java.lang.Object other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
        final java.lang.Object this$createdAt = this.getCreatedAt();
        final java.lang.Object other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !this$createdAt.equals(other$createdAt)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof SlowSqlLogView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $costMs = this.getCostMs();
        result = result * PRIME + ($costMs == null ? 43 : $costMs.hashCode());
        final java.lang.Object $sqlText = this.getSqlText();
        result = result * PRIME + ($sqlText == null ? 43 : $sqlText.hashCode());
        final java.lang.Object $datasource = this.getDatasource();
        result = result * PRIME + ($datasource == null ? 43 : $datasource.hashCode());
        final java.lang.Object $traceId = this.getTraceId();
        result = result * PRIME + ($traceId == null ? 43 : $traceId.hashCode());
        final java.lang.Object $requestUri = this.getRequestUri();
        result = result * PRIME + ($requestUri == null ? 43 : $requestUri.hashCode());
        final java.lang.Object $username = this.getUsername();
        result = result * PRIME + ($username == null ? 43 : $username.hashCode());
        final java.lang.Object $createdAt = this.getCreatedAt();
        result = result * PRIME + ($createdAt == null ? 43 : $createdAt.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "SlowSqlLogView(id=" + this.getId() + ", sqlText=" + this.getSqlText() + ", costMs=" + this.getCostMs() + ", datasource=" + this.getDatasource() + ", traceId=" + this.getTraceId() + ", requestUri=" + this.getRequestUri() + ", username=" + this.getUsername() + ", createdAt=" + this.getCreatedAt() + ")";
    }
}
