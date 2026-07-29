# ${cfg.functionName} 代码生成说明

- 表名：`${cfg.tableName}`
- 模块：`${cfg.moduleName}` / 业务：`${cfg.businessName}`
- 包名：`${cfg.packageName}`
- 权限前缀：`${perm}`
- API：`${apiPath}`

## 合并步骤

1. 将 `java/` 下源码复制到 `omni-modules/src/main/java/`（保持包路径，通常为 `com/omni/scaffolding/modules/...`）。
2. 将 `resources/mapper/` 下 XML 复制到 `omni-modules/src/main/resources/mapper/`。
3. 将 `omni-web/` 下文件复制到前端工程对应路径（`src/api`、`src/views`）。
4. 将 `sql/menu.sql` 写入菜单（二选一）：
   - 管理端「菜单管理」录入，并为 ADMIN 角色授权
   - 或追加到 `omni-admin/src/main/resources/db/seed.sql`（**仅空库**由 `DataSeedRunner` 执行）
   - 按需调整菜单 ID；默认挂到角色 `1`（ADMIN）
5. 确认对应 Entity 字段完整；关联表若仅 MyBatis 使用，补轻量 `@Entity` 以便 ddl-auto 建表
6. 在 `omni-web/src/router/index.ts` 的 Layout children 中增加路由（前端当前为静态路由）：

```ts
{
  path: '${routePath}',
  name: '${functionCamel}',
  component: () => import('@/views/${cfg.moduleName}/${cfg.businessName}/index.vue'),
  meta: { title: '${cfg.functionName}', permission: '${perm}:list' },
},
```

7. 重新编译后端、构建前端；重新登录管理端以加载新菜单权限。

## 说明

- 单表 CRUD，不含关联 / 树表 / 导入导出。
- 查询字段按生成配置输出：`EQ` / `LIKE` / `BETWEEN`（时间范围）。
- 若表含 `deleted` 字段则生成逻辑删除；含 `created_at`/`updated_at`/`version` 则实体继承 `BaseAuditableEntity`。
- 权限码须与 `@PreAuthorize`、菜单 `perms`、前端 `v-permission` 三者一致。
