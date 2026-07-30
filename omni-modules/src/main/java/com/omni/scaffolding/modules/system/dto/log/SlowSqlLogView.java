package com.omni.scaffolding.modules.system.dto.log;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.Instant;

/**
 * 慢 SQL 日志读模型。
 */
@Data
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
}
