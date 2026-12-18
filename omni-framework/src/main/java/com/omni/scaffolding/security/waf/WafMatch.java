package com.omni.scaffolding.security.waf;

/**
 * 规则命中结果。
 *
 * @param ruleId   规则 ID
 * @param category 规则类别
 * @param target   命中扫描面
 * @param snippet  截断后的命中片段（日志用）
 */
public record WafMatch(String ruleId, String category, WafTarget target, String snippet) {
}
