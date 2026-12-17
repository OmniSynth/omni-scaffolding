package com.omni.scaffolding.infra.file;

import com.omni.scaffolding.common.util.SignUtils;
import com.omni.scaffolding.config.OmniFileProperties;
import com.omni.scaffolding.config.OmniSecurityProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import java.time.Instant;

/**
 * 文件内容短时签名（HMAC-SHA256）。
 *
 * <p>用于 {@code <img>} 等无法携带 Bearer 的场景：签发
 * {@code /api/system/files/{id}/content?expire=&sign=}，由
 * {@link com.omni.scaffolding.modules.system.service.FileService} 校验：
 * 签名合法即可匿名读；否则须 JWT 且具备对象级读权限（{@code system:file:query} / 上传者）。
 *
 * <p>签名原文：{@code fileId + "\n" + expireEpochSeconds}。
 */
@Component
public class FileContentSigner {
    /** 文件配置（签名密钥 / TTL）。 */
    private final OmniFileProperties fileProperties;
    /** 安全配置（JWT secret 作为签名密钥回落）。 */
    private final OmniSecurityProperties securityProperties;

    /**
     * 默认过期时间（当前秒 + TTL，TTL 至少 30 秒）。
     *
     * @return Unix 纪元秒
     */
    public long defaultExpireEpoch() {
        return Instant.now().getEpochSecond() + Math.max(30L, fileProperties.getSignTtlSeconds());
    }

    /**
     * 计算签名（小写十六进制）。
     *
     * @param fileId             文件主键
     * @param expireEpochSeconds 过期时间（Unix 秒）
     * @return HMAC-SHA256 hex
     */
    public String sign(long fileId, long expireEpochSeconds) {
        return SignUtils.hmacSha256Hex(secret(), payload(fileId, expireEpochSeconds));
    }

    /**
     * 校验签名是否有效且未过期。
     *
     * @param fileId             文件主键
     * @param expireEpochSeconds 过期时间；{@code null} 视为无效
     * @param sign               客户端提交的签名
     * @return {@code true} 表示可通过签名访问
     */
    public boolean verify(long fileId, Long expireEpochSeconds, String sign) {
        if (expireEpochSeconds == null || !StringUtils.hasText(sign)) {
            return false;
        }
        if (expireEpochSeconds < Instant.now().getEpochSecond()) {
            return false;
        }
        String expected = sign(fileId, expireEpochSeconds);
        return SignUtils.equalsHex(expected, sign.trim().toLowerCase());
    }

    /**
     * 组装可直接用于 {@code img.src} 的相对路径（含 query）。
     *
     * @param fileId             文件主键
     * @param expireEpochSeconds 过期时间
     * @param sign               签名
     * @return 如 {@code /api/system/files/1/content?expire=...&sign=...}
     */
    public String buildContentPath(long fileId, long expireEpochSeconds, String sign) {
        return "/api/system/files/" + fileId + "/content?expire=" + expireEpochSeconds + "&sign=" + sign;
    }

    /**
     * 解析 HMAC 密钥：优先 {@code omni.file.sign-secret}，否则回落 JWT secret。
     *
     * @return 非空密钥材料
     */
    private String secret() {
        return fileProperties.resolveSignSecret(securityProperties.getJwt().getSecret());
    }

    /**
     * 组装签名原文。
     *
     * @param fileId             文件主键
     * @param expireEpochSeconds 过期 Unix 秒
     * @return {@code fileId + "\n" + expire}
     */
    private static String payload(long fileId, long expireEpochSeconds) {
        return fileId + "\n" + expireEpochSeconds;
    }

    /**
     * @param fileProperties     文件配置
     * @param securityProperties 安全配置
     */
    public FileContentSigner(final OmniFileProperties fileProperties, final OmniSecurityProperties securityProperties) {
        this.fileProperties = fileProperties;
        this.securityProperties = securityProperties;
    }
}
