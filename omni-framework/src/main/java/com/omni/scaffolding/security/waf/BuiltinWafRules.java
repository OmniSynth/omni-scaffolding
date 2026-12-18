package com.omni.scaffolding.security.waf;

import java.util.List;

/**
 * 内置高置信度探针规则包（首版固定代码，不外置文件）。
 *
 * <p>优先多特征组合，避免对正常业务文案（如含单词 {@code select}）误杀。
 */
public final class BuiltinWafRules {

    private static final List<WafRule> RULES = List.of(
            // ---- script ----
            new WafRule("script.tag", "script", WafTarget.ANY, "<\\s*script\\b"),
            new WafRule("script.javascript", "script", WafTarget.ANY, "javascript\\s*:"),
            new WafRule("script.vbscript", "script", WafTarget.ANY, "vbscript\\s*:"),
            new WafRule("script.event", "script", WafTarget.ANY, "\\bon(?:error|load|click|mouseover|focus|blur)\\s*="),

            // ---- sql_injection ----
            new WafRule("sql.union_select", "sql_injection", WafTarget.ANY, "union\\s+(?:all\\s+)?select\\b"),
            new WafRule("sql.or_eq", "sql_injection", WafTarget.ANY, "'\\s*or\\s+'?\\d+'?\\s*=\\s*'?\\d+"),
            new WafRule("sql.sleep", "sql_injection", WafTarget.ANY, "\\bsleep\\s*\\(\\s*\\d+\\s*\\)"),
            new WafRule("sql.benchmark", "sql_injection", WafTarget.ANY, "\\bbenchmark\\s*\\("),
            new WafRule("sql.drop_table", "sql_injection", WafTarget.ANY, ";\\s*drop\\s+table\\b"),
            new WafRule("sql.info_schema", "sql_injection", WafTarget.ANY, "\\binformation_schema\\b"),
            new WafRule("sql.comment_cut", "sql_injection", WafTarget.ANY, "'\\s*(?:--|#|/\\*)"),

            // ---- cmd_rce ----
            new WafRule("rce.jndi", "cmd_rce", WafTarget.ANY, "\\$\\{\\s*jndi\\s*:"),
            new WafRule("rce.runtime", "cmd_rce", WafTarget.ANY, "Runtime\\.getRuntime\\s*\\("),
            new WafRule("rce.wget_curl", "cmd_rce", WafTarget.ANY, ";\\s*(?:wget|curl)\\s"),
            new WafRule("rce.pipe_shell", "cmd_rce", WafTarget.ANY, "\\|\\s*(?:bash|sh)\\b"),
            new WafRule("rce.bin_shell", "cmd_rce", WafTarget.ANY, "/bin/(?:bash|sh)\\b"),
            new WafRule("rce.process_builder", "cmd_rce", WafTarget.ANY, "ProcessBuilder\\s*\\("),

            // ---- path_traversal ----
            new WafRule("path.dotdot", "path_traversal", WafTarget.ANY, "(?:^|[\\\\/]|%2f|%5c)\\.\\.(?:[\\\\/]|%2f|%5c)"),
            new WafRule("path.encoded", "path_traversal", WafTarget.ANY, "%2e%2e(?:%2f|%5c|/|\\\\)"),

            // ---- cve_probe（路径类仅扫 URI，避免正文误杀）----
            new WafRule("cve.actuator_env", "cve_probe", WafTarget.URI, "/actuator/(?:env|heapdump|jolokia|gateway)(?:/|$)"),
            new WafRule("cve.web_inf", "cve_probe", WafTarget.URI, "/WEB-INF(?:/|$)"),
            new WafRule("cve.dotenv", "cve_probe", WafTarget.URI, "/\\.env(?:$|\\?)"),
            new WafRule("cve.log4shell", "cve_probe", WafTarget.ANY, "\\$\\{\\s*jndi\\s*:\\s*ldap"),
            new WafRule("cve.spring4shell", "cve_probe", WafTarget.ANY, "class\\.module\\.classLoader")
    );

    private BuiltinWafRules() {
    }

    /**
     * @return 不可变内置规则列表
     */
    public static List<WafRule> all() {
        return RULES;
    }
}
