package com.omni.scaffolding.modules.analytics.es;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.Instant;
import java.util.Map;

/**
 * 埋点明细 ES 文档（动态索引名，不使用固定 {@code @Document}）。
 *
 * <p>索引名由 {@link AnalyticsEsBulkWriter#indexName} 按环境与日期生成。
 */
@Getter
@Setter
public class AnalyticsEventDocument {

    /**
     * 文档 ID（{@code envId_eventId}）。
     */
    @Id
    private String id;

    /**
     * 客户端事件 ID。
     */
    @Field(type = FieldType.Keyword)
    private String eventId;

    /**
     * 事件名。
     */
    @Field(type = FieldType.Keyword)
    private String eventName;

    /**
     * 事件发生时间。
     */
    @Field(type = FieldType.Date)
    private Instant eventTime;

    /**
     * 服务端入库时间。
     */
    @Field(type = FieldType.Date)
    private Instant ingestTime;

    /**
     * 应用 ID。
     */
    @Field(type = FieldType.Long)
    private Long appId;

    /**
     * 环境 ID。
     */
    @Field(type = FieldType.Long)
    private Long envId;

    /**
     * 开放 API 客户端 ID。
     */
    @Field(type = FieldType.Long)
    private Long clientId;

    /**
     * 登录用户 ID。
     */
    @Field(type = FieldType.Keyword)
    private String userId;

    /**
     * 匿名用户标识。
     */
    @Field(type = FieldType.Keyword)
    private String anonymousId;

    /**
     * 会话 ID。
     */
    @Field(type = FieldType.Keyword)
    private String sessionId;

    /**
     * 渠道来源。
     */
    @Field(type = FieldType.Keyword)
    private String channel;

    /**
     * 操作系统。
     */
    @Field(type = FieldType.Keyword)
    private String os;

    /**
     * 设备型号。
     */
    @Field(type = FieldType.Keyword)
    private String deviceModel;

    /**
     * 设备品牌。
     */
    @Field(type = FieldType.Keyword)
    private String deviceBrand;

    /**
     * 应用版本号。
     */
    @Field(type = FieldType.Keyword)
    private String appVersion;

    /**
     * 平台。
     */
    @Field(type = FieldType.Keyword)
    private String platform;

    /**
     * 客户端 IP。
     */
    @Field(type = FieldType.Keyword)
    private String ip;

    /**
     * User-Agent。
     */
    @Field(type = FieldType.Text)
    private String ua;

    /**
     * 自定义属性。
     */
    @Field(type = FieldType.Object, enabled = true)
    private Map<String, Object> props;
}
