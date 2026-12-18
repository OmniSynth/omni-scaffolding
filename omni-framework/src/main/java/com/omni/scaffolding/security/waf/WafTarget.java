package com.omni.scaffolding.security.waf;

/**
 * 规则适用的请求扫描面。
 */
public enum WafTarget {
    /**
     * 仅匹配请求路径（不含 query）。
     */
    URI,
    /**
     * 仅匹配 query string。
     */
    QUERY,
    /**
     * 仅匹配选定 Header。
     */
    HEADER,
    /**
     * 仅匹配可扫描正文。
     */
    BODY,
    /**
     * 任一扫描面命中即可。
     */
    ANY
}
