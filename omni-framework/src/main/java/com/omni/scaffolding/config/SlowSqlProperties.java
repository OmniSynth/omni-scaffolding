package com.omni.scaffolding.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 慢 SQL 采集配置（{@code omni.slow-sql.*}）。
 */
@Getter
@Setter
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
}
