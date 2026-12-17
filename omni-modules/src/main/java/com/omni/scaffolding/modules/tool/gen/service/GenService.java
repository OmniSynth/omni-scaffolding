package com.omni.scaffolding.modules.tool.gen.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.modules.ops.dto.MysqlColumnView;
import com.omni.scaffolding.modules.ops.dto.MysqlTableDetailView;
import com.omni.scaffolding.modules.ops.dto.MysqlTableView;
import com.omni.scaffolding.modules.ops.service.MysqlOpsService;
import com.omni.scaffolding.modules.tool.gen.dto.GenColumnConfig;
import com.omni.scaffolding.modules.tool.gen.dto.GenEntityRef;
import com.omni.scaffolding.modules.tool.gen.dto.GenFileView;
import com.omni.scaffolding.modules.tool.gen.dto.GenTableConfig;
import com.omni.scaffolding.modules.tool.gen.support.GenEntityIntrospector;
import com.omni.scaffolding.modules.tool.gen.support.GenNaming;
import com.omni.scaffolding.modules.tool.gen.support.GenTemplateEngine;
import com.omni.scaffolding.modules.tool.gen.support.GenTypeMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 在线 CRUD 代码生成：表元数据 → 默认配置 → Freemarker 预览 / ZIP。
 */
@Service
@Profile("!test & !prod")
public class GenService {
    private static final Set<String> QUERY_TYPES = Set.of("NONE", "EQ", "LIKE", "BETWEEN", "IN", "GT", "LT");
    private final MysqlOpsService mysqlOpsService;
    private final GenTemplateEngine templateEngine;
    private final GenEntityIntrospector entityIntrospector;

    /**
     * 可生成的业务表列表（始终排除 {@code QRTZ_*}；可选隐藏 {@code sys_*}）。
     *
     * @param keyword       可选关键字
     * @param page          页码
     * @param size          每页条数
     * @param hideSysTables 是否隐藏 {@code sys_*}，默认 {@code true}
     * @return 分页表列表
     */
    public PageResult<MysqlTableView> listTables(String keyword, Long page, Long size, Boolean hideSysTables) {
        boolean hideSys = hideSysTables == null || hideSysTables;
        return mysqlOpsService.listTables(keyword, page, size, true, hideSys);
    }

    /**
     * 按表构建默认生成配置。
     *
     * @param tableName 表名
     * @return 默认配置
     */
    public GenTableConfig defaultConfig(String tableName) {
        MysqlTableDetailView detail = mysqlOpsService.tableDetail(tableName);
        MysqlTableView table = detail.getTable();
        String name = table != null ? table.getName() : tableName;
        GenTableConfig cfg = new GenTableConfig();
        cfg.setTableName(name);
        cfg.setTableComment(table != null && StringUtils.hasText(table.getComment()) ? table.getComment() : name);
        cfg.setTplType("crud");
        cfg.setModuleName("system");
        cfg.setBusinessName(GenNaming.toBusinessName(name));
        cfg.setClassName(GenNaming.toClassName(name));
        cfg.setFunctionName(cfg.getTableComment());
        cfg.setPackageName("com.omni.scaffolding.modules.system");
        String biz = cfg.getBusinessName();
        cfg.setApiResource(biz + "s");
        cfg.setPermissionPrefix("system:" + biz);
        cfg.setAuthor("omni");
        cfg.setMenuParentId(200L);
        cfg.setMenuIdStart(5000L);
        cfg.setMenuSort(99);
        List<GenColumnConfig> columns = new ArrayList<>();
        boolean hasDeleted = false;
        boolean extendsAudit = false;
        String pkField = "id";
        String pkJavaType = "Long";
        String pkColumn = "id";
        for (MysqlColumnView col : detail.getColumns()) {
            GenColumnConfig c = new GenColumnConfig();
            c.setColumnName(col.getName());
            c.setColumnType(col.getType());
            c.setColumnComment(StringUtils.hasText(col.getComment()) ? col.getComment() : col.getName());
            c.setJavaField(GenNaming.toCamel(col.getName(), false));
            c.setJavaType(GenTypeMapper.toJavaType(col.getType()));
            boolean pk = "PRI".equalsIgnoreCase(col.getColumnKey());
            c.setPk(pk);
            c.setIncrement(col.getExtra() != null && col.getExtra().toLowerCase(Locale.ROOT).contains("auto_increment"));
            c.setNullable(!"NO".equalsIgnoreCase(col.getNullable()));
            c.setAudit(GenTypeMapper.isAudit(col.getName()));
            c.setLogicDelete(GenTypeMapper.isLogicDelete(col.getName()));
            c.setQueryType(GenTypeMapper.defaultQueryType(col.getName(), col.getType(), pk));
            c.setList(!c.isLogicDelete() && !c.isAudit());
            c.setForm(!pk && !c.isAudit() && !c.isLogicDelete() && !c.isIncrement());
            c.setRequired(c.isForm() && !c.isNullable());
            if (c.isLogicDelete()) {
                hasDeleted = true;
                c.setList(false);
                c.setForm(false);
                c.setQueryType("NONE");
            }
            if (c.isAudit()) {
                extendsAudit = true;
                c.setList("created_at".equalsIgnoreCase(col.getName()) || "updated_at".equalsIgnoreCase(col.getName()));
                c.setForm(false);
                c.setQueryType("NONE");
            }
            if (pk) {
                pkField = c.getJavaField();
                pkJavaType = c.getJavaType();
                pkColumn = c.getColumnName();
                c.setList(true);
                c.setForm(false);
            }
            columns.add(c);
        }
        cfg.setColumns(columns);
        cfg.setHasDeleted(hasDeleted);
        cfg.setExtendsAudit(extendsAudit);
        cfg.setPkField(pkField);
        cfg.setPkJavaType(pkJavaType);
        cfg.setPkColumn(pkColumn);
        // 常见树字段默认推断
        columns.stream().filter(c -> "parentId".equals(c.getJavaField()) || "parent_id".equalsIgnoreCase(c.getColumnName())).findFirst().ifPresent(c -> cfg.setTreeParentField(c.getJavaField()));
        columns.stream().filter(c -> "name".equals(c.getJavaField()) || "title".equals(c.getJavaField())).findFirst().ifPresent(c -> cfg.setTreeLabelField(c.getJavaField()));
        return cfg;
    }

    /**
     * 可反向生成的 Entity 列表。
     */
    public List<GenEntityRef> listEntities() {
        return entityIntrospector.listEntities();
    }

    /**
     * 从 Entity 反推默认配置。
     */
    public GenTableConfig configFromEntity(String className) {
        return entityIntrospector.fromEntity(className);
    }

    /**
     * 预览全部生成文件。
     *
     * @param config 表配置
     * @return 文件列表
     */
    public List<GenFileView> preview(GenTableConfig config) {
        return renderAll(normalize(config)).entrySet().stream().map(e -> new GenFileView(e.getKey(), e.getValue())).toList();
    }

    /**
     * 打包 ZIP。
     *
     * @param config 表配置
     * @return zip 字节
     */
    public byte[] downloadZip(GenTableConfig config) {
        Map<String, String> files = renderAll(normalize(config));
        try (
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ZipOutputStream zos = new ZipOutputStream(baos)) {
            for (Map.Entry<String, String> e : files.entrySet()) {
                zos.putNextEntry(new ZipEntry(e.getKey()));
                zos.write(e.getValue().getBytes(java.nio.charset.StandardCharsets.UTF_8));
                zos.closeEntry();
            }
            zos.finish();
            return baos.toByteArray();
        } catch (Exception ex) {
            throw new BusinessException(ErrorCode.INTERNAL_ERROR, "打包 ZIP 失败: " + ex.getMessage());
        }
    }

    /**
     * 校验列/模板并补全业务名、权限前缀等默认值。
     */
    private GenTableConfig normalize(GenTableConfig config) {
        if (config == null || !StringUtils.hasText(config.getTableName())) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "表名不能为空");
        }
        if (config.getColumns() == null || config.getColumns().isEmpty()) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "列配置不能为空");
        }
        config.getColumns().forEach(column -> {
            column.setDictType(StringUtils.hasText(column.getDictType()) ? column.getDictType().trim() : null);
            String qt = StringUtils.hasText(column.getQueryType()) ? column.getQueryType().trim().toUpperCase(Locale.ROOT) : "NONE";
            if (!QUERY_TYPES.contains(qt)) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "不支持的查询方式: " + column.getQueryType());
            }
            column.setQueryType(qt);
        });
        config.getColumns().stream().map(GenColumnConfig::getDictType).filter(StringUtils::hasText).filter(type -> !type.matches("[A-Za-z0-9_.:-]+")).findFirst().ifPresent(type -> {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "字典类型编码包含非法字符: " + type);
        });
        boolean hasDeleted = config.getColumns().stream().anyMatch(GenColumnConfig::isLogicDelete);
        boolean extendsAudit = config.getColumns().stream().anyMatch(GenColumnConfig::isAudit);
        config.setHasDeleted(hasDeleted);
        config.setExtendsAudit(extendsAudit);
        config.getColumns().stream().filter(GenColumnConfig::isPk).findFirst().ifPresent(pk -> {
            config.setPkField(pk.getJavaField());
            config.setPkJavaType(pk.getJavaType());
            config.setPkColumn(pk.getColumnName());
        });
        if (!StringUtils.hasText(config.getPackageName())) {
            config.setPackageName("com.omni.scaffolding.modules." + config.getModuleName());
        }
        if (!StringUtils.hasText(config.getApiResource())) {
            config.setApiResource(config.getBusinessName() + "s");
        }
        String tplType = GenConfigPersistService.normalizeTplType(config.getTplType());
        config.setTplType(tplType);
        if ("tree".equals(tplType)) {
            if (!StringUtils.hasText(config.getTreeParentField())) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "树模板需配置 treeParentField");
            }
            if (!StringUtils.hasText(config.getTreeLabelField())) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "树模板需配置 treeLabelField");
            }
        }
        if ("master".equals(tplType)) {
            if (!StringUtils.hasText(config.getSubTableName()) || !StringUtils.hasText(config.getSubBusinessName()) || !StringUtils.hasText(config.getSubClassName()) || !StringUtils.hasText(config.getSubFkField()) || config.getSubColumns() == null || config.getSubColumns().isEmpty()) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "主子表模板需配置子表名/业务名/类名/外键/列");
            }
            if (!StringUtils.hasText(config.getSubFunctionName())) {
                config.setSubFunctionName(config.getSubClassName());
            }
            if (!StringUtils.hasText(config.getSubFkColumn())) {
                config.setSubFkColumn(toSnake(config.getSubFkField()));
            }
            config.getSubColumns().forEach(column -> {
                column.setDictType(StringUtils.hasText(column.getDictType()) ? column.getDictType().trim() : null);
                String qt = StringUtils.hasText(column.getQueryType()) ? column.getQueryType().trim().toUpperCase(Locale.ROOT) : "NONE";
                if (!QUERY_TYPES.contains(qt)) {
                    throw new BusinessException(ErrorCode.BAD_REQUEST, "子表不支持的查询方式: " + column.getQueryType());
                }
                column.setQueryType(qt);
            });
            GenColumnConfig subPk = config.getSubColumns().stream()
                    .filter(GenColumnConfig::isPk)
                    .findFirst()
                    .orElse(null);
            if (subPk == null) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "主子表子表需配置主键列");
            }
            if (!"Long".equals(subPk.getJavaType())) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "主子表 MVP 要求子表主键 Java 类型为 Long");
            }
            if (!StringUtils.hasText(subPk.getJavaField())) {
                throw new BusinessException(ErrorCode.BAD_REQUEST, "主子表子表主键字段名不能为空");
            }
        }
        return config;
    }

    /**
     * 按模板类型渲染全部前后端文件，返回相对路径 → 内容。
     */
    private Map<String, String> renderAll(GenTableConfig config) {
        Map<String, Object> model = buildModel(config);
        String pkgPath = config.getPackageName().replace('.', '/');
        String module = config.getModuleName();
        String className = config.getClassName();
        String biz = config.getBusinessName();
        String functionCamel = GenNaming.toCamel(biz, true);
        String tplType = config.getTplType();
        boolean tree = "tree".equals(tplType);
        boolean master = "master".equals(tplType);
        Map<String, String> files = new LinkedHashMap<>();
        files.put("java/" + pkgPath + "/entity/" + className + ".java", templateEngine.render("entity.java.ftl", model));
        files.put("java/" + pkgPath + "/repository/" + className + "Repository.java", templateEngine.render("repository.java.ftl", model));
        files.put("java/" + pkgPath + "/mapper/" + className + "QueryMapper.java", templateEngine.render(tree ? "tree-mapper.java.ftl" : "mapper.java.ftl", model));
        files.put("resources/mapper/" + module + "/" + className + "QueryMapper.xml", templateEngine.render(tree ? "tree-mapper.xml.ftl" : "mapper.xml.ftl", model));
        String dtoPkg = "dto/" + biz + "/";
        files.put("java/" + pkgPath + "/" + dtoPkg + functionCamel + "View.java", templateEngine.render(tree ? "tree-view.java.ftl" : "view.java.ftl", model));
        files.put("java/" + pkgPath + "/" + dtoPkg + functionCamel + "SaveRequest.java", templateEngine.render(master ? "master-saveRequest.java.ftl" : "saveRequest.java.ftl", model));
        files.put("java/" + pkgPath + "/dto/excel/" + functionCamel + "ExportRow.java", templateEngine.render("exportRow.java.ftl", model));
        files.put("java/" + pkgPath + "/service/" + functionCamel + "Service.java", templateEngine.render(tree ? "tree-service.java.ftl" : (master ? "master-service.java.ftl" : "service.java.ftl"), model));
        files.put("java/" + pkgPath + "/controller/" + functionCamel + "Controller.java", templateEngine.render(tree ? "tree-controller.java.ftl" : (master ? "master-controller.java.ftl" : "controller.java.ftl"), model));
        files.put("omni-web/src/api/" + module + "/" + biz + ".ts", templateEngine.render(tree ? "tree-api.ts.ftl" : (master ? "master-api.ts.ftl" : "api.ts.ftl"), model));
        files.put("omni-web/src/views/" + module + "/" + biz + "/index.vue", templateEngine.render(tree ? "tree-index.vue.ftl" : (master ? "master-index.vue.ftl" : "index.vue.ftl"), model));
        if (master) {
            String subBiz = config.getSubBusinessName();
            String subCamel = GenNaming.toCamel(subBiz, true);
            String subClass = config.getSubClassName();
            files.put("java/" + pkgPath + "/entity/" + subClass + ".java", templateEngine.render("sub-entity.java.ftl", model));
            files.put("java/" + pkgPath + "/repository/" + subClass + "Repository.java", templateEngine.render("sub-repository.java.ftl", model));
            files.put("java/" + pkgPath + "/mapper/" + subClass + "QueryMapper.java", templateEngine.render("sub-mapper.java.ftl", model));
            files.put("resources/mapper/" + module + "/" + subClass + "QueryMapper.xml", templateEngine.render("sub-mapper.xml.ftl", model));
            files.put("java/" + pkgPath + "/dto/" + subBiz + "/" + subCamel + "View.java", templateEngine.render("sub-view.java.ftl", model));
            files.put("java/" + pkgPath + "/dto/" + subBiz + "/" + subCamel + "SaveRequest.java", templateEngine.render("sub-saveRequest.java.ftl", model));
        }
        files.put("omni-web/src/router.snippet.ts", templateEngine.render("router.snippet.ts.ftl", model));
        files.put("omni-web/src/types.snippet.ts", templateEngine.render("types.snippet.ts.ftl", model));
        files.put("sql/menu.sql", templateEngine.render("menu.sql.ftl", model));
        files.put("README_GEN.md", templateEngine.render("README_GEN.md.ftl", model));
        return files;
    }

    /**
     * 驼峰字段名转下划线列名。
     */
    private static String toSnake(String camel) {
        if (!StringUtils.hasText(camel)) {
            return camel;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < camel.length(); i++) {
            char ch = camel.charAt(i);
            if (Character.isUpperCase(ch)) {
                if (i > 0) {
                    sb.append('_');
                }
                sb.append(Character.toLowerCase(ch));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    /**
     * 构建 FreeMarker 模板模型（列分组、权限、API 路径等）。
     */
    private Map<String, Object> buildModel(GenTableConfig config) {
        Map<String, Object> model = new LinkedHashMap<>();
        model.put("cfg", config);
        model.put("functionCamel", GenNaming.toCamel(config.getBusinessName(), true));
        model.put("functionCamelLower", GenNaming.toCamel(config.getBusinessName(), false));
        model.put("dtoPackage", config.getPackageName() + ".dto." + config.getBusinessName());
        model.put("apiPath", "/api/" + config.getModuleName() + "/" + config.getApiResource());
        model.put("apiBase", "/" + config.getModuleName() + "/" + config.getApiResource());
        model.put("perm", config.getPermissionPrefix());
        model.put("queryColumns", config.getColumns().stream().filter(c -> c.getQueryType() != null && !"NONE".equalsIgnoreCase(c.getQueryType())).toList());
        model.put("listColumns", config.getColumns().stream().filter(GenColumnConfig::isList).toList());
        model.put("formColumns", config.getColumns().stream().filter(GenColumnConfig::isForm).toList());
        model.put("viewColumns", config.getColumns().stream().filter(c -> !c.isLogicDelete()).toList());
        model.put("exportColumns", config.getColumns().stream().filter(c -> !c.isLogicDelete() && (c.isList() || c.isPk())).toList());
        List<GenColumnConfig> dictColumns = config.getColumns().stream().filter(c -> StringUtils.hasText(c.getDictType())).toList();
        model.put("dictColumns", dictColumns);
        model.put("hasDictColumns", !dictColumns.isEmpty());
        List<String> dictTypes = dictColumns.stream().map(GenColumnConfig::getDictType).distinct().toList();
        model.put("dictTypes", dictTypes);
        boolean hasInQuery = config.getColumns().stream().anyMatch(c -> "IN".equalsIgnoreCase(c.getQueryType()));
        model.put("hasInQuery", hasInQuery);
        // 继承审计基类时，实体不再重复声明 created_at/updated_at/version
        List<GenColumnConfig> entityCols = new ArrayList<>();
        for (GenColumnConfig c : config.getColumns()) {
            if (config.isExtendsAudit() && c.isAudit()) {
                continue;
            }
            entityCols.add(c);
        }
        model.put("entityColumns", entityCols);
        boolean needBigDecimal = config.getColumns().stream().anyMatch(c -> "BigDecimal".equals(c.getJavaType()));
        boolean needInstant = config.getColumns().stream().anyMatch(c -> "Instant".equals(c.getJavaType()));
        model.put("needBigDecimal", needBigDecimal);
        model.put("needInstant", needInstant);
        model.put("menuId", config.getMenuIdStart());
        model.put("menuQueryId", config.getMenuIdStart() + 1);
        model.put("menuAddId", config.getMenuIdStart() + 2);
        model.put("menuEditId", config.getMenuIdStart() + 3);
        model.put("menuRemoveId", config.getMenuIdStart() + 4);
        model.put("menuExportId", config.getMenuIdStart() + 5);
        model.put("componentPath", config.getModuleName() + "/" + config.getBusinessName() + "/index");
        model.put("routePath", config.getModuleName() + "/" + config.getBusinessName());
        model.put("isTree", "tree".equals(config.getTplType()));
        model.put("isMaster", "master".equals(config.getTplType()));
        if ("master".equals(config.getTplType())) {
            String subBiz = config.getSubBusinessName();
            model.put("subCamel", GenNaming.toCamel(subBiz, true));
            model.put("subCamelLower", GenNaming.toCamel(subBiz, false));
            model.put("subDtoPackage", config.getPackageName() + ".dto." + subBiz);
            model.put("subFormColumns", config.getSubColumns().stream().filter(GenColumnConfig::isForm).toList());
            model.put("subListColumns", config.getSubColumns().stream().filter(GenColumnConfig::isList).toList());
            model.put("subViewColumns", config.getSubColumns().stream().filter(c -> !c.isLogicDelete()).toList());
            GenColumnConfig subPk = config.getSubColumns().stream()
                    .filter(GenColumnConfig::isPk)
                    .findFirst()
                    .orElseThrow();
            model.put("subPkField", subPk.getJavaField());
            model.put("subPkJavaType", subPk.getJavaType());
            model.put("subPkColumn", subPk.getColumnName());
            boolean subHasDeleted = config.getSubColumns().stream().anyMatch(GenColumnConfig::isLogicDelete);
            model.put("subHasDeleted", subHasDeleted);
            List<GenColumnConfig> subEntityCols = new ArrayList<>();
            for (GenColumnConfig c : config.getSubColumns()) {
                if (config.isExtendsAudit() && c.isAudit()) {
                    continue;
                }
                subEntityCols.add(c);
            }
            model.put("subEntityColumns", subEntityCols);
            boolean subNeedBigDecimal = config.getSubColumns().stream().anyMatch(c -> "BigDecimal".equals(c.getJavaType()));
            boolean subNeedInstant = config.getSubColumns().stream().anyMatch(c -> "Instant".equals(c.getJavaType()));
            model.put("subNeedBigDecimal", subNeedBigDecimal);
            model.put("subNeedInstant", subNeedInstant);
            model.put("needBigDecimal", needBigDecimal || subNeedBigDecimal);
            model.put("needInstant", needInstant || subNeedInstant);
        }
        return model;
    }

    public GenService(final MysqlOpsService mysqlOpsService, final GenTemplateEngine templateEngine, final GenEntityIntrospector entityIntrospector) {
        this.mysqlOpsService = mysqlOpsService;
        this.templateEngine = templateEngine;
        this.entityIntrospector = entityIntrospector;
    }
}
