package com.omni.scaffolding.security.waf;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

/**
 * WAF 规则匹配引擎：对 URI / Query / Header / Body 分别套用内置规则。
 */
@Component
public class WafRuleEngine {

    private static final int SNIPPET_MAX = 120;

    private final List<WafRule> rules;

    public WafRuleEngine() {
        this(BuiltinWafRules.all());
    }

    /**
     * 测试或自定义规则注入。
     *
     * @param rules 规则列表
     */
    public WafRuleEngine(List<WafRule> rules) {
        this.rules = List.copyOf(rules);
    }

    /**
     * 扫描各面，返回首个命中。
     *
     * @param uri   请求路径（可含 context path 已剥离）
     * @param query query string（可为 null）
     * @param header 拼接后的选定 Header 文本（可为 null）
     * @param body  正文文本（可为 null；超限未读则为 null）
     * @return 命中结果；未命中为空
     */
    public Optional<WafMatch> match(String uri, String query, String header, String body) {
        String decodedUri = decodeLoosely(uri);
        String decodedQuery = decodeLoosely(query);
        String decodedHeader = decodeLoosely(header);
        String decodedBody = decodeLoosely(body);

        for (WafRule rule : rules) {
            Optional<WafMatch> hit = switch (rule.getTarget()) {
                case URI -> tryMatch(rule, WafTarget.URI, decodedUri);
                case QUERY -> tryMatch(rule, WafTarget.QUERY, decodedQuery);
                case HEADER -> tryMatch(rule, WafTarget.HEADER, decodedHeader);
                case BODY -> tryMatch(rule, WafTarget.BODY, decodedBody);
                case ANY -> firstHit(rule, decodedUri, decodedQuery, decodedHeader, decodedBody);
            };
            if (hit.isPresent()) {
                return hit;
            }
        }
        return Optional.empty();
    }

    private Optional<WafMatch> firstHit(WafRule rule, String uri, String query, String header, String body) {
        Optional<WafMatch> hit = tryMatch(rule, WafTarget.URI, uri);
        if (hit.isPresent()) {
            return hit;
        }
        hit = tryMatch(rule, WafTarget.QUERY, query);
        if (hit.isPresent()) {
            return hit;
        }
        hit = tryMatch(rule, WafTarget.HEADER, header);
        if (hit.isPresent()) {
            return hit;
        }
        return tryMatch(rule, WafTarget.BODY, body);
    }

    private Optional<WafMatch> tryMatch(WafRule rule, WafTarget surface, String text) {
        if (!StringUtils.hasText(text) || !rule.matches(text)) {
            return Optional.empty();
        }
        return Optional.of(new WafMatch(rule.getId(), rule.getCategory(), surface, truncate(text)));
    }

    /**
     * 宽松 URL 解码（失败则原样返回）；最多解码两轮以覆盖双重编码。
     */
    static String decodeLoosely(String raw) {
        if (!StringUtils.hasText(raw)) {
            return raw == null ? "" : raw;
        }
        String current = raw.replace('\0', ' ');
        Charset charset = StandardCharsets.UTF_8;
        for (int i = 0; i < 2; i++) {
            try {
                String next = URLDecoder.decode(current, charset);
                if (next.equals(current)) {
                    break;
                }
                current = next;
            } catch (IllegalArgumentException ex) {
                break;
            }
        }
        return current;
    }

    private static String truncate(String text) {
        if (text.length() <= SNIPPET_MAX) {
            return text;
        }
        return text.substring(0, SNIPPET_MAX) + "...";
    }
}
