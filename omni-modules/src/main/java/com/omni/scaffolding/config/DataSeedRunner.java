package com.omni.scaffolding.config;

import com.omni.scaffolding.modules.system.repository.SysUserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import javax.sql.DataSource;

/**
 * 空库种子：开发环境表多由 JPA {@code ddl-auto=update} 创建；生产为 {@code validate}，须先用 {@code sql/} 脚本建表。
 * 若尚无用户则执行 {@code classpath:db/seed.sql}。
 *
 * <p>须早于 {@link AdminPasswordInitializer} / {@link AdminPasswordBootstrapInitializer}，
 * 以便后续密码对齐逻辑能找到演示账号。
 */
@Component
@Order(DataSeedRunner.ORDER)
public class DataSeedRunner implements ApplicationRunner {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(DataSeedRunner.class);
    /**
     * 早于 AdminPasswordInitializer(100)
     */
    public static final int ORDER = 50;
    private final DataSource dataSource;
    private final SysUserRepository userRepository;

    /**
     * {@inheritDoc}
     *
     * <p>空库时执行 {@code db/seed.sql} 写入演示数据。
     */
    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (userRepository.count() > 0) {
            log.debug("sys_user 已有数据，跳过 db/seed.sql");
            return;
        }
        ClassPathResource resource = new ClassPathResource("db/seed.sql");
        if (!resource.exists()) {
            log.warn("classpath:db/seed.sql 不存在，空库未写入演示数据");
            return;
        }
        log.info("空库检测到，开始执行 db/seed.sql");
        ResourceDatabasePopulator populator = new ResourceDatabasePopulator(resource);
        populator.setContinueOnError(false);
        populator.setSeparator(";");
        populator.execute(dataSource);
        log.info("db/seed.sql 执行完成");
    }

    public DataSeedRunner(final DataSource dataSource, final SysUserRepository userRepository) {
        this.dataSource = dataSource;
        this.userRepository = userRepository;
    }
}
