package com.omni.scaffolding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.nio.charset.Charset;

/**
 * 应用启动入口。
 *
 * <p>{@link EnableJpaAuditing} 启用 JPA 审计，配合 {@code BaseAuditableEntity}
 * 自动填充 {@code createdAt / updatedAt}。
 *
 * <p>异步与缓存开关见 {@code config.AsyncConfig}；虚拟线程见 {@code config.VirtualThreadConfig}。
 */
@EnableJpaAuditing
@SpringBootApplication
public class OmniScaffoldingApplication {

    /**
     * 应用启动入口。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        alignConsoleLogCharset();
        SpringApplication.run(OmniScaffoldingApplication.class, args);
    }

    /**
     * 让 Logback 控制台输出编码与真实 stdout 一致，避免 Windows 下 UTF-8 日志被按 GBK 解读乱码。
     *
     * <p>优先 {@code -DCONSOLE_LOG_CHARSET}；否则用 {@code stdout.encoding} /
     * {@code sun.stdout.encoding} / 默认字符集。文件日志仍固定 UTF-8。
     */
    private static void alignConsoleLogCharset() {
        if (System.getProperty("CONSOLE_LOG_CHARSET") != null) {
            return;
        }
        String encoding = System.getProperty("stdout.encoding");
        if (encoding == null || encoding.isBlank()) {
            encoding = System.getProperty("sun.stdout.encoding");
        }
        if (encoding == null || encoding.isBlank()) {
            encoding = Charset.defaultCharset().name();
        }
        System.setProperty("CONSOLE_LOG_CHARSET", encoding);
    }
}
