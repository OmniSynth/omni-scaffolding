package com.omni.scaffolding.modules.analytics.dto.track;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Map;

/**
 * 单条埋点事件上报项。
 */
@Data
public class AnalyticsTrackEventRequest {

    /**
     * 客户端事件 ID（幂等键，环境内唯一）。
     */
    @NotBlank(message = "eventId 不能为空")
    @Size(max = 64)
    private String eventId;

    /**
     * 事件名。
     */
    @NotBlank(message = "eventName 不能为空")
    @Size(max = 128)
    private String eventName;

    /**
     * 事件发生时间（毫秒时间戳）；空则取服务端时间。
     */
    private Long eventTime;

    /**
     * 登录用户 ID。
     */
    @Size(max = 128)
    private String userId;

    /**
     * 匿名用户标识。
     */
    @Size(max = 128)
    private String anonymousId;

    /**
     * 会话 ID。
     */
    @Size(max = 128)
    private String sessionId;

    /**
     * 渠道来源。
     */
    @Size(max = 128)
    private String channel;

    /**
     * 设备信息。
     */
    private DeviceInfo device;

    /**
     * 应用信息。
     */
    private AppInfo app;

    /**
     * 自定义属性（受控维度从此提取）。
     */
    private Map<String, Object> props;

    /**
     * 请求上下文（IP、UA 等）。
     */
    private ContextInfo context;

    /**
     * 设备信息。
     */
    @Data
    public static class DeviceInfo {

        /**
         * 操作系统。
         */
        private String os;

        /**
         * 设备型号。
         */
        private String model;

        /**
         * 设备品牌。
         */
        private String brand;
    }

    /**
     * 应用信息。
     */
    @Data
    public static class AppInfo {

        /**
         * 应用版本号。
         */
        private String version;

        /**
         * 平台（如 iOS、Android、Web）。
         */
        private String platform;
    }

    /**
     * 请求上下文。
     */
    @Data
    public static class ContextInfo {

        /**
         * 客户端 IP。
         */
        private String ip;

        /**
         * User-Agent。
         */
        private String ua;
    }
}
