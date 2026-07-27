package com.omni.scaffolding.modules.analytics.repository;

import com.omni.scaffolding.modules.analytics.entity.AnalyticsDimDef;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * 维度字典 JPA Repository。
 *
 * <p>负责环境内受控维度登记；仅启用维度参与预聚合拆解。
 */
public interface AnalyticsDimDefRepository extends JpaRepository<AnalyticsDimDef, Long> {

    /**
     * 按主键查询未删除（或指定删除标记）的维度定义。
     *
     * @param id      维度定义 ID
     * @param deleted 删除标记
     * @return 维度定义实体
     */
    Optional<AnalyticsDimDef> findByIdAndDeleted(Long id, Integer deleted);

    /**
     * 同一环境下维度键是否已存在。
     *
     * @param envId  环境 ID
     * @param dimKey 维度键
     * @param deleted 删除标记
     * @return 是否存在
     */
    boolean existsByEnvIdAndDimKeyAndDeleted(Long envId, String dimKey, Integer deleted);

    /**
     * 列出环境下启用且未删除的维度，按维度键升序（聚合筛选用）。
     *
     * @param envId   环境 ID
     * @param deleted 删除标记
     * @param status  是否启用
     * @return 维度定义列表
     */
    List<AnalyticsDimDef> findByEnvIdAndDeletedAndStatusOrderByDimKeyAsc(Long envId, Integer deleted, Boolean status);

    /**
     * 列出环境下全部未删除维度，按维度键升序。
     *
     * @param envId   环境 ID
     * @param deleted 删除标记
     * @return 维度定义列表
     */
    List<AnalyticsDimDef> findByEnvIdAndDeletedOrderByDimKeyAsc(Long envId, Integer deleted);
}
