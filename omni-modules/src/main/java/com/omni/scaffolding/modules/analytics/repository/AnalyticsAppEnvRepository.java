package com.omni.scaffolding.modules.analytics.repository;

import com.omni.scaffolding.modules.analytics.entity.AnalyticsAppEnv;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * 埋点环境 JPA Repository。
 *
 * <p>负责环境主表写路径与同应用下环境编码唯一性校验。
 */
public interface AnalyticsAppEnvRepository extends JpaRepository<AnalyticsAppEnv, Long> {

    /**
     * 按主键查询未删除（或指定删除标记）的环境。
     *
     * @param id      环境 ID
     * @param deleted 删除标记
     * @return 环境实体
     */
    Optional<AnalyticsAppEnv> findByIdAndDeleted(Long id, Integer deleted);

    /**
     * 同一应用下环境编码是否已存在。
     *
     * @param appId   应用 ID
     * @param envCode 环境编码
     * @param deleted 删除标记
     * @return 是否存在
     */
    boolean existsByAppIdAndEnvCodeAndDeleted(Long appId, String envCode, Integer deleted);

    /**
     * 列出应用下全部未删除环境，按编码升序。
     *
     * @param appId   应用 ID
     * @param deleted 删除标记
     * @return 环境列表
     */
    List<AnalyticsAppEnv> findByAppIdAndDeletedOrderByEnvCodeAsc(Long appId, Integer deleted);
}
