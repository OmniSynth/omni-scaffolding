package com.omni.scaffolding.security.captcha;

/**
 * 登录验证码挑战（关闭时仅 {@code enabled=false}）。
 */
public class CaptchaChallenge {
    /**
     * 是否启用验证码。
     */
    private boolean enabled;
    /**
     * 验证码 ID，登录时回传。
     */
    private String captchaId;
    /**
     * PNG 的 data URL（{@code data:image/png;base64,...}）。
     */
    private String imageBase64;

    /**
     * 构造关闭态挑战（无需展示验证码）。
     *
     * @return {@code enabled=false} 的实例
     */
    public static CaptchaChallenge disabled() {
        return new CaptchaChallenge(false, null, null);
    }

    /**
     * 是否启用验证码。
     */
    public boolean isEnabled() {
        return this.enabled;
    }

    /**
     * 验证码 ID，登录时回传。
     */
    public String getCaptchaId() {
        return this.captchaId;
    }

    /**
     * PNG 的 data URL（{@code data:image/png;base64,...}）。
     */
    public String getImageBase64() {
        return this.imageBase64;
    }

    /**
     * 是否启用验证码。
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 验证码 ID，登录时回传。
     */
    public void setCaptchaId(final String captchaId) {
        this.captchaId = captchaId;
    }

    /**
     * PNG 的 data URL（{@code data:image/png;base64,...}）。
     */
    public void setImageBase64(final String imageBase64) {
        this.imageBase64 = imageBase64;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof CaptchaChallenge)) return false;
        final CaptchaChallenge other = (CaptchaChallenge) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isEnabled() != other.isEnabled()) return false;
        final java.lang.Object this$captchaId = this.getCaptchaId();
        final java.lang.Object other$captchaId = other.getCaptchaId();
        if (this$captchaId == null ? other$captchaId != null : !this$captchaId.equals(other$captchaId)) return false;
        final java.lang.Object this$imageBase64 = this.getImageBase64();
        final java.lang.Object other$imageBase64 = other.getImageBase64();
        if (this$imageBase64 == null ? other$imageBase64 != null : !this$imageBase64.equals(other$imageBase64)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof CaptchaChallenge;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isEnabled() ? 79 : 97);
        final java.lang.Object $captchaId = this.getCaptchaId();
        result = result * PRIME + ($captchaId == null ? 43 : $captchaId.hashCode());
        final java.lang.Object $imageBase64 = this.getImageBase64();
        result = result * PRIME + ($imageBase64 == null ? 43 : $imageBase64.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "CaptchaChallenge(enabled=" + this.isEnabled() + ", captchaId=" + this.getCaptchaId() + ", imageBase64=" + this.getImageBase64() + ")";
    }

    public CaptchaChallenge() {
    }

    /**
     * Creates a new {@code CaptchaChallenge} instance.
     *
     * @param enabled 是否启用验证码。
     * @param captchaId 验证码 ID，登录时回传。
     * @param imageBase64 PNG 的 data URL（{@code data:image/png;base64,...}）。
     */
    public CaptchaChallenge(final boolean enabled, final String captchaId, final String imageBase64) {
        this.enabled = enabled;
        this.captchaId = captchaId;
        this.imageBase64 = imageBase64;
    }
}
