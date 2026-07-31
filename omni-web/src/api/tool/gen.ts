import type { DictTypeView, MysqlTableView, PageResult } from '@/types/api'
import { deleteData, downloadBlobPost, getData, postData, putData } from '@/utils/request'

export type GenQueryType = 'NONE' | 'EQ' | 'LIKE' | 'BETWEEN' | 'IN' | 'GT' | 'LT'
export type GenTplType = 'crud' | 'tree' | 'master'

export interface GenColumnConfig {
  columnName: string
  columnType: string
  columnComment: string
  javaField: string
  javaType: string
  pk: boolean
  increment: boolean
  nullable: boolean
  list: boolean
  form: boolean
  required: boolean
  queryType: GenQueryType
  dictType?: string
  audit: boolean
  logicDelete: boolean
}

export interface GenTableConfig {
  tableName: string
  tableComment?: string
  tplType?: GenTplType
  treeParentField?: string
  treeLabelField?: string
  subTableName?: string
  subBusinessName?: string
  subClassName?: string
  subFunctionName?: string
  subFkField?: string
  subFkColumn?: string
  subColumns?: GenColumnConfig[]
  moduleName: string
  businessName: string
  /** REST 资源段，默认 businessName + 's' */
  apiResource?: string
  className: string
  functionName: string
  packageName: string
  permissionPrefix: string
  author?: string
  menuParentId: number
  menuIdStart: number
  menuSort?: number
  hasDeleted?: boolean
  extendsAudit?: boolean
  pkField?: string
  pkJavaType?: string
  pkColumn?: string
  columns: GenColumnConfig[]
}

export interface GenConfigSummary {
  tableName: string
  functionName?: string
  className?: string
  tplType?: string
  updatedAt?: string
}

export interface GenEntityRef {
  className: string
  simpleName: string
  tableName: string
  moduleName: string
}

export interface GenFileView {
  path: string
  content: string
}

export function fetchGenTables(params?: {
  keyword?: string
  page?: number
  size?: number
  hideSysTables?: boolean
}): Promise<PageResult<MysqlTableView>> {
  return getData<PageResult<MysqlTableView>>('/tool/gen/tables', params)
}

export function fetchGenTableConfig(table: string): Promise<GenTableConfig> {
  return getData<GenTableConfig>(`/tool/gen/tables/${encodeURIComponent(table)}/columns`)
}

export function fetchGenDictTypes(): Promise<DictTypeView[]> {
  return getData<DictTypeView[]>('/tool/gen/dict-types')
}

export function fetchGenSavedConfigs(): Promise<GenConfigSummary[]> {
  return getData<GenConfigSummary[]>('/tool/gen/configs')
}

export function loadGenSavedConfig(table: string): Promise<GenTableConfig> {
  return getData<GenTableConfig>(`/tool/gen/configs/${encodeURIComponent(table)}`)
}

export function saveGenConfig(config: GenTableConfig): Promise<GenConfigSummary> {
  return putData<GenConfigSummary>('/tool/gen/configs', config)
}

export function removeGenSavedConfig(table: string): Promise<void> {
  return deleteData(`/tool/gen/configs/${encodeURIComponent(table)}`)
}

export function fetchGenEntities(): Promise<GenEntityRef[]> {
  return getData<GenEntityRef[]>('/tool/gen/entities')
}

export function fetchGenConfigFromEntity(className: string): Promise<GenTableConfig> {
  return getData<GenTableConfig>('/tool/gen/entities/config', { className })
}

export function previewGenCode(config: GenTableConfig): Promise<GenFileView[]> {
  return postData<GenFileView[]>('/tool/gen/preview', config)
}

export function downloadGenCode(config: GenTableConfig): Promise<void> {
  const name = (config.className || 'gen') + '-gen.zip'
  return downloadBlobPost('/tool/gen/download', config, name)
}
