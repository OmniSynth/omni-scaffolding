package com.omni.scaffolding.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 慢 SQL 采集配置（{@code omni.slow-sql.*}）。
 */
@Component
@ConfigurationProperties(prefix = "omni.slow-sql")
public class SlowSqlProperties {
    /**
     * 是否启用入库采集。
     */
    private boolean enabled = true;
    /**
     * 慢 SQL 阈值（毫秒）。
     */
    private long thresholdMillis = 2000L;
    /**
     * 是否同步打开 Druid StatFilter 的文件慢 SQL 日志。
     */
    private boolean logToFile = true;
    /**
     * 入库 SQL 文本最大长度。
     */
    private int maxSqlLength = 4000;

    /**
     * 是否启用入库采集。
     */
    public boolean isEnabled() {
        return this.enabled;
    }

    /**
     * 慢 SQL 阈值（毫秒）。
     */
    public long getThresholdMillis() {
        return this.thresholdMillis;
    }

    /**
     * 是否同步打开 Druid StatFilter 的文件慢 SQL 日志。
     */
    public boolean isLogToFile() {
        return this.logToFile;
    }

    /**
     * 入库 SQL 文本最大长度。
     */
    public int getMaxSqlLength() {
        return this.maxSqlLength;
    }

    /**
     * 是否启用入库采集。
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 慢 SQL 阈值（毫秒）。
     */
    public void setThresholdMillis(final long thresholdMillis) {
        this.thresholdMillis = thresholdMillis;
    }

    /**
     * 是否同步打开 Druid StatFilter 的文件慢 SQL 日志。
     */
    public void setLogToFile(final boolean logToFile) {
        this.logToFile = logToFile;
    }

    /**
     * 入库 SQL 文本最大长度。
     */
    public void setMaxSqlLength(final int maxSqlLength) {
        this.maxSqlLength = maxSqlLength;
    }
}
