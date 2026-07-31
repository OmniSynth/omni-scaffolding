// 可选：合并到 omni-web/src/types/api.ts（或继续使用 api/${cfg.moduleName}/${cfg.businessName}.ts 内联类型）
export interface ${functionCamel}View {
<#list viewColumns as col>
  ${col.javaField}<#if col.javaType == "String" || col.javaType == "Instant">?: string<#elseif col.javaType == "Boolean">?: boolean<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">?: number<#else>?: unknown</#if>
<#if col.dictType?? && col.dictType?has_content>
  ${col.javaField}Text?: string
</#if>
</#list>
}
