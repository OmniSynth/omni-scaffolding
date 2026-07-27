package com.omni.scaffolding.modules.analytics.repository;

import com.omni.scaffolding.modules.analytics.entity.AnalyticsApp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * 埋点应用 JPA Repository。
 *
 * <p>负责应用主表简单写路径与编码唯一性校验；分页列表走 MyBatis。
 * 查询方法均带 {@code deleted} 条件，与逻辑删除约定一致。
 */
public interface AnalyticsAppRepository extends JpaRepository<AnalyticsApp, Long> {

    /**
     * 按主键查询未删除（或指定删除标记）的应用。
     *
     * @param id      应用 ID
     * @param deleted 删除标记，业务侧通常传 {@code 0}
     * @return 应用实体
     */
    Optional<AnalyticsApp> findByIdAndDeleted(Long id, Integer deleted);

    /**
     * 应用编码是否已存在（创建时唯一性校验）。
     *
     * @param code    应用编码
     * @param deleted 删除标记
     * @return 是否存在
     */
    boolean existsByCodeAndDeleted(String code, Integer deleted);

    /**
     * 编码是否被其他应用占用（更新时唯一性校验）。
     *
     * @param code    应用编码
     * @param deleted 删除标记
     * @param id      当前应用 ID（排除自身）
     * @return 是否存在冲突
     */
    boolean existsByCodeAndDeletedAndIdNot(String code, Integer deleted, Long id);
}
