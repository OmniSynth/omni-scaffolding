package com.omni.scaffolding.common.web;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 防重复提交：标注在写接口上，同一用户（或匿名 IP）在间隔内重复调用则拒绝。
 *
 * <p>由框架 {@code RepeatSubmitAspect} 基于 Redis SET NX 实现；间隔默认取
 * {@code omni.repeat-submit.interval-millis}，可用 {@link #intervalMillis()} 覆盖。
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RepeatSubmit {

    /**
     * 防重间隔（毫秒）。{@code <= 0} 时使用全局配置。
     */
    int intervalMillis() default 0;

    /**
     * 是否将方法参数纳入指纹。为 {@code false} 时仅按用户 + URI + HTTP 方法区分。
     */
    boolean includeParams() default true;

    /**
     * 拒绝时的中文提示。
     */
    String message() default "请勿重复提交，请稍后再试";
}
