package com.omni.scaffolding.modules.analytics.dto.track;

import lombok.Data;

import java.time.Instant;
import java.util.Map;

/**
 * 标准化后的埋点事件（入 Kafka / ES / 热指标）。
 */
@Data
public class AnalyticsNormalizedEvent {

    /**
     * 客户端事件 ID。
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
     * 开放 API 客户端 ID。
     */
    private Long clientId;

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
     * 设备型号。
     */
    private String deviceModel;

    /**
     * 设备品牌。
     */
    private String deviceBrand;

    /**
     * 应用版本号。
     */
    private String appVersion;

    /**
     * 平台。
     */
    private String platform;

    /**
     * 客户端 IP。
     */
    private String ip;

    /**
     * User-Agent。
     */
    private String ua;

    /**
     * 自定义属性。
     */
    private Map<String, Object> props;
}
