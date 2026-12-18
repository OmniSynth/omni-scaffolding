/**
 * 请求攻击拦截（WAF 探针）：内置规则匹配脚本注入、SQL/命令注入、路径穿越与常见 CVE·RCE 探针。
 *
 * <p>命中后直接拒绝请求并打 WARN 日志；未命中则放行给后续 XSS 清洗。
 *
 * <p>配置前缀：{@code omni.security.waf}。
 */
package com.omni.scaffolding.security.waf;
