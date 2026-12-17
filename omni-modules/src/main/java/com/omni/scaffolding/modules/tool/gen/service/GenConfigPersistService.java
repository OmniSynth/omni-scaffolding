package com.omni.scaffolding.modules.tool.gen.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import com.omni.scaffolding.common.util.JsonUtils;
import com.omni.scaffolding.modules.tool.gen.dto.GenConfigSummary;
import com.omni.scaffolding.modules.tool.gen.dto.GenTableConfig;
import com.omni.scaffolding.modules.tool.gen.entity.ToolGenConfig;
import com.omni.scaffolding.modules.tool.gen.repository.ToolGenConfigRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.util.List;
import java.util.Locale;

/**
 * 代码生成配置持久化（tool_gen_config）。
 */
@Service
@Profile("!test & !prod")
public class GenConfigPersistService {
    private final ToolGenConfigRepository repository;

    /**
     * 已保存配置列表。
     */
    @Transactional(readOnly = true)
    public List<GenConfigSummary> listSaved() {
        return repository.findByDeletedOrderByUpdatedAtDesc(0).stream().map(this::toSummary).toList();
    }

    /**
     * 按表名加载配置。
     */
    @Transactional(readOnly = true)
    public GenTableConfig load(String tableName) {
        ToolGenConfig row = repository.findByTableNameAndDeleted(requireTable(tableName), 0).orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "未找到已保存配置: " + tableName));
        return parseConfig(row.getConfigJson());
    }

    /**
     * 保存（按表名 upsert）。
     */
    @Transactional
    public GenConfigSummary save(GenTableConfig config) {
        if (config == null || !StringUtils.hasText(config.getTableName())) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "表名不能为空");
        }
        if (config.getColumns() == null || config.getColumns().isEmpty()) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "列配置不能为空");
        }
        String tableName = config.getTableName().trim();
        String tplType = normalizeTplType(config.getTplType());
        config.setTplType(tplType);
        ToolGenConfig row = repository.findByTableNameAndDeleted(tableName, 0).orElseGet(() -> {
            ToolGenConfig created = new ToolGenConfig();
            created.setId(IdGenerator.nextId());
            created.setTableName(tableName);
            created.setDeleted(0);
            return created;
        });
        row.setFunctionName(config.getFunctionName());
        row.setTplType(tplType);
        row.setConfigJson(JsonUtils.toJson(config));
        repository.saveAndFlush(row);
        return toSummary(row);
    }

    /**
     * 按表名逻辑删除。
     */
    @Transactional
    public void remove(String tableName) {
        ToolGenConfig row = repository.findByTableNameAndDeleted(requireTable(tableName), 0).orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "未找到已保存配置: " + tableName));
        row.setDeleted(1);
        repository.save(row);
    }

    /**
     * 持久化行转为列表摘要。
     */
    private GenConfigSummary toSummary(ToolGenConfig row) {
        GenConfigSummary s = new GenConfigSummary();
        s.setId(row.getId());
        s.setTableName(row.getTableName());
        s.setFunctionName(row.getFunctionName());
        s.setTplType(row.getTplType());
        s.setUpdatedAt(row.getUpdatedAt());
        return s;
    }

    /**
     * 反序列化配置 JSON；损坏时抛业务异常。
     */
    private GenTableConfig parseConfig(String json) {
        GenTableConfig config = JsonUtils.fromJson(json, GenTableConfig.class);
        if (config == null || config.getColumns() == null || config.getColumns().isEmpty()) {
            throw new BusinessException(ErrorCode.INTERNAL_ERROR, "配置 JSON 损坏");
        }
        return config;
    }

    /**
     * 校验并 trim 表名。
     */
    private static String requireTable(String tableName) {
        if (!StringUtils.hasText(tableName)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "表名不能为空");
        }
        return tableName.trim();
    }

    static String normalizeTplType(String tplType) {
        String t = StringUtils.hasText(tplType) ? tplType.trim().toLowerCase(Locale.ROOT) : "crud";
        if (!t.equals("crud") && !t.equals("tree") && !t.equals("master")) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "不支持的模板类型: " + tplType);
        }
        return t;
    }

    public GenConfigPersistService(final ToolGenConfigRepository repository) {
        this.repository = repository;
    }
}
