package com.omni.scaffolding.modules.system.dto.job;

import java.util.ArrayList;
import java.util.List;

/**
 * Cron 表达式校验结果。
 */
public class CronValidateView {
    /**
     * 表达式是否有效。
     */
    private boolean valid;
    /**
     * 校验说明。
     */
    private String message;
    /**
     * 下次触发时间预览（最多 5 次）。
     */
    private List<String> nextFireTimes = new ArrayList<>();

    /**
     * 表达式是否有效。
     */
    public boolean isValid() {
        return this.valid;
    }

    /**
     * 校验说明。
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * 下次触发时间预览（最多 5 次）。
     */
    public List<String> getNextFireTimes() {
        return this.nextFireTimes;
    }

    /**
     * 表达式是否有效。
     */
    public void setValid(final boolean valid) {
        this.valid = valid;
    }

    /**
     * 校验说明。
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    /**
     * 下次触发时间预览（最多 5 次）。
     */
    public void setNextFireTimes(final List<String> nextFireTimes) {
        this.nextFireTimes = nextFireTimes;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof CronValidateView)) return false;
        final CronValidateView other = (CronValidateView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        if (this.isValid() != other.isValid()) return false;
        final java.lang.Object this$message = this.getMessage();
        final java.lang.Object other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
        final java.lang.Object this$nextFireTimes = this.getNextFireTimes();
        final java.lang.Object other$nextFireTimes = other.getNextFireTimes();
        if (this$nextFireTimes == null ? other$nextFireTimes != null : !this$nextFireTimes.equals(other$nextFireTimes)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof CronValidateView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (this.isValid() ? 79 : 97);
        final java.lang.Object $message = this.getMessage();
        result = result * PRIME + ($message == null ? 43 : $message.hashCode());
        final java.lang.Object $nextFireTimes = this.getNextFireTimes();
        result = result * PRIME + ($nextFireTimes == null ? 43 : $nextFireTimes.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "CronValidateView(valid=" + this.isValid() + ", message=" + this.getMessage() + ", nextFireTimes=" + this.getNextFireTimes() + ")";
    }

    /** 无参构造，供反序列化使用。 */
    public CronValidateView() {
    }

    /**
     * Creates a new {@code CronValidateView} instance.
     *
     * @param valid 表达式是否有效。
     * @param message 校验说明。
     * @param nextFireTimes 下次触发时间预览（最多 5 次）。
     */
    public CronValidateView(final boolean valid, final String message, final List<String> nextFireTimes) {
        this.valid = valid;
        this.message = message;
        this.nextFireTimes = nextFireTimes;
    }
}
