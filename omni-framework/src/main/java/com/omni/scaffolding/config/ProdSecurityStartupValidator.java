package com.omni.scaffolding.config;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;

/**
 * prod 启动配置校验：在 Logback 就绪后执行，把全部 [FAIL] 打到控制台和日志文件，再拒绝启动。
 *
 * <p>运维/初学者看 Jenkins 控制台或 {@code omni-scaffolding.log} 即可定位，无需先改 shell。
 */
@Configuration
@Profile("prod")
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ProdSecurityStartupValidator {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ProdSecurityStartupValidator.class);
    private final Environment environment;

    /**
     * 容器就绪后执行 prod 部署配置校验；任一失败则拒绝启动。
     */
    @PostConstruct
    public void validate() {
        log.warn("开始执行 prod 部署配置检查（不通过将拒绝启动，清单见后续 ERROR）…");
        ProdDeployConfigChecker.requireValidOrThrow(environment);
    }

    public ProdSecurityStartupValidator(final Environment environment) {
        this.environment = environment;
    }
}
