package com.omni.scaffolding.modules.tool.gen;

import com.omni.scaffolding.modules.ops.service.MysqlOpsService;
import com.omni.scaffolding.modules.tool.gen.dto.GenColumnConfig;
import com.omni.scaffolding.modules.tool.gen.dto.GenFileView;
import com.omni.scaffolding.modules.tool.gen.dto.GenTableConfig;
import com.omni.scaffolding.modules.tool.gen.service.GenService;
import com.omni.scaffolding.modules.tool.gen.support.GenEntityIntrospector;
import com.omni.scaffolding.modules.tool.gen.support.GenTemplateEngine;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.zip.ZipInputStream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

/**
 * 不连库：用手写配置走通预览 / ZIP，并核对 BETWEEN、字典、规范对齐产物。
 */
class GenServiceSmokeTest {

    @Test
    void previewAndZipContainBetweenQuery() throws Exception {
        GenService service = new GenService(mock(MysqlOpsService.class), new GenTemplateEngine(),
                mock(GenEntityIntrospector.class));
        GenTableConfig cfg = sampleConfig();

        List<GenFileView> files = service.preview(cfg);
        assertFalse(files.isEmpty());
        Map<String, String> byPath = files.stream()
                .collect(Collectors.toMap(GenFileView::getPath, GenFileView::getContent, (a, b) -> a));

        assertTrue(byPath.keySet().stream().anyMatch(p -> p.contains("/dto/notice/NoticeView.java")));
        assertTrue(byPath.keySet().stream().anyMatch(p -> p.contains("/dto/excel/NoticeExportRow.java")));
        assertTrue(byPath.containsKey("omni-web/src/router.snippet.ts"));
        assertTrue(byPath.containsKey("omni-web/src/types.snippet.ts"));

        String xml = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("QueryMapper.xml"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(xml.contains("created_at &gt;= #{createdAtFrom}") || xml.contains("created_at >= #{createdAtFrom}")
                || xml.contains("AND created_at &gt;= #{createdAtFrom}"));
        assertTrue(xml.contains("createdAtFrom"));
        assertTrue(xml.contains("createdAtTo"));
        assertTrue(xml.contains("title LIKE CONCAT"));
        assertTrue(xml.contains("foreach collection=\"status\""));
        assertTrue(xml.contains("AND sort &gt;") || xml.contains("AND sort >"));
        assertTrue(xml.contains("dto.notice.NoticeView"));

        String vue = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("index.vue"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(vue.contains("datetimerange"));
        assertTrue(vue.contains("createdAtRange"));
        assertTrue(vue.contains("createdAtFrom"));
        assertTrue(vue.contains("DictTag"));
        assertTrue(vue.contains("useDict"));
        assertTrue(vue.contains("exportNotices"));
        assertTrue(vue.contains("type-code=\"sys_normal_disable\""));
        assertTrue(vue.contains("multiple"));
        assertTrue(vue.contains("（大于）") || vue.contains("sort"));

        String mapperJava = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("QueryMapper.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(mapperJava.contains("createdAtFrom"));
        assertTrue(mapperJava.contains("createdAtTo"));
        assertTrue(mapperJava.contains("List<String> status"));
        assertTrue(mapperJava.contains("dto.notice.NoticeView"));

        String viewJava = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("NoticeView.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(viewJava.contains("package com.omni.scaffolding.modules.system.dto.notice"));
        assertTrue(viewJava.contains("@DictText(\"sys_normal_disable\")"));

        String controller = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("NoticeController.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertFalse(controller.contains("@Tag"));
        assertFalse(controller.contains("@Operation"));
        assertTrue(controller.contains("@RepeatSubmit"));
        assertTrue(controller.contains("/export"));
        assertTrue(controller.contains("@RequestMapping(\"/api/system/notices\")"));

        String apiTs = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("/notice.ts"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(apiTs.contains("statusText?: string"));
        assertTrue(apiTs.contains("const BASE = '/system/notices'"));
        assertTrue(apiTs.contains("exportNotices"));

        String menuSql = byPath.get("sql/menu.sql");
        assertNotNull(menuSql);
        assertTrue(menuSql.contains(":export"));

        byte[] zip = service.downloadZip(cfg);
        assertNotNull(zip);
        assertTrue(zip.length > 100);
        try (ZipInputStream zis = new ZipInputStream(new java.io.ByteArrayInputStream(zip))) {
            assertNotNull(zis.getNextEntry());
        }
    }

    @Test
    void treePreviewContainsTreeApi() {
        GenService service = new GenService(mock(MysqlOpsService.class), new GenTemplateEngine(),
                mock(GenEntityIntrospector.class));
        GenTableConfig cfg = sampleConfig();
        cfg.setTplType("tree");
        cfg.setTreeParentField("parentId");
        cfg.setTreeLabelField("title");
        List<GenColumnConfig> cols = new java.util.ArrayList<>(cfg.getColumns());
        cols.add(1, col("parent_id", "bigint", "父级", "parentId", "Long", false, false, false, true, true, true, "NONE", false, false));
        cfg.setColumns(cols);

        Map<String, String> byPath = service.preview(cfg).stream()
                .collect(Collectors.toMap(GenFileView::getPath, GenFileView::getContent, (a, b) -> a));
        String serviceJava = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("NoticeService.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(serviceJava.contains("buildTree"));
        assertTrue(serviceJava.contains("listAll"));
        assertTrue(serviceJava.contains("isDescendantOf"));
        assertTrue(serviceJava.contains("父节点不能是自己的下级"));
        String vue = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("index.vue"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(vue.contains("tree-props") || vue.contains("children"));
        assertTrue(vue.contains("fetchNoticeTree"));
        String readme = byPath.get("README_GEN.md");
        assertNotNull(readme);
        assertTrue(readme.contains("树表"));
    }

    @Test
    void masterPreviewContainsSubEntityAndChildren() {
        GenService service = new GenService(mock(MysqlOpsService.class), new GenTemplateEngine(),
                mock(GenEntityIntrospector.class));
        GenTableConfig cfg = sampleConfig();
        cfg.setTplType("master");
        cfg.setSubTableName("sys_notice_item");
        cfg.setSubBusinessName("noticeItem");
        cfg.setSubClassName("SysNoticeItem");
        cfg.setSubFunctionName("通知明细");
        cfg.setSubFkField("noticeId");
        cfg.setSubFkColumn("notice_id");
        cfg.setSubColumns(List.of(
                col("id", "bigint", "主键", "id", "Long", true, false, false, true, false, false, "NONE", false, false),
                col("notice_id", "bigint", "通知ID", "noticeId", "Long", false, false, false, true, false, false, "NONE", false, false),
                col("content", "varchar(256)", "内容", "content", "String", false, false, false, true, true, true, "NONE", false, false)
        ));

        Map<String, String> byPath = service.preview(cfg).stream()
                .collect(Collectors.toMap(GenFileView::getPath, GenFileView::getContent, (a, b) -> a));
        assertTrue(byPath.keySet().stream().anyMatch(p -> p.endsWith("SysNoticeItem.java")));
        assertTrue(byPath.keySet().stream().anyMatch(p -> p.contains("/dto/noticeItem/")));
        String serviceJava = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("NoticeService.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(serviceJava.contains("saveAndFlush"));
        assertTrue(serviceJava.contains("replaceChildren"));
        assertTrue(serviceJava.contains("child.setId(IdGenerator.nextId())"));
        String repository = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("SysNoticeItemRepository.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(repository.contains("JpaRepository<SysNoticeItem, Long>"));
        String controller = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("NoticeController.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(controller.contains("/children"));
        String apiTs = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("/notice.ts"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(apiTs.contains("children"));
        assertTrue(apiTs.contains("listNoticeChildren"));
    }

    @Test
    void masterPreviewUsesSubPkFieldName() {
        GenService service = new GenService(mock(MysqlOpsService.class), new GenTemplateEngine(),
                mock(GenEntityIntrospector.class));
        GenTableConfig cfg = sampleConfig();
        cfg.setTplType("master");
        cfg.setSubTableName("sys_notice_item");
        cfg.setSubBusinessName("noticeItem");
        cfg.setSubClassName("SysNoticeItem");
        cfg.setSubFunctionName("通知明细");
        cfg.setSubFkField("noticeId");
        cfg.setSubFkColumn("notice_id");
        cfg.setSubColumns(List.of(
                col("item_id", "bigint", "主键", "itemId", "Long", true, false, false, true, false, false, "NONE", false, false),
                col("notice_id", "bigint", "通知ID", "noticeId", "Long", false, false, false, true, false, false, "NONE", false, false),
                col("content", "varchar(256)", "内容", "content", "String", false, false, false, true, true, true, "NONE", false, false)
        ));

        Map<String, String> byPath = service.preview(cfg).stream()
                .collect(Collectors.toMap(GenFileView::getPath, GenFileView::getContent, (a, b) -> a));
        String serviceJava = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("NoticeService.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(serviceJava.contains("child.setItemId(IdGenerator.nextId())"));
        assertFalse(serviceJava.contains("child.setId("));
        String repository = byPath.entrySet().stream()
                .filter(e -> e.getKey().endsWith("SysNoticeItemRepository.java"))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow();
        assertTrue(repository.contains("JpaRepository<SysNoticeItem, Long>"));
    }

    private static GenTableConfig sampleConfig() {
        GenTableConfig cfg = new GenTableConfig();
        cfg.setTableName("sys_notice");
        cfg.setTableComment("通知公告");
        cfg.setTplType("crud");
        cfg.setModuleName("system");
        cfg.setBusinessName("notice");
        cfg.setApiResource("notices");
        cfg.setClassName("SysNotice");
        cfg.setFunctionName("通知公告");
        cfg.setPackageName("com.omni.scaffolding.modules.system");
        cfg.setPermissionPrefix("system:notice");
        cfg.setAuthor("omni");
        cfg.setMenuParentId(200L);
        cfg.setMenuIdStart(5100L);
        cfg.setMenuSort(10);

        cfg.setColumns(List.of(
                col("id", "bigint", "主键", "id", "Long", true, false, false, true, false, false, "NONE", false, false),
                col("title", "varchar(128)", "标题", "title", "String", false, false, false, true, true, true, "LIKE", false, false),
                col("status", "varchar(32)", "状态", "status", "String", false, false, false, true, true, true, "IN", false, false),
                col("sort", "int", "排序", "sort", "Integer", false, false, false, true, true, false, "GT", false, false),
                col("created_at", "datetime(3)", "创建时间", "createdAt", "Instant", false, false, false, true, false, false, "BETWEEN", true, false),
                col("updated_at", "datetime(3)", "更新时间", "updatedAt", "Instant", false, false, false, false, false, false, "NONE", true, false),
                col("version", "bigint", "版本", "version", "Long", false, false, false, false, false, false, "NONE", true, false),
                col("deleted", "int", "删除标记", "deleted", "Integer", false, false, false, false, false, false, "NONE", false, true)
        ));
        cfg.getColumns().stream()
                .filter(column -> "status".equals(column.getJavaField()))
                .findFirst()
                .orElseThrow()
                .setDictType("sys_normal_disable");
        return cfg;
    }

    private static GenColumnConfig col(String columnName,
                                       String columnType,
                                       String comment,
                                       String javaField,
                                       String javaType,
                                       boolean pk,
                                       boolean increment,
                                       boolean nullable,
                                       boolean list,
                                       boolean form,
                                       boolean required,
                                       String queryType,
                                       boolean audit,
                                       boolean logicDelete) {
        GenColumnConfig c = new GenColumnConfig();
        c.setColumnName(columnName);
        c.setColumnType(columnType);
        c.setColumnComment(comment);
        c.setJavaField(javaField);
        c.setJavaType(javaType);
        c.setPk(pk);
        c.setIncrement(increment);
        c.setNullable(nullable);
        c.setList(list);
        c.setForm(form);
        c.setRequired(required);
        c.setQueryType(queryType);
        c.setAudit(audit);
        c.setLogicDelete(logicDelete);
        return c;
    }
}
