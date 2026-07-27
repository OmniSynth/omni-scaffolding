package com.omni.scaffolding.modules.analytics.repository;

import com.omni.scaffolding.modules.analytics.entity.AnalyticsEventDef;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * 事件字典 JPA Repository。
 *
 * <p>负责环境内事件名登记与唯一性校验。
 */
public interface AnalyticsEventDefRepository extends JpaRepository<AnalyticsEventDef, Long> {

    /**
     * 按主键查询未删除（或指定删除标记）的事件定义。
     *
     * @param id      事件定义 ID
     * @param deleted 删除标记
     * @return 事件定义实体
     */
    Optional<AnalyticsEventDef> findByIdAndDeleted(Long id, Integer deleted);

    /**
     * 同一环境下事件名是否已存在。
     *
     * @param envId     环境 ID
     * @param eventName 事件名
     * @param deleted   删除标记
     * @return 是否存在
     */
    boolean existsByEnvIdAndEventNameAndDeleted(Long envId, String eventName, Integer deleted);

    /**
     * 列出环境下全部未删除事件定义，按事件名升序。
     *
     * @param envId   环境 ID
     * @param deleted 删除标记
     * @return 事件定义列表
     */
    List<AnalyticsEventDef> findByEnvIdAndDeletedOrderByEventNameAsc(Long envId, Integer deleted);
}
