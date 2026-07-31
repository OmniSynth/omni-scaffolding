<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import {
  create${functionCamel},
  export${functionCamel}s,
  list${functionCamel}Children,
  list${functionCamel}s,
  remove${functionCamel},
  update${functionCamel},
  type ${functionCamel}View,
  type ${subCamel}WriteBody,
} from '@/api/${cfg.moduleName}/${cfg.businessName}'
<#if hasDictColumns>
import DictTag from '@/components/DictTag.vue'
import { useDict } from '@/composables/useDict'
</#if>

const loading = ref(false)
const exporting = ref(false)
const rows = ref<${functionCamel}View[]>([])
const page = ref(1)
const size = ref(10)
const total = ref(0)

<#list dictTypes as dt>
const { options: dict_${dt?replace('-', '_')?replace('.', '_')?replace(':', '_')}Options } = useDict('${dt}')
</#list>

<#list queryColumns as col>
<#if col.queryType == "BETWEEN">
const ${col.javaField}Range = ref<[Date, Date] | null>(null)
<#elseif col.queryType == "IN">
<#if (col.dictType?? && col.dictType?has_content) || col.javaType == "Boolean">
const ${col.javaField} = ref<<#if col.javaType == "Boolean">boolean<#else>string</#if>[]>([])
<#else>
const ${col.javaField}Text = ref('')
</#if>
<#elseif col.dictType?? && col.dictType?has_content>
const ${col.javaField} = ref<string>('')
<#elseif col.javaType == "Boolean">
const ${col.javaField} = ref<boolean | ''>('')
<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">
const ${col.javaField} = ref<number | undefined>(undefined)
<#else>
const ${col.javaField} = ref('')
</#if>
</#list>

const dialogVisible = ref(false)
const editingId = ref<number | null>(null)
const formRef = ref<FormInstance>()
const children = ref<${subCamel}WriteBody[]>([])

const form = reactive({
<#list formColumns as col>
  ${col.javaField}: <#if col.dictType?? && col.dictType?has_content>''<#elseif col.javaType == "Boolean">true<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">undefined as number | undefined<#else>''</#if>,
</#list>
})

const rules: FormRules = {
<#list formColumns as col>
<#if col.required>
  ${col.javaField}: [{ required: true, message: '请输入${col.columnComment}', trigger: '<#if (col.dictType?? && col.dictType?has_content) || col.javaType == "Boolean" || col.javaType == "Instant">change<#else>blur</#if>' }],
</#if>
</#list>
}

function emptyChild(): ${subCamel}WriteBody {
  return {
<#list subFormColumns as col>
<#if col.javaField != cfg.subFkField>
    ${col.javaField}: <#if col.javaType == "Boolean">true<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">undefined<#else>''</#if>,
</#if>
</#list>
  }
}

<#list queryColumns as col>
<#if col.queryType == "IN" && !(col.dictType?? && col.dictType?has_content) && col.javaType != "Boolean">
function parse${col.javaField?cap_first}In(): <#if col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">number[]<#else>string[]</#if> | undefined {
  const parts = ${col.javaField}Text.value.split(/[,，]/).map((s) => s.trim()).filter(Boolean)
  if (!parts.length) return undefined
<#if col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">
  return parts.map(Number).filter((n) => !Number.isNaN(n))
<#else>
  return parts
</#if>
}
</#if>
</#list>

async function load() {
  loading.value = true
  try {
    const data = await list${functionCamel}s({
<#list queryColumns as col>
<#if col.queryType == "BETWEEN">
      ${col.javaField}From: ${col.javaField}Range.value?.[0]?.toISOString(),
      ${col.javaField}To: ${col.javaField}Range.value?.[1]?.toISOString(),
<#elseif col.queryType == "IN">
<#if (col.dictType?? && col.dictType?has_content) || col.javaType == "Boolean">
      ${col.javaField}: ${col.javaField}.value.length ? ${col.javaField}.value : undefined,
<#else>
      ${col.javaField}: parse${col.javaField?cap_first}In(),
</#if>
<#elseif col.dictType?? && col.dictType?has_content>
      ${col.javaField}: ${col.javaField}.value || undefined,
<#elseif col.javaType == "Boolean">
      ${col.javaField}: ${col.javaField}.value === '' ? undefined : ${col.javaField}.value,
<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">
      ${col.javaField}: ${col.javaField}.value,
<#else>
      ${col.javaField}: ${col.javaField}.value || undefined,
</#if>
</#list>
      page: page.value,
      size: size.value,
    })
    rows.value = data.records
    total.value = data.total
    page.value = data.page
    size.value = data.size
  } finally {
    loading.value = false
  }
}

function onSearch() {
  page.value = 1
  load()
}

async function onExport() {
  exporting.value = true
  try {
    await export${functionCamel}s({
<#list queryColumns as col>
<#if col.queryType == "BETWEEN">
      ${col.javaField}From: ${col.javaField}Range.value?.[0]?.toISOString(),
      ${col.javaField}To: ${col.javaField}Range.value?.[1]?.toISOString(),
<#elseif col.queryType == "IN">
<#if (col.dictType?? && col.dictType?has_content) || col.javaType == "Boolean">
      ${col.javaField}: ${col.javaField}.value.length ? ${col.javaField}.value : undefined,
<#else>
      ${col.javaField}: parse${col.javaField?cap_first}In(),
</#if>
<#elseif col.dictType?? && col.dictType?has_content>
      ${col.javaField}: ${col.javaField}.value || undefined,
<#elseif col.javaType == "Boolean">
      ${col.javaField}: ${col.javaField}.value === '' ? undefined : ${col.javaField}.value,
<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">
      ${col.javaField}: ${col.javaField}.value,
<#else>
      ${col.javaField}: ${col.javaField}.value || undefined,
</#if>
</#list>
    })
    ElMessage.success('导出成功')
  } catch {
    // request 工具已提示错误
  } finally {
    exporting.value = false
  }
}

function openCreate() {
  editingId.value = null
  Object.assign(form, {
<#list formColumns as col>
    ${col.javaField}: <#if col.dictType?? && col.dictType?has_content>''<#elseif col.javaType == "Boolean">true<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">undefined<#else>''</#if>,
</#list>
  })
  children.value = []
  dialogVisible.value = true
}

async function openEdit(row: ${functionCamel}View) {
  editingId.value = row.${cfg.pkField} as number
  Object.assign(form, {
<#list formColumns as col>
<#if col.dictType?? && col.dictType?has_content>
    ${col.javaField}: row.${col.javaField} != null ? String(row.${col.javaField}) : '',
<#else>
    ${col.javaField}: row.${col.javaField}<#if col.javaType == "Boolean"> ?? true<#elseif col.javaType != "Integer" && col.javaType != "Long" && col.javaType != "BigDecimal"> ?? ''</#if>,
</#if>
</#list>
  })
  const lines = await list${functionCamel}Children(editingId.value)
  children.value = lines.map((line) => ({
<#list subFormColumns as col>
<#if col.javaField != cfg.subFkField>
    ${col.javaField}: line.${col.javaField}<#if col.javaType == "Boolean"> ?? true<#elseif col.javaType != "Integer" && col.javaType != "Long" && col.javaType != "BigDecimal"> ?? ''</#if>,
</#if>
</#list>
  }))
  dialogVisible.value = true
}

function addChild() {
  children.value.push(emptyChild())
}

function removeChild(index: number) {
  children.value.splice(index, 1)
}

async function submit() {
  if (!formRef.value) return
  await formRef.value.validate()
  const body = { ...form, children: children.value }
  if (editingId.value == null) {
    await create${functionCamel}(body)
    ElMessage.success('创建成功')
  } else {
    await update${functionCamel}(editingId.value, body)
    ElMessage.success('更新成功')
  }
  dialogVisible.value = false
  await load()
}

async function onRemove(row: ${functionCamel}View) {
  await ElMessageBox.confirm('确认删除该记录及其子行？', '提示', { type: 'warning' })
  await remove${functionCamel}(row.${cfg.pkField} as number)
  ElMessage.success('已删除')
  await load()
}

onMounted(load)
</script>

<template>
  <el-card shadow="never">
    <div class="toolbar">
<#list queryColumns as col>
<#if col.queryType == "BETWEEN">
      <el-date-picker
        v-model="${col.javaField}Range"
        type="datetimerange"
        range-separator="至"
        start-placeholder="${col.columnComment}起"
        end-placeholder="${col.columnComment}止"
        style="width: 360px"
      />
<#elseif col.queryType == "IN" && col.dictType?? && col.dictType?has_content>
      <el-select v-model="${col.javaField}" multiple collapse-tags clearable filterable placeholder="${col.columnComment}" style="width: 220px">
        <el-option
          v-for="opt in dict_${col.dictType?replace('-', '_')?replace('.', '_')?replace(':', '_')}Options"
          :key="opt.value"
          :label="opt.label"
          :value="opt.value"
        />
      </el-select>
<#elseif col.queryType == "IN" && col.javaType == "Boolean">
      <el-select v-model="${col.javaField}" multiple collapse-tags clearable placeholder="${col.columnComment}" style="width: 160px">
        <el-option label="是" :value="true" />
        <el-option label="否" :value="false" />
      </el-select>
<#elseif col.queryType == "IN">
      <el-input v-model="${col.javaField}Text" clearable placeholder="${col.columnComment}（逗号分隔）" style="width: 200px" @keyup.enter="onSearch" />
<#elseif col.dictType?? && col.dictType?has_content>
      <el-select v-model="${col.javaField}" clearable filterable placeholder="${col.columnComment}" style="width: 160px">
        <el-option
          v-for="opt in dict_${col.dictType?replace('-', '_')?replace('.', '_')?replace(':', '_')}Options"
          :key="opt.value"
          :label="opt.label"
          :value="opt.value"
        />
      </el-select>
<#elseif col.javaType == "Boolean">
      <el-select v-model="${col.javaField}" clearable placeholder="${col.columnComment}" style="width: 120px">
        <el-option label="是" :value="true" />
        <el-option label="否" :value="false" />
      </el-select>
<#else>
      <el-input
        v-model="${col.javaField}"
        clearable
        placeholder="${col.columnComment}<#if col.queryType == 'GT'>（大于）<#elseif col.queryType == 'LT'>（小于）</#if>"
        style="width: 180px"
        @keyup.enter="onSearch"
      />
</#if>
</#list>
      <el-button v-permission="'${perm}:query'" type="primary" @click="onSearch">查询</el-button>
      <el-button v-permission="'${perm}:add'" type="success" @click="openCreate">新增</el-button>
      <el-button v-permission="'${perm}:export'" :loading="exporting" @click="onExport">导出</el-button>
    </div>

    <el-table v-loading="loading" :data="rows" stripe>
<#list listColumns as col>
<#if col.dictType?? && col.dictType?has_content>
      <el-table-column label="${col.columnComment}" min-width="120" show-overflow-tooltip>
        <template v-slot:default="{ row }">
          <DictTag type-code="${col.dictType}" :value="row.${col.javaField} != null ? String(row.${col.javaField}) : undefined" />
        </template>
      </el-table-column>
<#else>
      <el-table-column prop="${col.javaField}" label="${col.columnComment}" min-width="120" show-overflow-tooltip />
</#if>
</#list>
      <el-table-column label="操作" width="140" fixed="right">
        <template v-slot:default="{ row }">
          <el-button v-permission="'${perm}:edit'" link type="primary" @click="openEdit(row)">编辑</el-button>
          <el-button v-permission="'${perm}:remove'" link type="danger" @click="onRemove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="pager">
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        :page-sizes="[10, 20, 50, 100]"
        @current-change="load"
        @size-change="
          () => {
            page = 1
            load()
          }
        "
      />
    </div>

    <el-dialog v-model="dialogVisible" :title="editingId == null ? '新增' : '编辑'" width="720px" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
<#list formColumns as col>
        <el-form-item label="${col.columnComment}" prop="${col.javaField}">
<#if col.dictType?? && col.dictType?has_content>
          <el-select v-model="form.${col.javaField}" clearable filterable style="width: 100%">
            <el-option
              v-for="opt in dict_${col.dictType?replace('-', '_')?replace('.', '_')?replace(':', '_')}Options"
              :key="opt.value"
              :label="opt.label"
              :value="opt.value"
            />
          </el-select>
<#elseif col.javaType == "Boolean">
          <el-switch v-model="form.${col.javaField}" />
<#elseif col.javaType == "Instant">
          <el-date-picker v-model="form.${col.javaField}" type="datetime" value-format="YYYY-MM-DDTHH:mm:ss.SSSZ" style="width: 100%" />
<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">
          <el-input-number v-model="form.${col.javaField}" style="width: 100%" />
<#else>
          <el-input v-model="form.${col.javaField}" />
</#if>
        </el-form-item>
</#list>
        <el-divider content-position="left">${cfg.subFunctionName!cfg.subClassName}</el-divider>
        <div class="child-toolbar">
          <el-button size="small" type="primary" @click="addChild">添加子行</el-button>
        </div>
        <el-table :data="children" size="small" border>
<#list subFormColumns as col>
<#if col.javaField != cfg.subFkField>
          <el-table-column label="${col.columnComment}" min-width="140">
            <template v-slot:default="{ row }">
<#if col.javaType == "Boolean">
              <el-switch v-model="row.${col.javaField}" />
<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">
              <el-input-number v-model="row.${col.javaField}" controls-position="right" style="width: 100%" />
<#else>
              <el-input v-model="row.${col.javaField}" />
</#if>
            </template>
          </el-table-column>
</#if>
</#list>
          <el-table-column label="操作" width="80" fixed="right">
            <template v-slot:default="{ $index }">
              <el-button link type="danger" @click="removeChild($index)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <template v-slot:footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">确定</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<style scoped>
.toolbar {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
}
.pager {
  display: flex;
  justify-content: flex-end;
  margin-top: 12px;
}
.child-toolbar {
  margin-bottom: 8px;
}
</style>
