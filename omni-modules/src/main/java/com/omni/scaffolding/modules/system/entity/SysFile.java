package com.omni.scaffolding.modules.system.entity;

import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 统一文件元数据（JPA 写模型）。
 *
 * <p>业务表只存文件 ID（如 {@code sys_user.avatar_file_id}）；二进制内容由
 * {@link com.omni.scaffolding.infra.file.FileStorageEngine} 按 {@link #storageType} 读写。
 */
@Entity
@Table(name = "sys_file")
public class SysFile extends BaseAuditableEntity {
    /**
     * 主键（应用侧发号）。
     */
    @Id
    private Long id;
    /**
     * 原始文件名。
     */
    @Column(name = "original_name", nullable = false, length = 255)
    private String originalName;
    /**
     * MIME 类型，如 {@code image/png}。
     */
    @Column(name = "content_type", length = 128)
    private String contentType;
    /**
     * 字节大小。
     */
    @Column(name = "size_bytes", nullable = false)
    private Long sizeBytes = 0L;
    /**
     * 存储类型：{@code LOCAL} / {@code MINIO} / {@code OSS}。
     */
    @Column(name = "storage_type", nullable = false, length = 16)
    private String storageType;
    /**
     * OSS 插件 id（如 {@code aliyun}）；非 OSS 时为空。
     */
    @Column(name = "oss_provider", length = 32)
    private String ossProvider;
    /**
     * 存储对象键 / 相对路径。
     */
    @Column(name = "object_key", nullable = false, length = 512)
    private String objectKey;
    /**
     * 业务类型，如 {@code avatar}、{@code common}，便于筛选。
     */
    @Column(name = "biz_type", nullable = false, length = 64)
    private String bizType = "common";
    /**
     * 可选内容 MD5。
     */
    @Column(length = 64)
    private String md5;
    /**
     * 上传人用户 ID。
     */
    @Column(name = "created_by")
    private Long createdBy;
    /**
     * 逻辑删除：0 正常，1 已删除。
     */
    @Column(nullable = false)
    private Integer deleted = 0;

    /**
     * 主键（应用侧发号）。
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
     * MIME 类型，如 {@code image/png}。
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
     * 存储类型：{@code LOCAL} / {@code MINIO} / {@code OSS}。
     */
    public String getStorageType() {
        return this.storageType;
    }

    /**
     * OSS 插件 id（如 {@code aliyun}）；非 OSS 时为空。
     */
    public String getOssProvider() {
        return this.ossProvider;
    }

    /**
     * 存储对象键 / 相对路径。
     */
    public String getObjectKey() {
        return this.objectKey;
    }

    /**
     * 业务类型，如 {@code avatar}、{@code common}，便于筛选。
     */
    public String getBizType() {
        return this.bizType;
    }

    /**
     * 可选内容 MD5。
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
     * 逻辑删除：0 正常，1 已删除。
     */
    public Integer getDeleted() {
        return this.deleted;
    }

    /**
     * 主键（应用侧发号）。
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
     * MIME 类型，如 {@code image/png}。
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
     * 存储类型：{@code LOCAL} / {@code MINIO} / {@code OSS}。
     */
    public void setStorageType(final String storageType) {
        this.storageType = storageType;
    }

    /**
     * OSS 插件 id（如 {@code aliyun}）；非 OSS 时为空。
     */
    public void setOssProvider(final String ossProvider) {
        this.ossProvider = ossProvider;
    }

    /**
     * 存储对象键 / 相对路径。
     */
    public void setObjectKey(final String objectKey) {
        this.objectKey = objectKey;
    }

    /**
     * 业务类型，如 {@code avatar}、{@code common}，便于筛选。
     */
    public void setBizType(final String bizType) {
        this.bizType = bizType;
    }

    /**
     * 可选内容 MD5。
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
     * 逻辑删除：0 正常，1 已删除。
     */
    public void setDeleted(final Integer deleted) {
        this.deleted = deleted;
    }
}
