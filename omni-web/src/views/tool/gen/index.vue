<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import {
  downloadGenCode,
  fetchGenConfigFromEntity,
  fetchGenDictTypes,
  fetchGenTableConfig,
  loadGenSavedConfig,
  previewGenCode,
  removeGenSavedConfig,
  saveGenConfig,
  type GenFileView,
  type GenTableConfig,
} from '@/api/tool/gen'
import { fetchMenuTree } from '@/api/system/menu'
import type { DictTypeView, MenuTreeNode } from '@/types/api'
import GenTablePicker from './components/GenTablePicker.vue'
import GenConfigPanel from './components/GenConfigPanel.vue'
import GenPreviewPanel from './components/GenPreviewPanel.vue'

const step = ref(0)
const selectedTable = ref('')
const configLoading = ref(false)
const dictTypesLoading = ref(false)
const dictTypes = ref<DictTypeView[]>([])
const menuTree = ref<MenuTreeNode[]>([])
const pickerRef = ref<InstanceType<typeof GenTablePicker>>()

const config = reactive<GenTableConfig>({
  tableName: '',
  tableComment: '',
  tplType: 'crud',
  treeParentField: '',
  treeLabelField: '',
  subTableName: '',
  subBusinessName: '',
  subClassName: '',
  subFunctionName: '',
  subFkField: '',
  subFkColumn: '',
  subColumns: [],
  moduleName: 'system',
  businessName: '',
  apiResource: '',
  className: '',
  functionName: '',
  packageName: 'com.omni.scaffolding.modules.system',
  permissionPrefix: 'system:',
  author: 'omni',
  menuParentId: 200,
  menuIdStart: 5000,
  menuSort: 99,
  hasDeleted: false,
  extendsAudit: false,
  columns: [],
})

const previewLoading = ref(false)
const downloadLoading = ref(false)
const saveLoading = ref(false)
const syncLoading = ref(false)
const previewFiles = ref<GenFileView[]>([])

const contextTitle = computed(() => {
  if (!config.tableName) return ''
  return `${config.tableName} · ${config.className || '-'} · ${config.functionName || '-'} · ${config.tplType || 'crud'}`
})

function applyConfig(data: GenTableConfig) {
  Object.assign(config, data)
  if (!config.columns) config.columns = []
  if (!config.subColumns) config.subColumns = []
  if (!config.tplType) config.tplType = 'crud'
  if (!config.apiResource) {
    config.apiResource = `${config.businessName}s`
  }
  selectedTable.value = config.tableName
  step.value = 1
}

async function loadDictTypes() {
  dictTypesLoading.value = true
  try {
    dictTypes.value = await fetchGenDictTypes()
  } finally {
    dictTypesLoading.value = false
  }
}

async function loadMenuTree() {
  try {
    menuTree.value = await fetchMenuTree()
  } catch {
    menuTree.value = []
  }
}

async function loadConfigFromTable(table: string) {
  selectedTable.value = table
  configLoading.value = true
  try {
    applyConfig(await fetchGenTableConfig(table))
  } finally {
    configLoading.value = false
  }
}

async function loadConfigFromEntity(className: string) {
  configLoading.value = true
  try {
    applyConfig(await fetchGenConfigFromEntity(className))
  } finally {
    configLoading.value = false
  }
}

async function loadConfigFromSaved(table: string) {
  selectedTable.value = table
  configLoading.value = true
  try {
    applyConfig(await loadGenSavedConfig(table))
  } finally {
    configLoading.value = false
  }
}

function validateConfig(): boolean {
  if (!config.tableName || !config.columns.length) {
    ElMessage.warning('请先选择数据表')
    return false
  }
  const required: { key: keyof GenTableConfig; label: string }[] = [
    { key: 'moduleName', label: '模块名' },
    { key: 'businessName', label: '业务名' },
    { key: 'className', label: '实体类名' },
    { key: 'functionName', label: '功能名' },
    { key: 'packageName', label: '包路径' },
    { key: 'permissionPrefix', label: '权限前缀' },
    { key: 'apiResource', label: 'API 资源名' },
  ]
  for (const item of required) {
    const value = config[item.key]
    if (value == null || String(value).trim() === '') {
      ElMessage.warning(`请填写${item.label}`)
      return false
    }
  }
  const tpl = config.tplType || 'crud'
  if (tpl === 'tree') {
    if (!config.treeParentField?.trim()) {
      ElMessage.warning('树模板需配置父级字段')
      return false
    }
    if (!config.treeLabelField?.trim()) {
      ElMessage.warning('树模板需配置显示名字段')
      return false
    }
  }
  if (tpl === 'master') {
    if (!config.subTableName?.trim() || !config.subBusinessName?.trim() || !config.subClassName?.trim()) {
      ElMessage.warning('主子表需配置子表名 / 子业务名 / 子类名')
      return false
    }
    if (!config.subFkField?.trim()) {
      ElMessage.warning('主子表需配置子表外键字段')
      return false
    }
    if (!config.subColumns?.length) {
      ElMessage.warning('主子表需加载或配置子表列')
      return false
    }
  }
  return true
}

function payload(): GenTableConfig {
  return {
    ...config,
    columns: [...config.columns],
    subColumns: config.subColumns ? [...config.subColumns] : [],
  }
}

async function onPreview() {
  if (!validateConfig()) return
  previewLoading.value = true
  try {
    previewFiles.value = await previewGenCode(payload())
    step.value = 2
    ElMessage.success('预览已生成')
  } catch {
    // request 工具已提示错误
  } finally {
    previewLoading.value = false
  }
}

async function onDownload() {
  if (!validateConfig()) return
  downloadLoading.value = true
  try {
    await downloadGenCode(payload())
    ElMessage.success('ZIP 已开始下载')
  } catch {
    ElMessage.error('下载失败，请稍后重试')
  } finally {
    downloadLoading.value = false
  }
}

async function onSave() {
  if (!validateConfig()) return
  saveLoading.value = true
  try {
    await saveGenConfig(payload())
    ElMessage.success('配置已保存')
    pickerRef.value?.reloadSaved?.()
  } catch {
    // request 工具已提示错误
  } finally {
    saveLoading.value = false
  }
}

async function onRemoveSaved() {
  if (!config.tableName) {
    ElMessage.warning('无表名可删')
    return
  }
  try {
    await removeGenSavedConfig(config.tableName)
    ElMessage.success('已删除库内配置')
    pickerRef.value?.reloadSaved?.()
  } catch {
    // request 工具已提示错误
  }
}

/** 用库表默认列合并当前配置（保留用户改过的 javaField/query/dict 等）。 */
async function onSyncColumns() {
  if (!config.tableName) {
    ElMessage.warning('请先选择数据表')
    return
  }
  syncLoading.value = true
  try {
    const fresh = await fetchGenTableConfig(config.tableName)
    const oldByName = new Map(config.columns.map((c) => [c.columnName, c]))
    config.columns = fresh.columns.map((col) => {
      const prev = oldByName.get(col.columnName)
      if (!prev) return col
      return {
        ...col,
        javaField: prev.javaField || col.javaField,
        javaType: prev.javaType || col.javaType,
        columnComment: prev.columnComment || col.columnComment,
        list: prev.list,
        form: prev.form,
        required: prev.required,
        queryType: prev.queryType,
        dictType: prev.dictType,
      }
    })
    config.hasDeleted = fresh.hasDeleted
    config.extendsAudit = fresh.extendsAudit
    ElMessage.success('列已同步合并')
  } finally {
    syncLoading.value = false
  }
}

async function onLoadSubColumns() {
  if (!config.subTableName?.trim()) {
    ElMessage.warning('请先填写子表名')
    return
  }
  configLoading.value = true
  try {
    const sub = await fetchGenTableConfig(config.subTableName.trim())
    config.subColumns = sub.columns
    if (!config.subBusinessName) config.subBusinessName = sub.businessName
    if (!config.subClassName) config.subClassName = sub.className
    if (!config.subFunctionName) config.subFunctionName = sub.functionName
    ElMessage.success('子表列已加载')
  } finally {
    configLoading.value = false
  }
}

onMounted(() => {
  loadDictTypes()
  loadMenuTree()
})
</script>

<template>
  <el-card shadow="never">
    <el-steps :active="step" finish-status="success" align-center style="margin-bottom: 20px">
      <el-step title="选择来源" />
      <el-step title="配置字段" />
      <el-step title="预览下载" />
    </el-steps>

    <div v-if="contextTitle && step > 0" class="context-bar">{{ contextTitle }}</div>

    <GenTablePicker
      ref="pickerRef"
      v-show="step === 0"
      :loading-select="configLoading"
      :selected-table="selectedTable"
      @select-table="loadConfigFromTable"
      @select-entity="loadConfigFromEntity"
      @select-saved="loadConfigFromSaved"
    />

    <div v-show="step === 1" v-loading="configLoading">
      <GenConfigPanel
        :config="config"
        :dict-types="dictTypes"
        :dict-types-loading="dictTypesLoading"
        :menu-tree="menuTree"
        :preview-loading="previewLoading"
        :download-loading="downloadLoading"
        :save-loading="saveLoading"
        :sync-loading="syncLoading"
        @back="step = 0"
        @preview="onPreview"
        @download="onDownload"
        @save="onSave"
        @remove-saved="onRemoveSaved"
        @sync-columns="onSyncColumns"
        @load-sub-columns="onLoadSubColumns"
      />
    </div>

    <GenPreviewPanel
      v-show="step === 2"
      :files="previewFiles"
      :preview-loading="previewLoading"
      :download-loading="downloadLoading"
      @back="step = 1"
      @refresh="onPreview"
      @download="onDownload"
    />
  </el-card>
</template>

<style scoped>
.context-bar {
  margin-bottom: 12px;
  padding: 8px 12px;
  border-radius: 4px;
  background: var(--el-fill-color-light);
  color: var(--el-text-color-regular);
  font-size: 13px;
}
</style>
