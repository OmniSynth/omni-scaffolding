package com.omni.scaffolding.modules.system.config;

import com.omni.scaffolding.modules.system.service.PermissionCacheEvictor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 启动完成后清空动态权限缓存。
 *
 * <p>空库 {@code seed.sql} 写入菜单不会走 {@code MenuService}，否则会留下过期的 {@code userPermissions}，
 * 侧栏已显示新菜单但接口仍 403「无权限访问」。
 */
@Component
@Order(100)
public class PermissionCacheWarmup implements ApplicationRunner {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PermissionCacheWarmup.class);
    private final PermissionCacheEvictor permissionCacheEvictor;

    /**
     * {@inheritDoc}
     *
     * <p>启动后清空动态权限缓存，避免种子菜单与缓存权限不一致。
     */
    @Override
    public void run(ApplicationArguments args) {
        permissionCacheEvictor.evictAll();
        log.info("已清空动态权限缓存 userPermissions（适配菜单种子）");
    }

    public PermissionCacheWarmup(final PermissionCacheEvictor permissionCacheEvictor) {
        this.permissionCacheEvictor = permissionCacheEvictor;
    }
}
