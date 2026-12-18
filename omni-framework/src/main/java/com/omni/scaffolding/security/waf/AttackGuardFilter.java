package com.omni.scaffolding.security.waf;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.scaffolding.common.api.ApiResponse;
import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.trace.TraceContext;
import com.omni.scaffolding.config.OmniSecurityProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * 请求攻击拦截过滤器：命中内置探针规则则直接 403，未命中放行给 XSS。
 *
 * <p>顺序在 {@code TraceIdFilter} 之后、{@code XssFilter} 之前（{@code HIGHEST_PRECEDENCE + 10}）。
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class AttackGuardFilter extends OncePerRequestFilter {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AttackGuardFilter.class);

    private static final List<String> SCAN_HEADERS = List.of(
            "User-Agent",
            "Referer",
            "X-Forwarded-For",
            "X-Real-IP",
            "Origin"
    );

    private final OmniSecurityProperties securityProperties;
    private final WafRuleEngine ruleEngine;
    private final ObjectMapper objectMapper;
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    public AttackGuardFilter(
            OmniSecurityProperties securityProperties,
            WafRuleEngine ruleEngine,
            ObjectMapper objectMapper) {
        this.securityProperties = securityProperties;
        this.ruleEngine = ruleEngine;
        this.objectMapper = objectMapper;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        OmniSecurityProperties.Waf waf = securityProperties.getWaf();
        if (waf == null || !waf.isEnabled()) {
            return true;
        }
        String path = requestPath(request);
        List<String> excludes = waf.getExcludePathPatterns();
        if (excludes == null || excludes.isEmpty()) {
            return false;
        }
        return excludes.stream().anyMatch(pattern -> pathMatcher.match(pattern, path));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        OmniSecurityProperties.Waf waf = securityProperties.getWaf();
        String path = requestPath(request);
        String query = request.getQueryString();
        String headers = collectHeaders(request);

        String bodyText = null;
        HttpServletRequest downstream = request;
        if (shouldScanBody(request, waf.getMaxBodyScanBytes())) {
            byte[] raw = request.getInputStream().readAllBytes();
            CachedBodyHttpServletRequest cached = new CachedBodyHttpServletRequest(request, raw);
            downstream = cached;
            if (raw.length > 0) {
                bodyText = new String(raw, resolveCharset(request));
            }
        }

        Optional<WafMatch> hit = ruleEngine.match(path, query, headers, bodyText);
        if (hit.isPresent()) {
            WafMatch match = hit.get();
            log.warn("WAF blocked request: ruleId={}, category={}, target={}, uri={}, snippet={}",
                    match.ruleId(), match.category(), match.target(), path, match.snippet());
            writeForbidden(response, waf.getBlockMessage());
            return;
        }

        filterChain.doFilter(downstream, response);
    }

    private boolean shouldScanBody(HttpServletRequest request, int maxBodyScanBytes) {
        if (maxBodyScanBytes <= 0) {
            return false;
        }
        String contentType = request.getContentType();
        if (StringUtils.hasText(contentType)) {
            String lower = contentType.toLowerCase(Locale.ROOT);
            if (lower.startsWith(MediaType.MULTIPART_FORM_DATA_VALUE)
                    || lower.startsWith(MediaType.APPLICATION_OCTET_STREAM_VALUE)
                    || lower.startsWith("application/pdf")
                    || lower.startsWith("image/")
                    || lower.startsWith("audio/")
                    || lower.startsWith("video/")) {
                return false;
            }
        }
        long contentLength = request.getContentLengthLong();
        if (contentLength == 0) {
            return false;
        }
        // 未知长度（chunked）不预读，避免无界消耗
        if (contentLength < 0) {
            return false;
        }
        return contentLength <= maxBodyScanBytes;
    }

    private String collectHeaders(HttpServletRequest request) {
        StringBuilder sb = new StringBuilder();
        for (String name : SCAN_HEADERS) {
            String value = request.getHeader(name);
            if (StringUtils.hasText(value)) {
                if (!sb.isEmpty()) {
                    sb.append('\n');
                }
                sb.append(name).append('=').append(value);
            }
        }
        return sb.toString();
    }

    private String requestPath(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String context = request.getContextPath();
        if (context != null && !context.isEmpty() && uri.startsWith(context)) {
            return uri.substring(context.length());
        }
        return uri;
    }

    private Charset resolveCharset(HttpServletRequest request) {
        String encoding = request.getCharacterEncoding();
        if (!StringUtils.hasText(encoding)) {
            return StandardCharsets.UTF_8;
        }
        try {
            return Charset.forName(encoding);
        } catch (Exception ex) {
            return StandardCharsets.UTF_8;
        }
    }

    private void writeForbidden(HttpServletResponse response, String message) throws IOException {
        String msg = StringUtils.hasText(message) ? message : "请求包含非法内容";
        response.setStatus(ErrorCode.FORBIDDEN.getCode());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        objectMapper.writeValue(
                response.getOutputStream(),
                ApiResponse.fail(ErrorCode.FORBIDDEN, msg).withTraceId(TraceContext.getTraceId()));
    }
}
