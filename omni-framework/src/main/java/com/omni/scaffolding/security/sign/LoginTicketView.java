package com.omni.scaffolding.security.sign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录一次性 ticket 读模型。
 *
 * <p>{@code omni.security.sign.enabled=false} 时仅 {@code enabled=false}，前端可不带 ticket 头登录。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginTicketView {

    /**
     * 是否启用登录 ticket。
     */
    private boolean enabled;

    /**
     * 服务端签发的一次性凭证；登录请求头 {@link LoginSignHeaders#TICKET} 回传。
     */
    private String ticket;

    /**
     * ticket 在 Redis 中的有效秒数。
     */
    private long expireSeconds;

    /**
     * ticket 功能关闭时的空响应。
     *
     * @return {@code enabled=false} 的视图
     */
    public static LoginTicketView disabled() {
        return new LoginTicketView(false, null, 0L);
    }
}
