package com.omni.scaffolding.modules.tool.gen.dto;

/**
 * 代码生成预览文件。
 */
public class GenFileView {
    /**
     * ZIP 内相对路径。
     */
    private String path;
    /**
     * 文件内容。
     */
    private String content;

    /**
     * ZIP 内相对路径。
     */
    public String getPath() {
        return this.path;
    }

    /**
     * 文件内容。
     */
    public String getContent() {
        return this.content;
    }

    /**
     * ZIP 内相对路径。
     */
    public void setPath(final String path) {
        this.path = path;
    }

    /**
     * 文件内容。
     */
    public void setContent(final String content) {
        this.content = content;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof GenFileView)) return false;
        final GenFileView other = (GenFileView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$path = this.getPath();
        final java.lang.Object other$path = other.getPath();
        if (this$path == null ? other$path != null : !this$path.equals(other$path)) return false;
        final java.lang.Object this$content = this.getContent();
        final java.lang.Object other$content = other.getContent();
        if (this$content == null ? other$content != null : !this$content.equals(other$content)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof GenFileView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $path = this.getPath();
        result = result * PRIME + ($path == null ? 43 : $path.hashCode());
        final java.lang.Object $content = this.getContent();
        result = result * PRIME + ($content == null ? 43 : $content.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "GenFileView(path=" + this.getPath() + ", content=" + this.getContent() + ")";
    }

    /** 无参构造，供反序列化使用。 */
    public GenFileView() {
    }

    /**
     * Creates a new {@code GenFileView} instance.
     *
     * @param path ZIP 内相对路径。
     * @param content 文件内容。
     */
    public GenFileView(final String path, final String content) {
        this.path = path;
        this.content = content;
    }
}
