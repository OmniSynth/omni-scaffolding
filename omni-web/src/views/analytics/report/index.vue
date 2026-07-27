<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { listAnalyticsApps, listAnalyticsEnvs } from '@/api/analytics/app'
import { getAnalyticsOverview, getAnalyticsTopN, getAnalyticsTrend } from '@/api/analytics/report'
import type {
  AnalyticsAppView,
  AnalyticsEnvView,
  AnalyticsOverviewView,
  AnalyticsTopNView,
  AnalyticsTrendPointView,
} from '@/types/api'

const apps = ref<AnalyticsAppView[]>([])
const envs = ref<AnalyticsEnvView[]>([])
const appId = ref<number | null>(null)
const envId = ref<number | null>(null)
const eventName = ref('page_view')
const dimKey = ref('channel')
const from = ref('')
const to = ref('')
const loading = ref(false)
const overview = ref<AnalyticsOverviewView | null>(null)
const trend = ref<AnalyticsTrendPointView[]>([])
const topn = ref<AnalyticsTopNView[]>([])

async function loadApps() {
  const data = await listAnalyticsApps({ page: 1, size: 100 })
  apps.value = data.records
}

async function onAppChange(id: number) {
  appId.value = id
  envs.value = await listAnalyticsEnvs(id)
  envId.value = envs.value[0]?.id ?? null
}

async function query() {
  if (envId.value == null) {
    ElMessage.warning('请选择环境')
    return
  }
  loading.value = true
  try {
    const params = {
      envId: envId.value,
      eventName: eventName.value,
      from: from.value || undefined,
      to: to.value || undefined,
    }
    overview.value = await getAnalyticsOverview(params)
    trend.value = await getAnalyticsTrend({ ...params, granularity: 'day' })
    topn.value = await getAnalyticsTopN({ ...params, dimKey: dimKey.value, limit: 10 })
  } finally {
    loading.value = false
  }
}

onMounted(async () => {
  await loadApps()
  if (apps.value[0]) await onAppChange(apps.value[0].id)
})
</script>

<template>
  <el-card shadow="never" v-loading="loading">
    <div class="toolbar">
      <el-select v-model="appId" placeholder="应用" style="width: 180px" @change="onAppChange">
        <el-option v-for="a in apps" :key="a.id" :label="a.name" :value="a.id" />
      </el-select>
      <el-select v-model="envId" placeholder="环境" style="width: 160px">
        <el-option v-for="e in envs" :key="e.id" :label="`${e.name} (${e.envCode})`" :value="e.id" />
      </el-select>
      <el-input v-model="eventName" placeholder="事件名" style="width: 140px" />
      <el-input v-model="dimKey" placeholder="维度" style="width: 120px" />
      <el-date-picker v-model="from" type="date" value-format="YYYY-MM-DD" placeholder="开始" />
      <el-date-picker v-model="to" type="date" value-format="YYYY-MM-DD" placeholder="结束" />
      <el-button v-permission="'analytics:report:query'" type="primary" @click="query">查询</el-button>
    </div>

    <el-row :gutter="16" class="cards" v-if="overview">
      <el-col :span="8">
        <el-statistic title="PV" :value="overview.pv" />
      </el-col>
      <el-col :span="8">
        <el-statistic title="UV（约）" :value="overview.uvApprox" />
      </el-col>
      <el-col :span="8">
        <div class="hint">事件：{{ overview.eventName }}</div>
      </el-col>
    </el-row>

    <el-divider>趋势</el-divider>
    <el-table :data="trend" border stripe size="small">
      <el-table-column prop="bucket" label="时间" />
      <el-table-column prop="pv" label="PV" />
      <el-table-column prop="uvApprox" label="UV（约）" />
    </el-table>

    <el-divider>维度 TopN（{{ dimKey }}）</el-divider>
    <el-table :data="topn" border stripe size="small">
      <el-table-column prop="dimValue" label="维度值" />
      <el-table-column prop="pv" label="PV" />
      <el-table-column prop="uvApprox" label="UV（约）" />
    </el-table>
  </el-card>
</template>

<style scoped>
.toolbar {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  margin-bottom: 16px;
}
.cards {
  margin-bottom: 8px;
}
.hint {
  color: var(--el-text-color-secondary);
  padding-top: 28px;
}
</style>
