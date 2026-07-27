package com.omni.scaffolding.modules.analytics.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 埋点模块调度配置。
 *
 * <p>启用 Spring {@code @Scheduled}，供预聚合 Redis 刷盘等本地定时任务使用。
 */
@Configuration
@EnableScheduling
public class AnalyticsScheduleConfig {
}
