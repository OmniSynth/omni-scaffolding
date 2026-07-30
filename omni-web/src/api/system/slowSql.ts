import type { PageQuery, PageResult, SlowSqlLogView } from '@/types/api'
import { deleteData, getData } from '@/utils/request'

export function searchSlowSqlLogs(params?: PageQuery & {
  keyword?: string
  minCostMs?: number
  datasource?: string
}): Promise<PageResult<SlowSqlLogView>> {
  return getData<PageResult<SlowSqlLogView>>('/system/slow-sql-logs', params)
}

export function getSlowSqlLog(id: number): Promise<SlowSqlLogView> {
  return getData<SlowSqlLogView>(`/system/slow-sql-logs/${id}`)
}

export function removeSlowSqlLog(id: number): Promise<void> {
  return deleteData(`/system/slow-sql-logs/${id}`)
}

export function removeSlowSqlLogs(ids: number[]): Promise<void> {
  return deleteData('/system/slow-sql-logs', ids)
}
