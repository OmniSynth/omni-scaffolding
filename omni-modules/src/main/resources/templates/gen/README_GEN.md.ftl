# ${cfg.functionName} 代码生成说明

- 表名：`${cfg.tableName}`
- 模块：`${cfg.moduleName}` / 业务：`${cfg.businessName}`
- 包名：`${cfg.packageName}`
- 权限前缀：`${perm}`
- API：`${apiPath}`
- 模板类型：`${cfg.tplType!'crud'}`
<#if isTree>
- 树字段：父级 `${cfg.treeParentField}` / 显示名 `${cfg.treeLabelField}`
</#if>
<#if isMaster>
- 子表：`${cfg.subTableName}`（`${cfg.subClassName}`），外键 `${cfg.subFkField}`
</#if>

## 合并步骤

1. 将 `java/` 下源码复制到 **`omni-modules/src/main/java/`**（保持包路径）。  
   - 业务 CRUD 默认落在 `omni-modules`（如 `modules.system`）。  
   - 仅演示代码才放入独立模块 `omni-demo`（包名需为 `com.omni.scaffolding.modules.demo` 且依赖已配置）。
2. 将 `resources/mapper/` 下 XML 复制到 `omni-modules/src/main/resources/mapper/`。
3. 将 `omni-web/src/api`、`omni-web/src/views` 下文件复制到前端工程对应路径。
4. 将 `omni-web/src/router.snippet.ts` 中的路由片段合并到 `omni-web/src/router/index.ts` 的 Layout children。
5. （可选）将 `omni-web/src/types.snippet.ts` 合并到 `omni-web/src/types/api.ts`；也可直接使用 api 文件内联的 `*View` 类型。
6. 将 `sql/menu.sql` 写入菜单（二选一）：
   - 管理端「菜单管理」录入，并为 ADMIN 角色授权
   - 或追加到 `omni-admin/src/main/resources/db/seed.sql`（**仅空库**由 `DataSeedRunner` 执行）
   - 按需调整菜单 ID；默认挂到角色 `1`（ADMIN）；含 `export` 按钮
7. 确认对应 Entity 字段完整；关联表若仅 MyBatis 使用，补轻量 `@Entity` 以便 ddl-auto 建表。
8. 重新编译后端、构建前端；重新登录管理端以加载新菜单权限。

## 说明

<#if isTree>
- 树表 MVP：`listAll` + 内存拼树 + `el-table` 树；**不含** `ancestors` 维护与数据权限裁剪。
- 根节点约定：`${cfg.treeParentField} = 0`（或 null 按模板处理）。
<#elseif isMaster>
- 主子表 1:N：主表 `saveAndFlush` 后替换子行；子表含轻量 `@Entity` 供 ddl-auto。
- 子行经主表保存接口的 `children` 提交；**不含** M:N、多子表。
<#else>
- 单表 CRUD，含 Excel 导出。
</#if>
- DTO 位于 `dto/${cfg.businessName}/`；导出行位于 `dto/excel/`。
- 查询字段按生成配置输出：`EQ` / `LIKE` / `BETWEEN` / `IN` / `GT` / `LT`。
- 若表含 `deleted` 字段则生成逻辑删除；含 `created_at`/`updated_at`/`version` 则实体继承 `BaseAuditableEntity`。
- 字典字段：列表用 `DictTag`，表单/搜索用 `useDict` + `el-select`。
- 权限码须与 `@PreAuthorize`、菜单 `perms`、前端 `v-permission` 三者一致。
- 输出方式仅为预览 / ZIP；不写服务器工程目录。
