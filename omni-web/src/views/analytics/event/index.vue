<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { listAnalyticsApps, listAnalyticsEnvs } from '@/api/analytics/app'
import { listAnalyticsEventDetails } from '@/api/analytics/report'
import type { AnalyticsAppView, AnalyticsEnvView, AnalyticsEventDetailView } from '@/types/api'

const apps = ref<AnalyticsAppView[]>([])
const envs = ref<AnalyticsEnvView[]>([])
const appId = ref<number | null>(null)
const envId = ref<number | null>(null)
const userId = ref('')
const eventName = ref('')
const from = ref('')
const to = ref('')
const page = ref(1)
const size = ref(10)
const total = ref(0)
const rows = ref<AnalyticsEventDetailView[]>([])
const loading = ref(false)

async function loadApps() {
  const data = await listAnalyticsApps({ page: 1, size: 100 })
  apps.value = data.records
}

async function onAppChange(id: number) {
  appId.value = id
  envs.value = await listAnalyticsEnvs(id)
  envId.value = envs.value[0]?.id ?? null
}

async function load() {
  if (envId.value == null) {
    ElMessage.warning('请选择环境')
    return
  }
  loading.value = true
  try {
    const data = await listAnalyticsEventDetails({
      envId: envId.value,
      userId: userId.value || undefined,
      eventName: eventName.value || undefined,
      from: from.value || undefined,
      to: to.value || undefined,
      page: page.value,
      size: size.value,
    })
    rows.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

function onSearch() {
  page.value = 1
  load()
}

onMounted(async () => {
  await loadApps()
  if (apps.value[0]) await onAppChange(apps.value[0].id)
})
</script>

<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-select v-model="appId" placeholder="应用" style="width: 160px" @change="onAppChange">
        <el-option v-for="a in apps" :key="a.id" :label="a.name" :value="a.id" />
      </el-select>
      <el-select v-model="envId" placeholder="环境" style="width: 150px">
        <el-option v-for="e in envs" :key="e.id" :label="`${e.name} (${e.envCode})`" :value="e.id" />
      </el-select>
      <el-input v-model="userId" clearable placeholder="userId" style="width: 140px" />
      <el-input v-model="eventName" clearable placeholder="事件名" style="width: 140px" />
      <el-date-picker v-model="from" type="date" value-format="YYYY-MM-DD" placeholder="开始" />
      <el-date-picker v-model="to" type="date" value-format="YYYY-MM-DD" placeholder="结束" />
      <el-button v-permission="'analytics:event:query'" type="primary" @click="onSearch">查询</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" border stripe>
      <el-table-column prop="eventTime" label="时间" min-width="170" />
      <el-table-column prop="eventName" label="事件" width="120" />
      <el-table-column prop="userId" label="用户" width="120" />
      <el-table-column prop="channel" label="渠道" width="100" />
      <el-table-column prop="os" label="OS" width="90" />
      <el-table-column prop="platform" label="平台" width="90" />
      <el-table-column prop="appVersion" label="版本" width="90" />
      <el-table-column prop="eventId" label="eventId" min-width="160" show-overflow-tooltip />
    </el-table>
    <div class="pager">
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        layout="total, prev, pager, next"
        :total="total"
        @current-change="load"
        @size-change="onSearch"
      />
    </div>
  </el-card>
</template>

<style scoped>
.toolbar {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  margin-bottom: 12px;
}
.pager {
  margin-top: 12px;
  display: flex;
  justify-content: flex-end;
}
</style>
