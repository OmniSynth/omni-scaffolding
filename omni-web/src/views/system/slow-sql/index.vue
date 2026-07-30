<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getSlowSqlLog, removeSlowSqlLog, removeSlowSqlLogs, searchSlowSqlLogs } from '@/api/system/slowSql'
import type { SlowSqlLogView } from '@/types/api'

const loading = ref(false)
const rows = ref<SlowSqlLogView[]>([])
const page = ref(1)
const size = ref(10)
const total = ref(0)
const detailVisible = ref(false)
const current = ref<SlowSqlLogView | null>(null)
const selectedIds = ref<number[]>([])
const query = reactive({
  keyword: '',
  minCostMs: undefined as number | undefined,
  datasource: '',
})

async function load() {
  loading.value = true
  try {
    const data = await searchSlowSqlLogs({
      keyword: query.keyword || undefined,
      minCostMs: query.minCostMs,
      datasource: query.datasource || undefined,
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

function reset() {
  query.keyword = ''
  query.minCostMs = undefined
  query.datasource = ''
  page.value = 1
  load()
}

function onPageChange(p: number) {
  page.value = p
  load()
}

function onSizeChange(s: number) {
  size.value = s
  page.value = 1
  load()
}

function onSelectionChange(selection: SlowSqlLogView[]) {
  selectedIds.value = selection.map((row) => row.id)
}

async function openDetail(row: SlowSqlLogView) {
  current.value = await getSlowSqlLog(row.id)
  detailVisible.value = true
}

async function onRemove(row: SlowSqlLogView) {
  await ElMessageBox.confirm(`确认删除慢 SQL 日志 #${row.id}？`, '提示', { type: 'warning' })
  await removeSlowSqlLog(row.id)
  ElMessage.success('已删除')
  await load()
}

async function onBatchRemove() {
  if (!selectedIds.value.length) {
    ElMessage.warning('请先勾选要删除的记录')
    return
  }
  await ElMessageBox.confirm(`确认删除选中的 ${selectedIds.value.length} 条记录？`, '提示', { type: 'warning' })
  await removeSlowSqlLogs(selectedIds.value)
  ElMessage.success('已删除')
  selectedIds.value = []
  await load()
}

onMounted(load)
</script>

<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-input
        v-model="query.keyword"
        clearable
        placeholder="SQL 关键字"
        style="width: 220px"
        @keyup.enter="onSearch"
      />
      <el-input-number
        v-model="query.minCostMs"
        :min="0"
        :controls="false"
        placeholder="最小耗时(ms)"
        style="width: 160px"
      />
      <el-select v-model="query.datasource" clearable placeholder="数据源" style="width: 140px">
        <el-option label="master" value="master" />
        <el-option label="slave" value="slave" />
      </el-select>
      <el-button v-permission="'system:slowSql:query'" type="primary" @click="onSearch">查询</el-button>
      <el-button @click="reset">重置</el-button>
      <el-button
        v-permission="'system:slowSql:remove'"
        type="danger"
        plain
        :disabled="!selectedIds.length"
        @click="onBatchRemove"
      >
        批量删除
      </el-button>
    </div>
    <el-table v-loading="loading" :data="rows" stripe @selection-change="onSelectionChange">
      <el-table-column type="selection" width="48" />
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column prop="costMs" label="耗时(ms)" width="100" />
      <el-table-column prop="datasource" label="数据源" width="100" />
      <el-table-column prop="username" label="用户" width="120" />
      <el-table-column prop="requestUri" label="URI" min-width="160" show-overflow-tooltip />
      <el-table-column prop="sqlText" label="SQL" min-width="280" show-overflow-tooltip />
      <el-table-column prop="createdAt" label="记录时间" width="180" />
      <el-table-column label="操作" width="140" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDetail(row)">详情</el-button>
          <el-button v-permission="'system:slowSql:remove'" link type="danger" @click="onRemove(row)">
            删除
          </el-button>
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
        @current-change="onPageChange"
        @size-change="onSizeChange"
      />
    </div>
  </el-card>

  <el-dialog v-model="detailVisible" title="慢 SQL 详情" width="720px">
    <el-descriptions v-if="current" :column="1" border>
      <el-descriptions-item label="耗时">{{ current.costMs }} ms</el-descriptions-item>
      <el-descriptions-item label="数据源">{{ current.datasource || '-' }}</el-descriptions-item>
      <el-descriptions-item label="用户">{{ current.username || '-' }}</el-descriptions-item>
      <el-descriptions-item label="URI">{{ current.requestUri || '-' }}</el-descriptions-item>
      <el-descriptions-item label="TraceId">{{ current.traceId || '-' }}</el-descriptions-item>
      <el-descriptions-item label="时间">{{ current.createdAt }}</el-descriptions-item>
      <el-descriptions-item label="SQL">
        <pre class="sql">{{ current.sqlText }}</pre>
      </el-descriptions-item>
    </el-descriptions>
  </el-dialog>
</template>

<style scoped>
.toolbar {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 16px;
}
.pager {
  display: flex;
  justify-content: flex-end;
  margin-top: 16px;
}
.sql {
  margin: 0;
  white-space: pre-wrap;
  word-break: break-all;
  font-size: 12px;
  line-height: 1.5;
  max-height: 360px;
  overflow: auto;
}
</style>
