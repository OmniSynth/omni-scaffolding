package com.omni.scaffolding.modules.open.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * 开放 API 客户端实体（JPA 写模型）。
 *
 * <p>对应表 {@code open_api_client}。首期用 {@code api_key_hash} 做 {@code X-Api-Key} 校验；
 * {@code access_key}/{@code secret_hash} 预留给二期 HMAC 签名。
 * IP 白名单、接口绑定分别在 {@code open_api_client_ip}、{@code open_api_client_endpoint}。
 */
@Entity
@Table(name = "open_api_client")
public class OpenApiClient extends BaseAuditableEntity {
    /**
     * 主键。
     */
    @Id
    private Long id;
    /**
     * 客户端名称（第三方标识）。
     */
    @Column(nullable = false, length = 128)
    private String name;
    /**
     * API Key 的 SHA-256；明文仅创建/重置时返回一次。
     */
    @Column(name = "api_key_hash", nullable = false, length = 64)
    private String apiKeyHash;
    /**
     * 公开 AccessKey（可展示）；二期签名场景下作为 appId。
     */
    @Column(name = "access_key", nullable = false, length = 64)
    private String accessKey;
    /**
     * AccessSecret 的 SHA-256；二期签名用，首期仅落库。
     */
    @Column(name = "secret_hash", length = 64)
    private String secretHash;
    /**
     * 日调用上限；{@code null} 或 ≤0 表示不限制。
     */
    @Column(name = "daily_limit")
    private Integer dailyLimit;
    /**
     * 每秒请求上限（QPS）；{@code null} 或 ≤0 表示不限制。
     */
    @Column(name = "qps_limit")
    private Integer qpsLimit;
    /**
     * 过期时间；空表示不过期。
     */
    @Column(name = "expire_at")
    private Instant expireAt;
    /**
     * 备注说明。
     */
    @Column(length = 255)
    private String remark;
    /**
     * 是否启用。
     */
    @Column(nullable = false)
    private Boolean status = true;
    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;

    /**
     * 主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 客户端名称（第三方标识）。
     */
    public String getName() {
        return this.name;
    }

    /**
     * API Key 的 SHA-256；明文仅创建/重置时返回一次。
     */
    public String getApiKeyHash() {
        return this.apiKeyHash;
    }

    /**
     * 公开 AccessKey（可展示）；二期签名场景下作为 appId。
     */
    public String getAccessKey() {
        return this.accessKey;
    }

    /**
     * AccessSecret 的 SHA-256；二期签名用，首期仅落库。
     */
    public String getSecretHash() {
        return this.secretHash;
    }

    /**
     * 日调用上限；{@code null} 或 ≤0 表示不限制。
     */
    public Integer getDailyLimit() {
        return this.dailyLimit;
    }

    /**
     * 每秒请求上限（QPS）；{@code null} 或 ≤0 表示不限制。
     */
    public Integer getQpsLimit() {
        return this.qpsLimit;
    }

    /**
     * 过期时间；空表示不过期。
     */
    public Instant getExpireAt() {
        return this.expireAt;
    }

    /**
     * 备注说明。
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * 是否启用。
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public Integer getDeleted() {
        return this.deleted;
    }

    /**
     * 主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 客户端名称（第三方标识）。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * API Key 的 SHA-256；明文仅创建/重置时返回一次。
     */
    public void setApiKeyHash(final String apiKeyHash) {
        this.apiKeyHash = apiKeyHash;
    }

    /**
     * 公开 AccessKey（可展示）；二期签名场景下作为 appId。
     */
    public void setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
    }

    /**
     * AccessSecret 的 SHA-256；二期签名用，首期仅落库。
     */
    public void setSecretHash(final String secretHash) {
        this.secretHash = secretHash;
    }

    /**
     * 日调用上限；{@code null} 或 ≤0 表示不限制。
     */
    public void setDailyLimit(final Integer dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    /**
     * 每秒请求上限（QPS）；{@code null} 或 ≤0 表示不限制。
     */
    public void setQpsLimit(final Integer qpsLimit) {
        this.qpsLimit = qpsLimit;
    }

    /**
     * 过期时间；空表示不过期。
     */
    public void setExpireAt(final Instant expireAt) {
        this.expireAt = expireAt;
    }

    /**
     * 备注说明。
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * 是否启用。
     */
    public void setStatus(final Boolean status) {
        this.status = status;
    }

    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
