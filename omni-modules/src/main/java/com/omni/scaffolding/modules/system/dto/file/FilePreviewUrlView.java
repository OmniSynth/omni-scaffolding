package com.omni.scaffolding.modules.system.dto.file;

/**
 * 文件短时预览 URL 响应。
 */
public class FilePreviewUrlView {
    /**
     * 文件主键。
     */
    private Long fileId;
    /**
     * 带 {@code expire}/{@code sign} 的 content 相对路径。
     */
    private String url;
    /**
     * 签名过期时间（Unix 纪元秒）。
     */
    private long expire;

    /**
     * 文件主键。
     */
    public Long getFileId() {
        return this.fileId;
    }

    /**
     * 带 {@code expire}/{@code sign} 的 content 相对路径。
     */
    public String getUrl() {
        return this.url;
    }

    /**
     * 签名过期时间（Unix 纪元秒）。
     */
    public long getExpire() {
        return this.expire;
    }

    /**
     * 文件主键。
     */
    public void setFileId(final Long fileId) {
        this.fileId = fileId;
    }

    /**
     * 带 {@code expire}/{@code sign} 的 content 相对路径。
     */
    public void setUrl(final String url) {
        this.url = url;
    }

    /**
     * 签名过期时间（Unix 纪元秒）。
     */
    public void setExpire(final long expire) {
        this.expire = expire;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof FilePreviewUrlView)) return false;
        final FilePreviewUrlView other = (FilePreviewUrlView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.getExpire() != other.getExpire()) return false;
        final java.lang.Object this$fileId = this.getFileId();
        final java.lang.Object other$fileId = other.getFileId();
        if (this$fileId == null ? other$fileId != null : !this$fileId.equals(other$fileId)) return false;
        final java.lang.Object this$url = this.getUrl();
        final java.lang.Object other$url = other.getUrl();
        if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof FilePreviewUrlView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $expire = this.getExpire();
        result = result * PRIME + (int) ($expire >>> 32 ^ $expire);
        final java.lang.Object $fileId = this.getFileId();
        result = result * PRIME + ($fileId == null ? 43 : $fileId.hashCode());
        final java.lang.Object $url = this.getUrl();
        result = result * PRIME + ($url == null ? 43 : $url.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "FilePreviewUrlView(fileId=" + this.getFileId() + ", url=" + this.getUrl() + ", expire=" + this.getExpire() + ")";
    }

    /** 无参构造，供反序列化使用。 */
    public FilePreviewUrlView() {
    }

    /**
     * @param fileId 文件主键
     * @param url    带 {@code expire}/{@code sign} 的 content 相对路径
     * @param expire 签名过期时间（Unix 纪元秒）
     */
    public FilePreviewUrlView(final Long fileId, final String url, final long expire) {
        this.fileId = fileId;
        this.url = url;
        this.expire = expire;
    }
}
