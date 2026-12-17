package com.omni.scaffolding.modules.system.dto.file;

import java.time.Instant;

/**
 * 文件元数据读模型（列表 / 详情 / 上传响应）。
 */
public class FileView {
    /**
     * 文件主键。
     */
    private Long id;
    /**
     * 原始文件名。
     */
    private String originalName;
    /**
     * MIME 类型。
     */
    private String contentType;
    /**
     * 字节大小。
     */
    private Long sizeBytes;
    /**
     * 存储类型：LOCAL / MINIO / OSS。
     */
    private String storageType;
    /**
     * OSS 插件 id，可空。
     */
    private String ossProvider;
    /**
     * 对象键。
     */
    private String objectKey;
    /**
     * 业务类型。
     */
    private String bizType;
    /**
     * 可选 MD5。
     */
    private String md5;
    /**
     * 上传人用户 ID。
     */
    private Long createdBy;
    /**
     * 创建时间。
     */
    private Instant createdAt;
    /**
     * 短时预览 URL（服务端签发，可直接用于 {@code img}/{@code el-image}）。
     */
    private String previewUrl;

    /** 无参构造，供反序列化使用。 */
    public FileView() {
    }

    /**
     * 文件主键。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 原始文件名。
     */
    public String getOriginalName() {
        return this.originalName;
    }

    /**
     * MIME 类型。
     */
    public String getContentType() {
        return this.contentType;
    }

    /**
     * 字节大小。
     */
    public Long getSizeBytes() {
        return this.sizeBytes;
    }

    /**
     * 存储类型：LOCAL / MINIO / OSS。
     */
    public String getStorageType() {
        return this.storageType;
    }

    /**
     * OSS 插件 id，可空。
     */
    public String getOssProvider() {
        return this.ossProvider;
    }

    /**
     * 对象键。
     */
    public String getObjectKey() {
        return this.objectKey;
    }

    /**
     * 业务类型。
     */
    public String getBizType() {
        return this.bizType;
    }

    /**
     * 可选 MD5。
     */
    public String getMd5() {
        return this.md5;
    }

    /**
     * 上传人用户 ID。
     */
    public Long getCreatedBy() {
        return this.createdBy;
    }

    /**
     * 创建时间。
     */
    public Instant getCreatedAt() {
        return this.createdAt;
    }

    /**
     * 短时预览 URL（服务端签发，可直接用于 {@code img}/{@code el-image}）。
     */
    public String getPreviewUrl() {
        return this.previewUrl;
    }

    /**
     * 文件主键。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 原始文件名。
     */
    public void setOriginalName(final String originalName) {
        this.originalName = originalName;
    }

    /**
     * MIME 类型。
     */
    public void setContentType(final String contentType) {
        this.contentType = contentType;
    }

    /**
     * 字节大小。
     */
    public void setSizeBytes(final Long sizeBytes) {
        this.sizeBytes = sizeBytes;
    }

    /**
     * 存储类型：LOCAL / MINIO / OSS。
     */
    public void setStorageType(final String storageType) {
        this.storageType = storageType;
    }

    /**
     * OSS 插件 id，可空。
     */
    public void setOssProvider(final String ossProvider) {
        this.ossProvider = ossProvider;
    }

    /**
     * 对象键。
     */
    public void setObjectKey(final String objectKey) {
        this.objectKey = objectKey;
    }

    /**
     * 业务类型。
     */
    public void setBizType(final String bizType) {
        this.bizType = bizType;
    }

    /**
     * 可选 MD5。
     */
    public void setMd5(final String md5) {
        this.md5 = md5;
    }

    /**
     * 上传人用户 ID。
     */
    public void setCreatedBy(final Long createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * 创建时间。
     */
    public void setCreatedAt(final Instant createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * 短时预览 URL（服务端签发，可直接用于 {@code img}/{@code el-image}）。
     */
    public void setPreviewUrl(final String previewUrl) {
        this.previewUrl = previewUrl;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof FileView)) return false;
        final FileView other = (FileView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$sizeBytes = this.getSizeBytes();
        final java.lang.Object other$sizeBytes = other.getSizeBytes();
        if (this$sizeBytes == null ? other$sizeBytes != null : !this$sizeBytes.equals(other$sizeBytes)) return false;
        final java.lang.Object this$createdBy = this.getCreatedBy();
        final java.lang.Object other$createdBy = other.getCreatedBy();
        if (this$createdBy == null ? other$createdBy != null : !this$createdBy.equals(other$createdBy)) return false;
        final java.lang.Object this$originalName = this.getOriginalName();
        final java.lang.Object other$originalName = other.getOriginalName();
        if (this$originalName == null ? other$originalName != null : !this$originalName.equals(other$originalName)) return false;
        final java.lang.Object this$contentType = this.getContentType();
        final java.lang.Object other$contentType = other.getContentType();
        if (this$contentType == null ? other$contentType != null : !this$contentType.equals(other$contentType)) return false;
        final java.lang.Object this$storageType = this.getStorageType();
        final java.lang.Object other$storageType = other.getStorageType();
        if (this$storageType == null ? other$storageType != null : !this$storageType.equals(other$storageType)) return false;
        final java.lang.Object this$ossProvider = this.getOssProvider();
        final java.lang.Object other$ossProvider = other.getOssProvider();
        if (this$ossProvider == null ? other$ossProvider != null : !this$ossProvider.equals(other$ossProvider)) return false;
        final java.lang.Object this$objectKey = this.getObjectKey();
        final java.lang.Object other$objectKey = other.getObjectKey();
        if (this$objectKey == null ? other$objectKey != null : !this$objectKey.equals(other$objectKey)) return false;
        final java.lang.Object this$bizType = this.getBizType();
        final java.lang.Object other$bizType = other.getBizType();
        if (this$bizType == null ? other$bizType != null : !this$bizType.equals(other$bizType)) return false;
        final java.lang.Object this$md5 = this.getMd5();
        final java.lang.Object other$md5 = other.getMd5();
        if (this$md5 == null ? other$md5 != null : !this$md5.equals(other$md5)) return false;
        final java.lang.Object this$createdAt = this.getCreatedAt();
        final java.lang.Object other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !this$createdAt.equals(other$createdAt)) return false;
        final java.lang.Object this$previewUrl = this.getPreviewUrl();
        final java.lang.Object other$previewUrl = other.getPreviewUrl();
        if (this$previewUrl == null ? other$previewUrl != null : !this$previewUrl.equals(other$previewUrl)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof FileView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $sizeBytes = this.getSizeBytes();
        result = result * PRIME + ($sizeBytes == null ? 43 : $sizeBytes.hashCode());
        final java.lang.Object $createdBy = this.getCreatedBy();
        result = result * PRIME + ($createdBy == null ? 43 : $createdBy.hashCode());
        final java.lang.Object $originalName = this.getOriginalName();
        result = result * PRIME + ($originalName == null ? 43 : $originalName.hashCode());
        final java.lang.Object $contentType = this.getContentType();
        result = result * PRIME + ($contentType == null ? 43 : $contentType.hashCode());
        final java.lang.Object $storageType = this.getStorageType();
        result = result * PRIME + ($storageType == null ? 43 : $storageType.hashCode());
        final java.lang.Object $ossProvider = this.getOssProvider();
        result = result * PRIME + ($ossProvider == null ? 43 : $ossProvider.hashCode());
        final java.lang.Object $objectKey = this.getObjectKey();
        result = result * PRIME + ($objectKey == null ? 43 : $objectKey.hashCode());
        final java.lang.Object $bizType = this.getBizType();
        result = result * PRIME + ($bizType == null ? 43 : $bizType.hashCode());
        final java.lang.Object $md5 = this.getMd5();
        result = result * PRIME + ($md5 == null ? 43 : $md5.hashCode());
        final java.lang.Object $createdAt = this.getCreatedAt();
        result = result * PRIME + ($createdAt == null ? 43 : $createdAt.hashCode());
        final java.lang.Object $previewUrl = this.getPreviewUrl();
        result = result * PRIME + ($previewUrl == null ? 43 : $previewUrl.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "FileView(id=" + this.getId() + ", originalName=" + this.getOriginalName() + ", contentType=" + this.getContentType() + ", sizeBytes=" + this.getSizeBytes() + ", storageType=" + this.getStorageType() + ", ossProvider=" + this.getOssProvider() + ", objectKey=" + this.getObjectKey() + ", bizType=" + this.getBizType() + ", md5=" + this.getMd5() + ", createdBy=" + this.getCreatedBy() + ", createdAt=" + this.getCreatedAt() + ", previewUrl=" + this.getPreviewUrl() + ")";
    }
}
