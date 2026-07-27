package com.omni.scaffolding.modules.analytics.repository;

import com.omni.scaffolding.modules.analytics.entity.AnalyticsAppKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * 环境-开放客户端绑定 JPA Repository。
 *
 * <p>上报鉴权时按 {@code openClientId} 反查 envId；同一客户端全局仅允许绑定一次。
 */
public interface AnalyticsAppKeyRepository extends JpaRepository<AnalyticsAppKey, Long> {

    /**
     * 按主键查询未删除（或指定删除标记）的绑定记录。
     *
     * @param id      绑定 ID
     * @param deleted 删除标记
     * @return 绑定实体
     */
    Optional<AnalyticsAppKey> findByIdAndDeleted(Long id, Integer deleted);

    /**
     * 按开放客户端 ID 查启用中的绑定（上报鉴权用）。
     *
     * @param openClientId 开放客户端 ID
     * @param deleted      删除标记
     * @param status       是否启用
     * @return 绑定实体
     */
    Optional<AnalyticsAppKey> findByOpenClientIdAndDeletedAndStatus(Long openClientId, Integer deleted, Boolean status);

    /**
     * 开放客户端是否已被绑定。
     *
     * @param openClientId 开放客户端 ID
     * @param deleted      删除标记
     * @return 是否存在
     */
    boolean existsByOpenClientIdAndDeleted(Long openClientId, Integer deleted);

    /**
     * 列出环境下全部未删除绑定，按 ID 升序。
     *
     * @param envId   环境 ID
     * @param deleted 删除标记
     * @return 绑定列表
     */
    List<AnalyticsAppKey> findByEnvIdAndDeletedOrderByIdAsc(Long envId, Integer deleted);
}
