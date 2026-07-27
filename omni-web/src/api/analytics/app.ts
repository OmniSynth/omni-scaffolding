import type {
  AnalyticsAppKeyView,
  AnalyticsAppView,
  AnalyticsDimDefView,
  AnalyticsEnvView,
  AnalyticsEventDefView,
  PageQuery,
  PageResult,
} from '@/types/api'
import { deleteData, getData, postData, putData } from '@/utils/request'

export function listAnalyticsApps(
  params?: PageQuery & { keyword?: string },
): Promise<PageResult<AnalyticsAppView>> {
  return getData<PageResult<AnalyticsAppView>>('/analytics/apps', params)
}

export function createAnalyticsApp(body: {
  code: string
  name: string
  remark?: string
  status: boolean
}): Promise<AnalyticsAppView> {
  return postData<AnalyticsAppView>('/analytics/apps', body)
}

export function updateAnalyticsApp(
  id: number,
  body: { code: string; name: string; remark?: string; status: boolean },
): Promise<AnalyticsAppView> {
  return putData<AnalyticsAppView>(`/analytics/apps/${id}`, body)
}

export function removeAnalyticsApp(id: number): Promise<void> {
  return deleteData(`/analytics/apps/${id}`)
}

export function listAnalyticsEnvs(appId: number): Promise<AnalyticsEnvView[]> {
  return getData<AnalyticsEnvView[]>(`/analytics/apps/${appId}/envs`)
}

export function createAnalyticsEnv(
  appId: number,
  body: { envCode: string; name: string; remark?: string; status: boolean },
): Promise<AnalyticsEnvView> {
  return postData<AnalyticsEnvView>(`/analytics/apps/${appId}/envs`, body)
}

export function updateAnalyticsEnv(
  envId: number,
  body: { envCode: string; name: string; remark?: string; status: boolean },
): Promise<AnalyticsEnvView> {
  return putData<AnalyticsEnvView>(`/analytics/envs/${envId}`, body)
}

export function removeAnalyticsEnv(envId: number): Promise<void> {
  return deleteData(`/analytics/envs/${envId}`)
}

export function bindAnalyticsKey(
  envId: number,
  body: { openClientId: number; remark?: string },
): Promise<AnalyticsAppKeyView> {
  return postData<AnalyticsAppKeyView>(`/analytics/envs/${envId}/keys`, body)
}

export function unbindAnalyticsKey(envId: number, keyId: number): Promise<void> {
  return deleteData(`/analytics/envs/${envId}/keys/${keyId}`)
}

export function listAnalyticsEvents(envId: number): Promise<AnalyticsEventDefView[]> {
  return getData<AnalyticsEventDefView[]>(`/analytics/envs/${envId}/events`)
}

export function createAnalyticsEvent(
  envId: number,
  body: { eventName: string; displayName: string; remark?: string; status: boolean },
): Promise<AnalyticsEventDefView> {
  return postData<AnalyticsEventDefView>(`/analytics/envs/${envId}/events`, body)
}

export function updateAnalyticsEvent(
  id: number,
  body: { eventName: string; displayName: string; remark?: string; status: boolean },
): Promise<AnalyticsEventDefView> {
  return putData<AnalyticsEventDefView>(`/analytics/event-defs/${id}`, body)
}

export function removeAnalyticsEvent(id: number): Promise<void> {
  return deleteData(`/analytics/event-defs/${id}`)
}

export function listAnalyticsDims(envId: number): Promise<AnalyticsDimDefView[]> {
  return getData<AnalyticsDimDefView[]>(`/analytics/envs/${envId}/dims`)
}

export function createAnalyticsDim(
  envId: number,
  body: { dimKey: string; displayName: string; remark?: string; status: boolean },
): Promise<AnalyticsDimDefView> {
  return postData<AnalyticsDimDefView>(`/analytics/envs/${envId}/dims`, body)
}

export function updateAnalyticsDim(
  id: number,
  body: { dimKey: string; displayName: string; remark?: string; status: boolean },
): Promise<AnalyticsDimDefView> {
  return putData<AnalyticsDimDefView>(`/analytics/dim-defs/${id}`, body)
}

export function removeAnalyticsDim(id: number): Promise<void> {
  return deleteData(`/analytics/dim-defs/${id}`)
}
