import type {
  AnalyticsEventDetailView,
  AnalyticsOverviewView,
  AnalyticsTopNView,
  AnalyticsTrendPointView,
  PageQuery,
  PageResult,
} from '@/types/api'
import { getData } from '@/utils/request'

export function getAnalyticsOverview(params: {
  envId: number
  eventName: string
  from?: string
  to?: string
}): Promise<AnalyticsOverviewView> {
  return getData<AnalyticsOverviewView>('/analytics/reports/overview', params)
}

export function getAnalyticsTrend(params: {
  envId: number
  eventName: string
  from?: string
  to?: string
  granularity?: string
}): Promise<AnalyticsTrendPointView[]> {
  return getData<AnalyticsTrendPointView[]>('/analytics/reports/trend', params)
}

export function getAnalyticsTopN(params: {
  envId: number
  eventName: string
  dimKey: string
  from?: string
  to?: string
  limit?: number
}): Promise<AnalyticsTopNView[]> {
  return getData<AnalyticsTopNView[]>('/analytics/reports/topn', params)
}

export function listAnalyticsEventDetails(
  params: PageQuery & {
    envId: number
    userId?: string
    eventName?: string
    from?: string
    to?: string
  },
): Promise<PageResult<AnalyticsEventDetailView>> {
  return getData<PageResult<AnalyticsEventDetailView>>('/analytics/events', params)
}
