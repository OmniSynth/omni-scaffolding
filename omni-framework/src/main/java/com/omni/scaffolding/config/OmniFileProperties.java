package com.omni.scaffolding.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 统一文件存储配置，前缀 {@code omni.file}。
 *
 * <p>{@code storage-type} 控制<strong>写入</strong>目标：{@code local} / {@code minio} / {@code oss}。
 * 选 {@code oss} 时再通过 {@code oss.provider} 选择具体 {@link com.omni.scaffolding.common.file.OssProviderPlugin}。
 * 每条 {@code sys_file} 记录实际存储类型，读历史文件不依赖当前激活配置。
 */
@Component
@ConfigurationProperties(prefix = "omni.file")
public class OmniFileProperties {
    /**
     * 写入存储类型：local / minio / oss。
     */
    private String storageType = "local";
    /**
     * 通用上传大小上限（字节），默认 20MB。
     */
    private long maxBytes = 20 * 1024 * 1024L;
    /**
     * 头像专用上限（字节），默认 2MB；{@code bizType=avatar} 时生效。
     */
    private long avatarMaxBytes = 2 * 1024 * 1024L;
    /**
     * 允许的 Content-Type 白名单；空表示不按 MIME 限制（仍拒绝 HTML/SVG/JS 等危险类型）。
     * 默认见 {@code application.yml} 的 {@code omni.file.allowed-content-types}。
     */
    private List<String> allowedContentTypes = new ArrayList<>();
    /**
     * 文件内容短时签名密钥；空则回落到 JWT secret。
     */
    private String signSecret;
    /**
     * 预览签名有效期（秒），默认 900；建议不小于用户详情缓存 TTL。
     */
    private long signTtlSeconds = 900L;
    /**
     * 逻辑删除元数据时是否同步物理删除对象。
     */
    private boolean physicalDelete = true;
    /**
     * 本地磁盘配置。
     */
    private Local local = new Local();
    /**
     * MinIO 配置（{@code storage-type=minio} 时必填 endpoint/密钥）。
     */
    private Minio minio = new Minio();
    /**
     * OSS 插件与各厂商凭证。
     */
    private Oss oss = new Oss();


    /**
     * 本地存储子配置。
     */
    public static class Local {
        /**
         * 本地存储根目录（相对运行目录或绝对路径）。
         */
        private String baseDir = "./data/uploads";

        public Local() {
        }

        /**
         * 本地存储根目录（相对运行目录或绝对路径）。
         */
        public String getBaseDir() {
            return this.baseDir;
        }

        /**
         * 本地存储根目录（相对运行目录或绝对路径）。
         */
        public void setBaseDir(final String baseDir) {
            this.baseDir = baseDir;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniFileProperties.Local)) return false;
            final OmniFileProperties.Local other = (OmniFileProperties.Local) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$baseDir = this.getBaseDir();
            final java.lang.Object other$baseDir = other.getBaseDir();
            if (this$baseDir == null ? other$baseDir != null : !this$baseDir.equals(other$baseDir)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniFileProperties.Local;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $baseDir = this.getBaseDir();
            result = result * PRIME + ($baseDir == null ? 43 : $baseDir.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniFileProperties.Local(baseDir=" + this.getBaseDir() + ")";
        }
    }


    /**
     * MinIO 子配置。
     */
    public static class Minio {
        /**
         * 服务地址，如 {@code http://127.0.0.1:9000}。
         */
        private String endpoint;
        /**
         * Access Key。
         */
        private String accessKey;
        /**
         * Secret Key。
         */
        private String secretKey;
        /**
         * 桶名，默认 {@code omni}；不存在时尝试自动创建。
         */
        private String bucket = "omni";
        /**
         * 是否使用 path-style（MinIO 常见为 true）。
         */
        private boolean pathStyle = true;
        /**
         * 对象键可选统一前缀。
         */
        private String dirPrefix = "";

        public Minio() {
        }

        /**
         * 服务地址，如 {@code http://127.0.0.1:9000}。
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * Access Key。
         */
        public String getAccessKey() {
            return this.accessKey;
        }

        /**
         * Secret Key。
         */
        public String getSecretKey() {
            return this.secretKey;
        }

        /**
         * 桶名，默认 {@code omni}；不存在时尝试自动创建。
         */
        public String getBucket() {
            return this.bucket;
        }

        /**
         * 是否使用 path-style（MinIO 常见为 true）。
         */
        public boolean isPathStyle() {
            return this.pathStyle;
        }

        /**
         * 对象键可选统一前缀。
         */
        public String getDirPrefix() {
            return this.dirPrefix;
        }

        /**
         * 服务地址，如 {@code http://127.0.0.1:9000}。
         */
        public void setEndpoint(final String endpoint) {
            this.endpoint = endpoint;
        }

        /**
         * Access Key。
         */
        public void setAccessKey(final String accessKey) {
            this.accessKey = accessKey;
        }

        /**
         * Secret Key。
         */
        public void setSecretKey(final String secretKey) {
            this.secretKey = secretKey;
        }

        /**
         * 桶名，默认 {@code omni}；不存在时尝试自动创建。
         */
        public void setBucket(final String bucket) {
            this.bucket = bucket;
        }

        /**
         * 是否使用 path-style（MinIO 常见为 true）。
         */
        public void setPathStyle(final boolean pathStyle) {
            this.pathStyle = pathStyle;
        }

        /**
         * 对象键可选统一前缀。
         */
        public void setDirPrefix(final String dirPrefix) {
            this.dirPrefix = dirPrefix;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniFileProperties.Minio)) return false;
            final OmniFileProperties.Minio other = (OmniFileProperties.Minio) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            if (this.isPathStyle() != other.isPathStyle()) return false;
            final java.lang.Object this$endpoint = this.getEndpoint();
            final java.lang.Object other$endpoint = other.getEndpoint();
            if (this$endpoint == null ? other$endpoint != null : !this$endpoint.equals(other$endpoint)) return false;
            final java.lang.Object this$accessKey = this.getAccessKey();
            final java.lang.Object other$accessKey = other.getAccessKey();
            if (this$accessKey == null ? other$accessKey != null : !this$accessKey.equals(other$accessKey)) return false;
            final java.lang.Object this$secretKey = this.getSecretKey();
            final java.lang.Object other$secretKey = other.getSecretKey();
            if (this$secretKey == null ? other$secretKey != null : !this$secretKey.equals(other$secretKey)) return false;
            final java.lang.Object this$bucket = this.getBucket();
            final java.lang.Object other$bucket = other.getBucket();
            if (this$bucket == null ? other$bucket != null : !this$bucket.equals(other$bucket)) return false;
            final java.lang.Object this$dirPrefix = this.getDirPrefix();
            final java.lang.Object other$dirPrefix = other.getDirPrefix();
            if (this$dirPrefix == null ? other$dirPrefix != null : !this$dirPrefix.equals(other$dirPrefix)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniFileProperties.Minio;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * PRIME + (this.isPathStyle() ? 79 : 97);
            final java.lang.Object $endpoint = this.getEndpoint();
            result = result * PRIME + ($endpoint == null ? 43 : $endpoint.hashCode());
            final java.lang.Object $accessKey = this.getAccessKey();
            result = result * PRIME + ($accessKey == null ? 43 : $accessKey.hashCode());
            final java.lang.Object $secretKey = this.getSecretKey();
            result = result * PRIME + ($secretKey == null ? 43 : $secretKey.hashCode());
            final java.lang.Object $bucket = this.getBucket();
            result = result * PRIME + ($bucket == null ? 43 : $bucket.hashCode());
            final java.lang.Object $dirPrefix = this.getDirPrefix();
            result = result * PRIME + ($dirPrefix == null ? 43 : $dirPrefix.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniFileProperties.Minio(endpoint=" + this.getEndpoint() + ", accessKey=" + this.getAccessKey() + ", secretKey=" + this.getSecretKey() + ", bucket=" + this.getBucket() + ", pathStyle=" + this.isPathStyle() + ", dirPrefix=" + this.getDirPrefix() + ")";
        }
    }


    /**
     * OSS 子配置。
     */
    public static class Oss {
        /**
         * 当前激活的 OSS 插件 id，如 aliyun / qiniu。
         */
        private String provider = "aliyun";
        /**
         * 各厂商配置；key = providerId，value = 该厂商键值对（endpoint、密钥、bucket 等）。
         */
        private Map<String, Map<String, String>> providers = new LinkedHashMap<>();

        public Oss() {
        }

        /**
         * 当前激活的 OSS 插件 id，如 aliyun / qiniu。
         */
        public String getProvider() {
            return this.provider;
        }

        /**
         * 各厂商配置；key = providerId，value = 该厂商键值对（endpoint、密钥、bucket 等）。
         */
        public Map<String, Map<String, String>> getProviders() {
            return this.providers;
        }

        /**
         * 当前激活的 OSS 插件 id，如 aliyun / qiniu。
         */
        public void setProvider(final String provider) {
            this.provider = provider;
        }

        /**
         * 各厂商配置；key = providerId，value = 该厂商键值对（endpoint、密钥、bucket 等）。
         */
        public void setProviders(final Map<String, Map<String, String>> providers) {
            this.providers = providers;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof OmniFileProperties.Oss)) return false;
            final OmniFileProperties.Oss other = (OmniFileProperties.Oss) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$provider = this.getProvider();
            final java.lang.Object other$provider = other.getProvider();
            if (this$provider == null ? other$provider != null : !this$provider.equals(other$provider)) return false;
            final java.lang.Object this$providers = this.getProviders();
            final java.lang.Object other$providers = other.getProviders();
            if (this$providers == null ? other$providers != null : !this$providers.equals(other$providers)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof OmniFileProperties.Oss;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $provider = this.getProvider();
            result = result * PRIME + ($provider == null ? 43 : $provider.hashCode());
            final java.lang.Object $providers = this.getProviders();
            result = result * PRIME + ($providers == null ? 43 : $providers.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "OmniFileProperties.Oss(provider=" + this.getProvider() + ", providers=" + this.getProviders() + ")";
        }
    }

    /**
     * 解析有效签名密钥：优先 {@link #signSecret}，否则使用 JWT 回落密钥。
     *
     * @param jwtSecretFallback JWT secret 作为回落
     * @return 非空签名密钥
     */
    public String resolveSignSecret(String jwtSecretFallback) {
        if (signSecret != null && !signSecret.isBlank()) {
            return signSecret;
        }
        return jwtSecretFallback;
    }

    public OmniFileProperties() {
    }

    /**
     * 写入存储类型：local / minio / oss。
     */
    public String getStorageType() {
        return this.storageType;
    }

    /**
     * 通用上传大小上限（字节），默认 20MB。
     */
    public long getMaxBytes() {
        return this.maxBytes;
    }

    /**
     * 头像专用上限（字节），默认 2MB；{@code bizType=avatar} 时生效。
     */
    public long getAvatarMaxBytes() {
        return this.avatarMaxBytes;
    }

    /**
     * 允许的 Content-Type 白名单；空表示不按 MIME 限制（扩展名仍可由业务校验）。
     */
    public List<String> getAllowedContentTypes() {
        return this.allowedContentTypes;
    }

    /**
     * 文件内容短时签名密钥；空则回落到 JWT secret。
     */
    public String getSignSecret() {
        return this.signSecret;
    }

    /**
     * 预览签名有效期（秒），默认 900；建议不小于用户详情缓存 TTL。
     */
    public long getSignTtlSeconds() {
        return this.signTtlSeconds;
    }

    /**
     * 逻辑删除元数据时是否同步物理删除对象。
     */
    public boolean isPhysicalDelete() {
        return this.physicalDelete;
    }

    /**
     * 本地磁盘配置。
     */
    public Local getLocal() {
        return this.local;
    }

    /**
     * MinIO 配置（{@code storage-type=minio} 时必填 endpoint/密钥）。
     */
    public Minio getMinio() {
        return this.minio;
    }

    /**
     * OSS 插件与各厂商凭证。
     */
    public Oss getOss() {
        return this.oss;
    }

    /**
     * 写入存储类型：local / minio / oss。
     */
    public void setStorageType(final String storageType) {
        this.storageType = storageType;
    }

    /**
     * 通用上传大小上限（字节），默认 20MB。
     */
    public void setMaxBytes(final long maxBytes) {
        this.maxBytes = maxBytes;
    }

    /**
     * 头像专用上限（字节），默认 2MB；{@code bizType=avatar} 时生效。
     */
    public void setAvatarMaxBytes(final long avatarMaxBytes) {
        this.avatarMaxBytes = avatarMaxBytes;
    }

    /**
     * 允许的 Content-Type 白名单；空表示不按 MIME 限制（扩展名仍可由业务校验）。
     */
    public void setAllowedContentTypes(final List<String> allowedContentTypes) {
        this.allowedContentTypes = allowedContentTypes;
    }

    /**
     * 文件内容短时签名密钥；空则回落到 JWT secret。
     */
    public void setSignSecret(final String signSecret) {
        this.signSecret = signSecret;
    }

    /**
     * 预览签名有效期（秒），默认 900；建议不小于用户详情缓存 TTL。
     */
    public void setSignTtlSeconds(final long signTtlSeconds) {
        this.signTtlSeconds = signTtlSeconds;
    }

    /**
     * 逻辑删除元数据时是否同步物理删除对象。
     */
    public void setPhysicalDelete(final boolean physicalDelete) {
        this.physicalDelete = physicalDelete;
    }

    /**
     * 本地磁盘配置。
     */
    public void setLocal(final Local local) {
        this.local = local;
    }

    /**
     * MinIO 配置（{@code storage-type=minio} 时必填 endpoint/密钥）。
     */
    public void setMinio(final Minio minio) {
        this.minio = minio;
    }

    /**
     * OSS 插件与各厂商凭证。
     */
    public void setOss(final Oss oss) {
        this.oss = oss;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof OmniFileProperties)) return false;
        final OmniFileProperties other = (OmniFileProperties) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.getMaxBytes() != other.getMaxBytes()) return false;
        if (this.getAvatarMaxBytes() != other.getAvatarMaxBytes()) return false;
        if (this.getSignTtlSeconds() != other.getSignTtlSeconds()) return false;
        if (this.isPhysicalDelete() != other.isPhysicalDelete()) return false;
        final java.lang.Object this$storageType = this.getStorageType();
        final java.lang.Object other$storageType = other.getStorageType();
        if (this$storageType == null ? other$storageType != null : !this$storageType.equals(other$storageType)) return false;
        final java.lang.Object this$allowedContentTypes = this.getAllowedContentTypes();
        final java.lang.Object other$allowedContentTypes = other.getAllowedContentTypes();
        if (this$allowedContentTypes == null ? other$allowedContentTypes != null : !this$allowedContentTypes.equals(other$allowedContentTypes)) return false;
        final java.lang.Object this$signSecret = this.getSignSecret();
        final java.lang.Object other$signSecret = other.getSignSecret();
        if (this$signSecret == null ? other$signSecret != null : !this$signSecret.equals(other$signSecret)) return false;
        final java.lang.Object this$local = this.getLocal();
        final java.lang.Object other$local = other.getLocal();
        if (this$local == null ? other$local != null : !this$local.equals(other$local)) return false;
        final java.lang.Object this$minio = this.getMinio();
        final java.lang.Object other$minio = other.getMinio();
        if (this$minio == null ? other$minio != null : !this$minio.equals(other$minio)) return false;
        final java.lang.Object this$oss = this.getOss();
        final java.lang.Object other$oss = other.getOss();
        if (this$oss == null ? other$oss != null : !this$oss.equals(other$oss)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof OmniFileProperties;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $maxBytes = this.getMaxBytes();
        result = result * PRIME + (int) ($maxBytes >>> 32 ^ $maxBytes);
        final long $avatarMaxBytes = this.getAvatarMaxBytes();
        result = result * PRIME + (int) ($avatarMaxBytes >>> 32 ^ $avatarMaxBytes);
        final long $signTtlSeconds = this.getSignTtlSeconds();
        result = result * PRIME + (int) ($signTtlSeconds >>> 32 ^ $signTtlSeconds);
        result = result * PRIME + (this.isPhysicalDelete() ? 79 : 97);
        final java.lang.Object $storageType = this.getStorageType();
        result = result * PRIME + ($storageType == null ? 43 : $storageType.hashCode());
        final java.lang.Object $allowedContentTypes = this.getAllowedContentTypes();
        result = result * PRIME + ($allowedContentTypes == null ? 43 : $allowedContentTypes.hashCode());
        final java.lang.Object $signSecret = this.getSignSecret();
        result = result * PRIME + ($signSecret == null ? 43 : $signSecret.hashCode());
        final java.lang.Object $local = this.getLocal();
        result = result * PRIME + ($local == null ? 43 : $local.hashCode());
        final java.lang.Object $minio = this.getMinio();
        result = result * PRIME + ($minio == null ? 43 : $minio.hashCode());
        final java.lang.Object $oss = this.getOss();
        result = result * PRIME + ($oss == null ? 43 : $oss.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "OmniFileProperties(storageType=" + this.getStorageType() + ", maxBytes=" + this.getMaxBytes() + ", avatarMaxBytes=" + this.getAvatarMaxBytes() + ", allowedContentTypes=" + this.getAllowedContentTypes() + ", signSecret=" + this.getSignSecret() + ", signTtlSeconds=" + this.getSignTtlSeconds() + ", physicalDelete=" + this.isPhysicalDelete() + ", local=" + this.getLocal() + ", minio=" + this.getMinio() + ", oss=" + this.getOss() + ")";
    }
}
