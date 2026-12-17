package com.omni.scaffolding.modules.tool.gen.repository;

import com.omni.scaffolding.modules.tool.gen.entity.ToolGenConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * 代码生成配置仓储。
 */
public interface ToolGenConfigRepository extends JpaRepository<ToolGenConfig, Long> {

    /**
     * 按表名与删除标记查询配置。
     */
    Optional<ToolGenConfig> findByTableNameAndDeleted(String tableName, Integer deleted);

    /**
     * 按删除标记列出配置，最近更新优先。
     */
    List<ToolGenConfig> findByDeletedOrderByUpdatedAtDesc(Integer deleted);

    /**
     * 判断指定表名在未删除（或指定删除态）下是否已有配置。
     */
    boolean existsByTableNameAndDeleted(String tableName, Integer deleted);
}
