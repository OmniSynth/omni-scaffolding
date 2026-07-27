<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import {
  bindAnalyticsKey,
  createAnalyticsApp,
  createAnalyticsDim,
  createAnalyticsEnv,
  createAnalyticsEvent,
  listAnalyticsApps,
  listAnalyticsDims,
  listAnalyticsEnvs,
  listAnalyticsEvents,
  removeAnalyticsApp,
  removeAnalyticsDim,
  removeAnalyticsEnv,
  removeAnalyticsEvent,
  unbindAnalyticsKey,
  updateAnalyticsApp,
} from '@/api/analytics/app'
import { listOpenClients } from '@/api/open/client'
import type {
  AnalyticsAppView,
  AnalyticsDimDefView,
  AnalyticsEnvView,
  AnalyticsEventDefView,
  OpenClientView,
} from '@/types/api'

const loading = ref(false)
const rows = ref<AnalyticsAppView[]>([])
const keyword = ref('')
const page = ref(1)
const size = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const editingId = ref<number | null>(null)
const formRef = ref<FormInstance>()
const form = reactive({ code: '', name: '', remark: '', status: true })
const rules: FormRules = {
  code: [{ required: true, message: '请输入应用编码', trigger: 'blur' }],
  name: [{ required: true, message: '请输入应用名称', trigger: 'blur' }],
}

const envDrawer = ref(false)
const currentApp = ref<AnalyticsAppView | null>(null)
const envs = ref<AnalyticsEnvView[]>([])
const envForm = reactive({ envCode: 'prod', name: '生产', remark: '', status: true })

const selectedEnvId = ref<number | null>(null)
const events = ref<AnalyticsEventDefView[]>([])
const dims = ref<AnalyticsDimDefView[]>([])
const eventForm = reactive({ eventName: '', displayName: '', remark: '', status: true })
const dimForm = reactive({ dimKey: '', displayName: '', remark: '', status: true })
const clients = ref<OpenClientView[]>([])
const bindClientId = ref<number | null>(null)

async function load() {
  loading.value = true
  try {
    const data = await listAnalyticsApps({
      keyword: keyword.value || undefined,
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

function openCreate() {
  editingId.value = null
  Object.assign(form, { code: '', name: '', remark: '', status: true })
  dialogVisible.value = true
}

function openEdit(row: AnalyticsAppView) {
  editingId.value = row.id
  Object.assign(form, { code: row.code, name: row.name, remark: row.remark || '', status: row.status })
  dialogVisible.value = true
}

async function submit() {
  if (!formRef.value) return
  await formRef.value.validate()
  if (editingId.value == null) {
    await createAnalyticsApp({ ...form })
    ElMessage.success('创建成功')
  } else {
    await updateAnalyticsApp(editingId.value, { ...form })
    ElMessage.success('更新成功')
  }
  dialogVisible.value = false
  await load()
}

async function onRemove(row: AnalyticsAppView) {
  await ElMessageBox.confirm(`确认删除应用 ${row.name}？`, '提示', { type: 'warning' })
  await removeAnalyticsApp(row.id)
  ElMessage.success('已删除')
  await load()
}

async function openEnvs(row: AnalyticsAppView) {
  currentApp.value = row
  envDrawer.value = true
  selectedEnvId.value = null
  events.value = []
  dims.value = []
  await refreshEnvs()
  const clientPage = await listOpenClients({ page: 1, size: 100 })
  clients.value = clientPage.records
}

async function refreshEnvs() {
  if (!currentApp.value) return
  envs.value = await listAnalyticsEnvs(currentApp.value.id)
}

async function createEnv() {
  if (!currentApp.value) return
  await createAnalyticsEnv(currentApp.value.id, { ...envForm })
  ElMessage.success('环境已创建（含默认维度）')
  Object.assign(envForm, { envCode: 'dev', name: '开发', remark: '', status: true })
  await refreshEnvs()
}

async function onRemoveEnv(env: AnalyticsEnvView) {
  await ElMessageBox.confirm(`确认删除环境 ${env.name}？`, '提示', { type: 'warning' })
  await removeAnalyticsEnv(env.id)
  ElMessage.success('已删除')
  if (selectedEnvId.value === env.id) {
    selectedEnvId.value = null
    events.value = []
    dims.value = []
  }
  await refreshEnvs()
}

async function selectEnv(env: AnalyticsEnvView) {
  selectedEnvId.value = env.id
  events.value = await listAnalyticsEvents(env.id)
  dims.value = await listAnalyticsDims(env.id)
}

async function onBindKey() {
  if (!selectedEnvId.value || bindClientId.value == null) {
    ElMessage.warning('请选择开放客户端')
    return
  }
  await bindAnalyticsKey(selectedEnvId.value, { openClientId: bindClientId.value })
  ElMessage.success('绑定成功')
  bindClientId.value = null
  await refreshEnvs()
  const env = envs.value.find((e) => e.id === selectedEnvId.value)
  if (env) await selectEnv(env)
}

async function onUnbind(envId: number, keyId: number) {
  await unbindAnalyticsKey(envId, keyId)
  ElMessage.success('已解绑')
  await refreshEnvs()
  const env = envs.value.find((e) => e.id === envId)
  if (env) await selectEnv(env)
}

async function addEvent() {
  if (!selectedEnvId.value) return
  await createAnalyticsEvent(selectedEnvId.value, { ...eventForm })
  ElMessage.success('事件已添加')
  Object.assign(eventForm, { eventName: '', displayName: '', remark: '', status: true })
  events.value = await listAnalyticsEvents(selectedEnvId.value)
}

async function delEvent(id: number) {
  await removeAnalyticsEvent(id)
  if (selectedEnvId.value) events.value = await listAnalyticsEvents(selectedEnvId.value)
}

async function addDim() {
  if (!selectedEnvId.value) return
  await createAnalyticsDim(selectedEnvId.value, { ...dimForm })
  ElMessage.success('维度已添加')
  Object.assign(dimForm, { dimKey: '', displayName: '', remark: '', status: true })
  dims.value = await listAnalyticsDims(selectedEnvId.value)
}

async function delDim(id: number) {
  await removeAnalyticsDim(id)
  if (selectedEnvId.value) dims.value = await listAnalyticsDims(selectedEnvId.value)
}

onMounted(load)
</script>

<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-input v-model="keyword" clearable placeholder="编码/名称" style="width: 220px" @keyup.enter="onSearch" />
      <el-button v-permission="'analytics:app:query'" type="primary" @click="onSearch">查询</el-button>
      <el-button v-permission="'analytics:app:add'" type="success" @click="openCreate">新增</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" border stripe>
      <el-table-column prop="code" label="编码" min-width="120" />
      <el-table-column prop="name" label="名称" min-width="140" />
      <el-table-column prop="envCount" label="环境数" width="90" />
      <el-table-column prop="status" label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="row.status ? 'success' : 'info'">{{ row.status ? '启用' : '停用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" min-width="160" show-overflow-tooltip />
      <el-table-column label="操作" width="220" fixed="right">
        <template #default="{ row }">
          <el-button v-permission="'analytics:app:query'" link type="primary" @click="openEnvs(row)">环境</el-button>
          <el-button v-permission="'analytics:app:edit'" link type="primary" @click="openEdit(row)">编辑</el-button>
          <el-button v-permission="'analytics:app:remove'" link type="danger" @click="onRemove(row)">删除</el-button>
        </template>
      </el-table-column>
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

    <el-dialog v-model="dialogVisible" :title="editingId == null ? '新增应用' : '编辑应用'" width="480px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="编码" prop="code">
          <el-input v-model="form.code" :disabled="editingId != null" />
        </el-form-item>
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">确定</el-button>
      </template>
    </el-dialog>

    <el-drawer v-model="envDrawer" size="720px" :title="`环境管理 - ${currentApp?.name || ''}`">
      <div class="env-create">
        <el-input v-model="envForm.envCode" placeholder="envCode" style="width: 100px" />
        <el-input v-model="envForm.name" placeholder="名称" style="width: 120px" />
        <el-button v-permission="'analytics:app:edit'" type="primary" @click="createEnv">新增环境</el-button>
      </div>
      <el-table :data="envs" border size="small" highlight-current-row @row-click="selectEnv">
        <el-table-column prop="envCode" label="编码" width="100" />
        <el-table-column prop="name" label="名称" />
        <el-table-column label="Key" min-width="160">
          <template #default="{ row }">
            <div v-for="k in row.keys || []" :key="k.id" class="key-line">
              {{ k.openClientName || k.openClientId }}
              <el-button link type="danger" @click.stop="onUnbind(row.id, k.id)">解绑</el-button>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="80">
          <template #default="{ row }">
            <el-button link type="danger" @click.stop="onRemoveEnv(row)">删</el-button>
          </template>
        </el-table-column>
      </el-table>

      <template v-if="selectedEnvId">
        <el-divider>绑定开放客户端</el-divider>
        <div class="env-create">
          <el-select v-model="bindClientId" clearable filterable placeholder="选择客户端" style="width: 260px">
            <el-option v-for="c in clients" :key="c.id" :label="`${c.name} (${c.accessKey})`" :value="c.id" />
          </el-select>
          <el-button type="primary" @click="onBindKey">绑定</el-button>
        </div>
        <el-divider>事件字典</el-divider>
        <div class="env-create">
          <el-input v-model="eventForm.eventName" placeholder="eventName" style="width: 140px" />
          <el-input v-model="eventForm.displayName" placeholder="显示名" style="width: 120px" />
          <el-button type="primary" @click="addEvent">添加</el-button>
        </div>
        <el-table :data="events" border size="small">
          <el-table-column prop="eventName" label="事件名" />
          <el-table-column prop="displayName" label="显示名" />
          <el-table-column label="操作" width="70">
            <template #default="{ row }">
              <el-button link type="danger" @click="delEvent(row.id)">删</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-divider>受控维度</el-divider>
        <div class="env-create">
          <el-input v-model="dimForm.dimKey" placeholder="dimKey" style="width: 140px" />
          <el-input v-model="dimForm.displayName" placeholder="显示名" style="width: 120px" />
          <el-button type="primary" @click="addDim">添加</el-button>
        </div>
        <el-table :data="dims" border size="small">
          <el-table-column prop="dimKey" label="维度键" />
          <el-table-column prop="displayName" label="显示名" />
          <el-table-column label="操作" width="70">
            <template #default="{ row }">
              <el-button link type="danger" @click="delDim(row.id)">删</el-button>
            </template>
          </el-table-column>
        </el-table>
      </template>
    </el-drawer>
  </el-card>
</template>

<style scoped>
.toolbar {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}
.pager {
  margin-top: 12px;
  display: flex;
  justify-content: flex-end;
}
.env-create {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}
.key-line {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
}
</style>
