package com.omni.scaffolding.modules.tool.gen.support;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
import com.omni.scaffolding.modules.tool.gen.dto.GenColumnConfig;
import com.omni.scaffolding.modules.tool.gen.dto.GenEntityRef;
import com.omni.scaffolding.modules.tool.gen.dto.GenTableConfig;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.context.annotation.Profile;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.stereotype.Component;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * 从 classpath 上的 JPA Entity 推断 {@link GenTableConfig}（不生成 Entity 文件）。
 */
@Component
@Profile("!test & !prod")
public class GenEntityIntrospector {

    private static final List<String> SCAN_BASES = List.of(
            "com.omni.scaffolding.modules.system.entity",
            "com.omni.scaffolding.modules.ops.entity"
    );

    /**
     * 可反向生成的 Entity 列表（排除复合主键）。
     */
    public List<GenEntityRef> listEntities() {
        List<GenEntityRef> refs = new ArrayList<>();
        for (Class<?> type : scanEntityClasses()) {
            if (type.isAnnotationPresent(IdClass.class)) {
                continue;
            }
            Table table = type.getAnnotation(Table.class);
            String tableName = table != null && StringUtils.hasText(table.name())
                    ? table.name()
                    : toSnake(type.getSimpleName());
            String module = resolveModule(type.getName());
            if (module == null) {
                continue;
            }
            refs.add(new GenEntityRef(type.getName(), type.getSimpleName(), tableName, module));
        }
        refs.sort(Comparator.comparing(GenEntityRef::getTableName));
        return refs;
    }

    /**
     * 按全限定类名构建默认生成配置。
     */
    public GenTableConfig fromEntity(String className) {
        if (!StringUtils.hasText(className)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "实体类名不能为空");
        }
        Class<?> type;
        try {
            type = ClassUtils.forName(className.trim(), ClassUtils.getDefaultClassLoader());
        } catch (ClassNotFoundException ex) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "实体不存在: " + className);
        }
        if (!type.isAnnotationPresent(Entity.class)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "不是 JPA Entity: " + className);
        }
        if (type.isAnnotationPresent(IdClass.class)) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "暂不支持复合主键实体");
        }
        String module = resolveModule(type.getName());
        if (module == null) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "仅支持 system/ops 包下实体");
        }

        Table table = type.getAnnotation(Table.class);
        String tableName = table != null && StringUtils.hasText(table.name())
                ? table.name()
                : toSnake(type.getSimpleName());
        String business = GenNaming.toBusinessName(tableName);
        GenTableConfig cfg = new GenTableConfig();
        cfg.setTableName(tableName);
        cfg.setTableComment(type.getSimpleName());
        cfg.setTplType("crud");
        cfg.setModuleName(module);
        cfg.setBusinessName(business);
        cfg.setApiResource(business + "s");
        cfg.setClassName(type.getSimpleName());
        cfg.setFunctionName(type.getSimpleName());
        cfg.setPackageName("com.omni.scaffolding.modules." + module);
        cfg.setPermissionPrefix(module + ":" + business);
        cfg.setAuthor("omni");
        cfg.setMenuParentId(200L);
        cfg.setMenuIdStart(5000L);
        cfg.setMenuSort(99);
        cfg.setExtendsAudit(BaseAuditableEntity.class.isAssignableFrom(type));

        List<GenColumnConfig> columns = new ArrayList<>();
        boolean hasDeleted = false;
        String pkField = "id";
        String pkJavaType = "Long";
        String pkColumn = "id";

        for (Field field : collectFields(type)) {
            if (Modifier.isStatic(field.getModifiers()) || field.isAnnotationPresent(Transient.class)) {
                continue;
            }
            // 审计基类字段：仍写入列配置标记，实体模板可跳过重复声明
            GenColumnConfig c = new GenColumnConfig();
            String javaField = field.getName();
            Column colAnn = field.getAnnotation(Column.class);
            String columnName = colAnn != null && StringUtils.hasText(colAnn.name())
                    ? colAnn.name()
                    : toSnake(javaField);
            c.setColumnName(columnName);
            c.setColumnComment(javaField);
            c.setJavaField(javaField);
            c.setJavaType(toJavaTypeName(field.getType()));
            c.setColumnType(guessColumnType(c.getJavaType()));
            boolean pk = field.isAnnotationPresent(Id.class);
            c.setPk(pk);
            c.setNullable(colAnn == null || colAnn.nullable());
            c.setIncrement(false);
            c.setAudit(GenTypeMapper.isAudit(columnName) || isAuditBaseField(javaField));
            c.setLogicDelete(GenTypeMapper.isLogicDelete(columnName) || "deleted".equals(javaField));
            c.setQueryType(GenTypeMapper.defaultQueryType(columnName, c.getColumnType(), pk));
            c.setList(!c.isLogicDelete() && !c.isAudit());
            c.setForm(!pk && !c.isAudit() && !c.isLogicDelete());
            c.setRequired(c.isForm() && !c.isNullable());
            if (c.isLogicDelete()) {
                hasDeleted = true;
                c.setList(false);
                c.setForm(false);
                c.setQueryType("NONE");
            }
            if (c.isAudit()) {
                c.setForm(false);
                if (!"createdAt".equals(javaField) && !"updatedAt".equals(javaField)
                        && !"created_at".equalsIgnoreCase(columnName) && !"updated_at".equalsIgnoreCase(columnName)) {
                    c.setList(false);
                    c.setQueryType("NONE");
                }
            }
            if (pk) {
                pkField = javaField;
                pkJavaType = c.getJavaType();
                pkColumn = columnName;
                c.setList(true);
                c.setForm(false);
            }
            columns.add(c);
        }
        cfg.setColumns(columns);
        cfg.setHasDeleted(hasDeleted);
        cfg.setPkField(pkField);
        cfg.setPkJavaType(pkJavaType);
        cfg.setPkColumn(pkColumn);
        return cfg;
    }

    private Set<Class<?>> scanEntityClasses() {
        ClassPathScanningCandidateComponentProvider scanner =
                new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(Entity.class));
        Set<Class<?>> types = new LinkedHashSet<>();
        ClassLoader cl = ClassUtils.getDefaultClassLoader();
        for (String base : SCAN_BASES) {
            scanner.findCandidateComponents(base).forEach(bd -> {
                try {
                    types.add(ClassUtils.forName(bd.getBeanClassName(), cl));
                } catch (ClassNotFoundException ignored) {
                    // skip
                }
            });
        }
        return types;
    }

    /**
     * 收集本类及父类声明字段（不含 Object）。
     */
    private static List<Field> collectFields(Class<?> type) {
        List<Field> fields = new ArrayList<>();
        Class<?> cur = type;
        while (cur != null && cur != Object.class) {
            for (Field f : cur.getDeclaredFields()) {
                fields.add(f);
            }
            cur = cur.getSuperclass();
        }
        return fields;
    }

    /**
     * 从全限定名解析 {@code system}/{@code ops} 模块名；其它返回 null。
     */
    private static String resolveModule(String fqcn) {
        String prefix = "com.omni.scaffolding.modules.";
        if (!fqcn.startsWith(prefix)) {
            return null;
        }
        String rest = fqcn.substring(prefix.length());
        int dot = rest.indexOf('.');
        if (dot <= 0) {
            return null;
        }
        String module = rest.substring(0, dot);
        if ("system".equals(module) || "ops".equals(module)) {
            return module;
        }
        return null;
    }

    /**
     * 是否审计基类字段（createdAt / updatedAt / version）。
     */
    private static boolean isAuditBaseField(String javaField) {
        return "createdAt".equals(javaField) || "updatedAt".equals(javaField) || "version".equals(javaField);
    }

    /**
     * 将 Java 类型映射为生成器用简单类型名。
     */
    private static String toJavaTypeName(Class<?> type) {
        if (type == Long.class || type == long.class) {
            return "Long";
        }
        if (type == Integer.class || type == int.class) {
            return "Integer";
        }
        if (type == Boolean.class || type == boolean.class) {
            return "Boolean";
        }
        if (type == BigDecimal.class || type == Double.class || type == double.class
                || type == Float.class || type == float.class) {
            return "BigDecimal";
        }
        if (type == Instant.class || type == LocalDateTime.class || type == LocalDate.class) {
            return "Instant";
        }
        if (type == String.class) {
            return "String";
        }
        return "String";
    }

    /**
     * 按 Java 类型猜测默认列类型。
     */
    private static String guessColumnType(String javaType) {
        return switch (javaType) {
            case "Long" -> "bigint";
            case "Integer" -> "int";
            case "Boolean" -> "tinyint(1)";
            case "BigDecimal" -> "decimal(18,2)";
            case "Instant" -> "datetime(3)";
            default -> "varchar(255)";
        };
    }

    /**
     * 驼峰名转下划线。
     */
    private static String toSnake(String name) {
        if (!StringUtils.hasText(name)) {
            return name;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);
            if (Character.isUpperCase(ch)) {
                if (i > 0) {
                    sb.append('_');
                }
                sb.append(Character.toLowerCase(ch));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString().toLowerCase(Locale.ROOT);
    }
}
