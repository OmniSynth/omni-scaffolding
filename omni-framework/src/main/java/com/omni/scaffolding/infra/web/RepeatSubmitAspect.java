package com.omni.scaffolding.infra.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.cache.RedisKeys;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IpUtils;
import com.omni.scaffolding.common.web.RepeatSubmit;
import com.omni.scaffolding.infra.redis.RedisService;
import com.omni.scaffolding.security.AuthUser;
import com.omni.scaffolding.security.SecurityUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 防重复提交切面：对标注 {@link RepeatSubmit} 的方法做 Redis SET NX 短路。
 *
 * <p>成功占用令牌后放行；业务失败则删除令牌以便立即重试；成功则等待 TTL 过期。
 */
@Aspect
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 40)
@RequiredArgsConstructor
public class RepeatSubmitAspect {

    private final RedisService redisService;
    private final ObjectMapper objectMapper;

    @Value("${omni.repeat-submit.enabled:true}")
    private boolean enabled;

    @Value("${omni.repeat-submit.interval-millis:5000}")
    private int defaultIntervalMillis;

    /**
     * 环绕通知：占用防重令牌 → 执行业务 → 失败时释放。
     *
     * @param pjp 连接点
     * @return 原方法返回值
     * @throws Throwable 重复提交或原方法异常
     */
    @Around("@annotation(com.omni.scaffolding.common.web.RepeatSubmit)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        if (!enabled) {
            return pjp.proceed();
        }
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();
        RepeatSubmit ann = method.getAnnotation(RepeatSubmit.class);
        if (ann == null) {
            return pjp.proceed();
        }

        int interval = ann.intervalMillis() > 0 ? ann.intervalMillis() : defaultIntervalMillis;
        if (interval <= 0) {
            return pjp.proceed();
        }

        HttpServletRequest request = currentRequest();
        String actor = resolveActor(request);
        String fingerprint = buildFingerprint(request, signature, pjp.getArgs(), ann.includeParams());
        String key = RedisKeys.repeatSubmit(actor, fingerprint);

        if (!redisService.setIfAbsent(key, "1", Duration.ofMillis(interval))) {
            throw new BusinessException(ErrorCode.CONFLICT, ann.message());
        }
        try {
            return pjp.proceed();
        } catch (Throwable ex) {
            redisService.delete(key);
            throw ex;
        }
    }

    /**
     * 解析防重主体：已登录用 userId，否则用客户端 IP。
     */
    private static String resolveActor(HttpServletRequest request) {
        AuthUser user = SecurityUtils.getAuthUser();
        if (user != null) {
            return "user:" + user.getId();
        }
        if (request == null) {
            return "anon";
        }
        return "ip:" + IpUtils.resolveClientIp(
                request.getHeader("X-Forwarded-For"),
                request.getHeader("X-Real-IP"),
                request.getRemoteAddr());
    }

    /**
     * 组装请求指纹并做 MD5，避免 Key 过长。
     */
    private String buildFingerprint(HttpServletRequest request,
                                    MethodSignature signature,
                                    Object[] args,
                                    boolean includeParams) {
        StringBuilder raw = new StringBuilder();
        if (request != null) {
            raw.append(request.getMethod()).append(':').append(request.getRequestURI());
        } else {
            raw.append(signature.getDeclaringTypeName()).append('#').append(signature.getName());
        }
        if (includeParams) {
            raw.append(':').append(paramsDigest(signature.getParameterNames(), args));
        }
        return md5Hex(raw.toString());
    }

    /**
     * 将可序列化参数摘要为短字符串（跳过 Request/Response/文件）。
     */
    private String paramsDigest(String[] names, Object[] args) {
        if (args == null || args.length == 0) {
            return "";
        }
        try {
            Map<String, Object> map = new LinkedHashMap<>();
            for (int i = 0; i < args.length; i++) {
                Object val = args[i];
                if (val == null
                        || val instanceof HttpServletRequest
                        || val instanceof HttpServletResponse
                        || val instanceof MultipartFile) {
                    if (val instanceof MultipartFile file) {
                        String key = names != null && i < names.length ? names[i] : ("arg" + i);
                        map.put(key, file.getOriginalFilename() + ":" + file.getSize());
                    }
                    continue;
                }
                if (val.getClass().isArray() && val instanceof MultipartFile[]) {
                    continue;
                }
                String key = names != null && i < names.length ? names[i] : ("arg" + i);
                map.put(key, val);
            }
            return objectMapper.writeValueAsString(map);
        } catch (Exception ex) {
            return String.valueOf(args.length);
        }
    }

    private static String md5Hex(String raw) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            // JDK 必含 MD5
            return Integer.toHexString(raw.hashCode());
        }
    }

    private static HttpServletRequest currentRequest() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attrs == null ? null : attrs.getRequest();
    }
}
