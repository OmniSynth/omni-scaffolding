package com.omni.scaffolding.security.waf;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * 单条 WAF 规则：预编译正则 + 扫描面。
 */
public final class WafRule {

    private final String id;
    private final String category;
    private final WafTarget target;
    private final Pattern pattern;

    /**
     * @param id        规则 ID（日志用，不回显客户端）
     * @param category  类别，如 {@code script} / {@code sql_injection}
     * @param target    扫描面
     * @param regex     正则（忽略大小写）
     */
    public WafRule(String id, String category, WafTarget target, String regex) {
        this.id = Objects.requireNonNull(id, "id");
        this.category = Objects.requireNonNull(category, "category");
        this.target = Objects.requireNonNull(target, "target");
        this.pattern = Pattern.compile(Objects.requireNonNull(regex, "regex"), Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    }

    public String getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public WafTarget getTarget() {
        return target;
    }

    public Pattern getPattern() {
        return pattern;
    }

    /**
     * 判断文本是否命中本规则。
     *
     * @param text 已解码的待检文本
     * @return 命中则为 true
     */
    public boolean matches(String text) {
        return text != null && !text.isEmpty() && pattern.matcher(text).find();
    }
}
