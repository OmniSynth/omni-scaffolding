package com.omni.scaffolding.modules.open.dto.client;

/**
 * 创建 / 重置密钥后一次性返回的明文凭证。
 *
 * <p>关闭弹窗后服务端不再下发明文，请妥善保存。
 */
public class OpenClientCredentialsView {
    /**
     * 客户端主键。
     */
    private Long id;
    /**
     * 客户端名称。
     */
    private String name;
    /**
     * 公开 AccessKey。
     */
    private String accessKey;
    /**
     * 明文 API Key（请求头 {@code X-Api-Key}），仅此时返回。
     */
    private String apiKey;
    /**
     * 明文 AccessSecret（二期签名预留），仅此时返回。
     */
    private String accessSecret;

    /** 无参构造，供反序列化使用。 */
    public OpenClientCredentialsView() {
    }

    /**
     * 客户端主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 客户端名称。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 公开 AccessKey。
     */
    public String getAccessKey() {
        return this.accessKey;
    }

    /**
     * 明文 API Key（请求头 {@code X-Api-Key}），仅此时返回。
     */
    public String getApiKey() {
        return this.apiKey;
    }

    /**
     * 明文 AccessSecret（二期签名预留），仅此时返回。
     */
    public String getAccessSecret() {
        return this.accessSecret;
    }

    /**
     * 客户端主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 客户端名称。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 公开 AccessKey。
     */
    public void setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
    }

    /**
     * 明文 API Key（请求头 {@code X-Api-Key}），仅此时返回。
     */
    public void setApiKey(final String apiKey) {
        this.apiKey = apiKey;
    }

    /**
     * 明文 AccessSecret（二期签名预留），仅此时返回。
     */
    public void setAccessSecret(final String accessSecret) {
        this.accessSecret = accessSecret;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OpenClientCredentialsView)) return false;
        final OpenClientCredentialsView other = (OpenClientCredentialsView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$accessKey = this.getAccessKey();
        final java.lang.Object other$accessKey = other.getAccessKey();
        if (this$accessKey == null ? other$accessKey != null : !this$accessKey.equals(other$accessKey)) return false;
        final java.lang.Object this$apiKey = this.getApiKey();
        final java.lang.Object other$apiKey = other.getApiKey();
        if (this$apiKey == null ? other$apiKey != null : !this$apiKey.equals(other$apiKey)) return false;
        final java.lang.Object this$accessSecret = this.getAccessSecret();
        final java.lang.Object other$accessSecret = other.getAccessSecret();
        if (this$accessSecret == null ? other$accessSecret != null : !this$accessSecret.equals(other$accessSecret)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OpenClientCredentialsView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $accessKey = this.getAccessKey();
        result = result * PRIME + ($accessKey == null ? 43 : $accessKey.hashCode());
        final java.lang.Object $apiKey = this.getApiKey();
        result = result * PRIME + ($apiKey == null ? 43 : $apiKey.hashCode());
        final java.lang.Object $accessSecret = this.getAccessSecret();
        result = result * PRIME + ($accessSecret == null ? 43 : $accessSecret.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OpenClientCredentialsView(id=" + this.getId() + ", name=" + this.getName() + ", accessKey=" + this.getAccessKey() + ", apiKey=" + this.getApiKey() + ", accessSecret=" + this.getAccessSecret() + ")";
    }
}
