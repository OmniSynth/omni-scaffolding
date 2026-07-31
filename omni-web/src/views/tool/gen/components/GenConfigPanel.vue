<script setup lang="ts">
import { computed, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { GenColumnConfig, GenQueryType, GenTableConfig, GenTplType } from '@/api/tool/gen'
import type { DictTypeView, MenuTreeNode } from '@/types/api'

const props = defineProps<{
  config: GenTableConfig
  dictTypes: DictTypeView[]
  dictTypesLoading?: boolean
  menuTree: MenuTreeNode[]
  previewLoading?: boolean
  downloadLoading?: boolean
  saveLoading?: boolean
  syncLoading?: boolean
}>()

const emit = defineEmits<{
  back: []
  preview: []
  download: []
  save: []
  removeSaved: []
  syncColumns: []
  loadSubColumns: []
}>()

const fileInputRef = ref<HTMLInputElement | null>(null)

const javaTypeOptions = ['Long', 'Integer', 'String', 'Boolean', 'BigDecimal', 'Instant']

const queryTypes: { label: string; value: GenQueryType }[] = [
  { label: '无', value: 'NONE' },
  { label: '等于', value: 'EQ' },
  { label: '模糊', value: 'LIKE' },
  { label: '范围', value: 'BETWEEN' },
  { label: '包含', value: 'IN' },
  { label: '大于', value: 'GT' },
  { label: '小于', value: 'LT' },
]

const tplType = computed({
  get: () => (props.config.tplType || 'crud') as GenTplType,
  set: (v: GenTplType) => {
    props.config.tplType = v
  },
})

const fieldOptions = computed(() => props.config.columns.map((c) => c.javaField).filter(Boolean))

function syncPackage() {
  if (props.config.moduleName) {
    props.config.packageName = `com.omni.scaffolding.modules.${props.config.moduleName}`
  }
}

function syncPerm() {
  if (props.config.moduleName && props.config.businessName) {
    props.config.permissionPrefix = `${props.config.moduleName}:${props.config.businessName}`
  }
}

function syncApiResource() {
  if (props.config.businessName && !props.config.apiResource) {
    props.config.apiResource = `${props.config.businessName}s`
  }
}

function onBusinessNameChange() {
  syncPerm()
  props.config.apiResource = `${props.config.businessName}s`
}

function onHasDeletedChange(val: boolean) {
  props.config.hasDeleted = val
  for (const col of props.config.columns) {
    if (col.logicDelete || col.columnName === 'deleted') {
      col.logicDelete = val
      if (val) {
        col.list = false
        col.form = false
        col.queryType = 'NONE'
      }
    }
  }
}

function onExtendsAuditChange(val: boolean) {
  props.config.extendsAudit = val
  for (const col of props.config.columns) {
    if (col.audit || ['created_at', 'updated_at', 'version'].includes(col.columnName)) {
      col.audit = val
      if (val) {
        col.form = false
        if (col.columnName !== 'created_at' && col.columnName !== 'updated_at') {
          col.queryType = 'NONE'
        }
      }
    }
  }
}

function editableColumns(): GenColumnConfig[] {
  return props.config.columns.filter((c) => !c.pk && !c.logicDelete)
}

function setAllList(checked: boolean) {
  for (const col of editableColumns()) {
    if (!col.audit || col.columnName === 'created_at' || col.columnName === 'updated_at') {
      col.list = checked
    }
  }
}

function setAllForm(checked: boolean) {
  for (const col of editableColumns()) {
    if (!col.audit) {
      col.form = checked
      if (!checked) col.required = false
    }
  }
}

function ensureSubColumns() {
  if (!props.config.subColumns) props.config.subColumns = []
}

function onSubBusinessChange() {
  ensureSubColumns()
  const biz = props.config.subBusinessName || ''
  if (biz && !props.config.subClassName) {
    props.config.subClassName = biz.charAt(0).toUpperCase() + biz.slice(1)
  }
  if (biz && !props.config.subFunctionName) {
    props.config.subFunctionName = props.config.subClassName || biz
  }
}

function exportConfigJson() {
  if (!props.config.tableName) {
    ElMessage.warning('请先选择数据表')
    return
  }
  const blob = new Blob([JSON.stringify(props.config, null, 2)], { type: 'application/json;charset=utf-8' })
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a')
  a.href = url
  a.download = `${props.config.className || props.config.tableName}-gen-config.json`
  a.click()
  URL.revokeObjectURL(url)
  ElMessage.success('配置已导出')
}

function triggerImport() {
  fileInputRef.value?.click()
}

async function onImportFile(ev: Event) {
  const input = ev.target as HTMLInputElement
  const file = input.files?.[0]
  input.value = ''
  if (!file) return
  try {
    const text = await file.text()
    const data = JSON.parse(text) as GenTableConfig
    if (!data.tableName || !Array.isArray(data.columns) || !data.columns.length) {
      ElMessage.error('JSON 缺少 tableName 或 columns')
      return
    }
    Object.assign(props.config, data)
    if (!props.config.columns) props.config.columns = []
    if (!props.config.subColumns) props.config.subColumns = []
    ElMessage.success('配置已导入')
  } catch {
    ElMessage.error('JSON 解析失败')
  }
}

async function onRemoveSaved() {
  await ElMessageBox.confirm(`确认删除表 ${props.config.tableName} 的已保存配置？`, '提示', { type: 'warning' })
  emit('removeSaved')
}
</script>

<template>
  <div>
    <div class="toolbar">
      <el-button @click="exportConfigJson">导出配置 JSON</el-button>
      <el-button @click="triggerImport">导入配置 JSON</el-button>
      <el-button v-permission="'tool:gen:edit'" type="primary" :loading="saveLoading" @click="emit('save')">
        保存到库
      </el-button>
      <el-button v-permission="'tool:gen:remove'" type="danger" plain @click="onRemoveSaved">删除库内配置</el-button>
      <el-button :loading="syncLoading" @click="emit('syncColumns')">同步列（合并默认）</el-button>
      <input ref="fileInputRef" type="file" accept="application/json,.json" class="hidden-file" @change="onImportFile" />
    </div>

    <el-form label-width="110px" class="cfg-form">
      <el-row :gutter="16">
        <el-col :span="8">
          <el-form-item label="表名">
            <el-input v-model="config.tableName" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="表注释">
            <el-input v-model="config.tableComment" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="模板类型">
            <el-select v-model="tplType" style="width: 100%">
              <el-option label="单表 CRUD" value="crud" />
              <el-option label="树表" value="tree" />
              <el-option label="主子表 1:N" value="master" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="功能名">
            <el-input v-model="config.functionName" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="作者">
            <el-input v-model="config.author" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="模块名">
            <el-input
              v-model="config.moduleName"
              @change="
                () => {
                  syncPackage()
                  syncPerm()
                }
              "
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="业务名">
            <el-input v-model="config.businessName" @change="onBusinessNameChange" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="API 资源名">
            <el-input v-model="config.apiResource" placeholder="如 posts" @focus="syncApiResource" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="实体类名">
            <el-input v-model="config.className" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="包路径">
            <el-input v-model="config.packageName" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="权限前缀">
            <el-input v-model="config.permissionPrefix" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="菜单父级">
            <el-tree-select
              v-model="config.menuParentId"
              :data="[{ id: 0, name: '根节点', children: menuTree }]"
              check-strictly
              filterable
              :props="{ label: 'name', value: 'id', children: 'children' }"
              style="width: 100%"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="菜单起始ID">
            <el-input-number v-model="config.menuIdStart" :min="1" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="菜单排序">
            <el-input-number v-model="config.menuSort" :min="0" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="逻辑删除">
            <el-switch :model-value="!!config.hasDeleted" @change="(v: boolean) => onHasDeletedChange(v)" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="继承审计基类">
            <el-switch :model-value="!!config.extendsAudit" @change="(v: boolean) => onExtendsAuditChange(v)" />
          </el-form-item>
        </el-col>

        <template v-if="tplType === 'tree'">
          <el-col :span="8">
            <el-form-item label="父级字段">
              <el-select v-model="config.treeParentField" filterable allow-create style="width: 100%" placeholder="如 parentId">
                <el-option v-for="f in fieldOptions" :key="f" :label="f" :value="f" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="显示名字段">
              <el-select v-model="config.treeLabelField" filterable allow-create style="width: 100%" placeholder="如 name">
                <el-option v-for="f in fieldOptions" :key="f" :label="f" :value="f" />
              </el-select>
            </el-form-item>
          </el-col>
        </template>

        <template v-if="tplType === 'master'">
          <el-col :span="8">
            <el-form-item label="子表名">
              <el-input v-model="config.subTableName" placeholder="如 biz_order_item" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="子业务名">
              <el-input v-model="config.subBusinessName" placeholder="如 orderItem" @change="onSubBusinessChange" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="子类名">
              <el-input v-model="config.subClassName" placeholder="如 BizOrderItem" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="子功能名">
              <el-input v-model="config.subFunctionName" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="子表外键字段">
              <el-input v-model="config.subFkField" placeholder="如 orderId" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="子表外键列">
              <el-input v-model="config.subFkColumn" placeholder="如 order_id" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="子表列">
              <el-button type="primary" plain @click="emit('loadSubColumns')">从表加载子列</el-button>
            </el-form-item>
          </el-col>
        </template>
      </el-row>
    </el-form>

    <div class="toolbar">
      <el-button size="small" @click="setAllList(true)">全选列表</el-button>
      <el-button size="small" @click="setAllList(false)">清空列表</el-button>
      <el-button size="small" @click="setAllForm(true)">全选表单</el-button>
      <el-button size="small" @click="setAllForm(false)">清空表单</el-button>
    </div>

    <el-table :data="config.columns" stripe border max-height="420">
      <el-table-column prop="columnName" label="列名" min-width="120" fixed />
      <el-table-column prop="columnType" label="类型" width="120" />
      <el-table-column label="显示名" min-width="120">
        <template #default="{ row }">
          <el-input v-model="row.columnComment" size="small" />
        </template>
      </el-table-column>
      <el-table-column label="Java字段" min-width="120">
        <template #default="{ row }">
          <el-input v-model="row.javaField" size="small" />
        </template>
      </el-table-column>
      <el-table-column label="Java类型" width="130">
        <template #default="{ row }">
          <el-select v-model="row.javaType" size="small" filterable allow-create style="width: 110px">
            <el-option v-for="t in javaTypeOptions" :key="t" :label="t" :value="t" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="列表" width="70" align="center">
        <template #default="{ row }">
          <el-checkbox v-model="row.list" />
        </template>
      </el-table-column>
      <el-table-column label="表单" width="70" align="center">
        <template #default="{ row }">
          <el-checkbox v-model="row.form" />
        </template>
      </el-table-column>
      <el-table-column label="必填" width="70" align="center">
        <template #default="{ row }">
          <el-checkbox v-model="row.required" :disabled="!row.form" />
        </template>
      </el-table-column>
      <el-table-column label="查询方式" width="130">
        <template #default="{ row }">
          <el-select v-model="row.queryType" size="small" style="width: 110px">
            <el-option v-for="opt in queryTypes" :key="opt.value" :label="opt.label" :value="opt.value" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="字典类型" min-width="150">
        <template #default="{ row }">
          <el-select
            v-model="row.dictType"
            clearable
            filterable
            size="small"
            placeholder="选择字典"
            :loading="dictTypesLoading"
            style="width: 100%"
          >
            <el-option
              v-for="dict in dictTypes"
              :key="dict.code"
              :label="`${dict.name}（${dict.code}）`"
              :value="dict.code"
            />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="标记" width="120">
        <template #default="{ row }">
          <el-tag v-if="row.pk" size="small" type="danger">PK</el-tag>
          <el-tag v-if="row.audit" size="small" type="info">审计</el-tag>
          <el-tag v-if="row.logicDelete" size="small" type="warning">删除</el-tag>
        </template>
      </el-table-column>
    </el-table>

    <template v-if="tplType === 'master'">
      <h4 class="sub-title">子表列配置</h4>
      <el-table :data="config.subColumns || []" stripe border max-height="320">
        <el-table-column prop="columnName" label="列名" min-width="120" fixed />
        <el-table-column prop="columnType" label="类型" width="120" />
        <el-table-column label="显示名" min-width="120">
          <template #default="{ row }">
            <el-input v-model="row.columnComment" size="small" />
          </template>
        </el-table-column>
        <el-table-column label="Java字段" min-width="120">
          <template #default="{ row }">
            <el-input v-model="row.javaField" size="small" />
          </template>
        </el-table-column>
        <el-table-column label="Java类型" width="130">
          <template #default="{ row }">
            <el-select v-model="row.javaType" size="small" filterable allow-create style="width: 110px">
              <el-option v-for="t in javaTypeOptions" :key="t" :label="t" :value="t" />
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="列表" width="70" align="center">
          <template #default="{ row }">
            <el-checkbox v-model="row.list" />
          </template>
        </el-table-column>
        <el-table-column label="表单" width="70" align="center">
          <template #default="{ row }">
            <el-checkbox v-model="row.form" />
          </template>
        </el-table-column>
        <el-table-column label="必填" width="70" align="center">
          <template #default="{ row }">
            <el-checkbox v-model="row.required" :disabled="!row.form" />
          </template>
        </el-table-column>
        <el-table-column label="标记" width="120">
          <template #default="{ row }">
            <el-tag v-if="row.pk" size="small" type="danger">PK</el-tag>
            <el-tag v-if="row.audit" size="small" type="info">审计</el-tag>
            <el-tag v-if="row.logicDelete" size="small" type="warning">删除</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </template>

    <div class="actions">
      <el-button @click="emit('back')">上一步</el-button>
      <el-button v-permission="'tool:gen:preview'" type="primary" :loading="previewLoading" @click="emit('preview')">
        预览
      </el-button>
      <el-button v-permission="'tool:gen:code'" type="success" :loading="downloadLoading" @click="emit('download')">
        下载 ZIP
      </el-button>
    </div>
  </div>
</template>

<style scoped>
.toolbar {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
  align-items: center;
}
.cfg-form {
  margin-bottom: 12px;
}
.actions {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-top: 16px;
  align-items: center;
}
.hidden-file {
  display: none;
}
.sub-title {
  margin: 16px 0 8px;
  font-size: 14px;
  font-weight: 600;
}
</style>
