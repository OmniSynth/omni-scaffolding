// 合并到 omni-web/src/router/index.ts 的 Layout children 中：
{
  path: '${routePath}',
  name: '${functionCamel}',
  component: () => import('@/views/${cfg.moduleName}/${cfg.businessName}/index.vue'),
  meta: { title: '${cfg.functionName}', permission: '${perm}:list' },
},
