package com.omni.scaffolding.modules.tool.gen.repository;

import com.omni.scaffolding.modules.tool.gen.entity.ToolGenConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * 代码生成配置仓储。
 */
public interface ToolGenConfigRepository extends JpaRepository<ToolGenConfig, Long> {

    Optional<ToolGenConfig> findByTableNameAndDeleted(String tableName, Integer deleted);

    List<ToolGenConfig> findByDeletedOrderByUpdatedAtDesc(Integer deleted);

    boolean existsByTableNameAndDeleted(String tableName, Integer deleted);
}
