package com.omni.scaffolding.modules.analytics.dto.event;

import lombok.Data;

import java.time.Instant;
import java.util.Map;

/**
 * ES 事件明细读模型。
 */
@Data
public class AnalyticsEventDetailView {

    /**
     * 客户端事件 ID（幂等键）。
     */
    private String eventId;

    /**
     * 事件名。
     */
    private String eventName;

    /**
     * 事件发生时间。
     */
    private Instant eventTime;

    /**
     * 服务端入库时间。
     */
    private Instant ingestTime;

    /**
     * 应用 ID。
     */
    private Long appId;

    /**
     * 环境 ID。
     */
    private Long envId;

    /**
     * 登录用户 ID。
     */
    private String userId;

    /**
     * 匿名用户标识。
     */
    private String anonymousId;

    /**
     * 会话 ID。
     */
    private String sessionId;

    /**
     * 渠道来源。
     */
    private String channel;

    /**
     * 操作系统。
     */
    private String os;

    /**
     * 平台（如 iOS、Android、Web）。
     */
    private String platform;

    /**
     * 应用版本号。
     */
    private String appVersion;

    /**
     * 自定义属性（含受控维度）。
     */
    private Map<String, Object> props;
}
