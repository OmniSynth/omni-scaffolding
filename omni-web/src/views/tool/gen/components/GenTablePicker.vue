<script setup lang="ts">
import { onMounted, ref, watch } from 'vue'
import {
  fetchGenEntities,
  fetchGenSavedConfigs,
  type GenConfigSummary,
  type GenEntityRef,
} from '@/api/tool/gen'
import { fetchGenTables } from '@/api/tool/gen'
import type { MysqlTableView } from '@/types/api'

const props = withDefaults(
  defineProps<{
    loadingSelect?: boolean
    selectedTable?: string
  }>(),
  {
    loadingSelect: false,
    selectedTable: '',
  },
)

const emit = defineEmits<{
  selectTable: [table: string]
  selectEntity: [className: string]
  selectSaved: [table: string]
}>()

const sourceTab = ref<'table' | 'entity' | 'saved'>('table')

const tablesLoading = ref(false)
const tables = ref<MysqlTableView[]>([])
const tableKeyword = ref('')
const tablePage = ref(1)
const tableSize = ref(10)
const tableTotal = ref(0)
const hideSysTables = ref(true)

const entitiesLoading = ref(false)
const entities = ref<GenEntityRef[]>([])
const entityKeyword = ref('')

const savedLoading = ref(false)
const savedConfigs = ref<GenConfigSummary[]>([])

async function loadTables() {
  tablesLoading.value = true
  try {
    const data = await fetchGenTables({
      keyword: tableKeyword.value || undefined,
      page: tablePage.value,
      size: tableSize.value,
      hideSysTables: hideSysTables.value,
    })
    tables.value = data.records
    tablePage.value = data.page
    tableSize.value = data.size
    tableTotal.value = data.total
  } finally {
    tablesLoading.value = false
  }
}

async function loadEntities() {
  entitiesLoading.value = true
  try {
    const list = await fetchGenEntities()
    const kw = entityKeyword.value.trim().toLowerCase()
    entities.value = kw
      ? list.filter(
          (e) =>
            e.simpleName.toLowerCase().includes(kw) ||
            e.tableName.toLowerCase().includes(kw) ||
            e.className.toLowerCase().includes(kw),
        )
      : list
  } finally {
    entitiesLoading.value = false
  }
}

async function loadSaved() {
  savedLoading.value = true
  try {
    savedConfigs.value = await fetchGenSavedConfigs()
  } finally {
    savedLoading.value = false
  }
}

function searchTables() {
  tablePage.value = 1
  loadTables()
}

watch(hideSysTables, () => {
  tablePage.value = 1
  loadTables()
})

watch(sourceTab, (tab) => {
  if (tab === 'entity') loadEntities()
  if (tab === 'saved') loadSaved()
})

onMounted(loadTables)

defineExpose({ reload: loadTables, reloadSaved: loadSaved })
</script>

<template>
  <div>
    <el-tabs v-model="sourceTab">
      <el-tab-pane label="数据库表" name="table" />
      <el-tab-pane label="Entity 反向" name="entity" />
      <el-tab-pane label="已保存配置" name="saved" />
    </el-tabs>

    <div v-show="sourceTab === 'table'">
      <div class="toolbar">
        <el-input
          v-model="tableKeyword"
          clearable
          placeholder="表名关键字"
          style="width: 220px"
          @keyup.enter="searchTables"
        />
        <el-checkbox v-model="hideSysTables">隐藏 sys_* 表</el-checkbox>
        <el-button v-permission="'tool:gen:query'" type="primary" :loading="tablesLoading" @click="searchTables">
          查询
        </el-button>
      </div>
      <el-table
        v-loading="tablesLoading"
        :data="tables"
        stripe
        highlight-current-row
        @row-click="(row: MysqlTableView) => emit('selectTable', row.name)"
      >
        <el-table-column prop="name" label="表名" min-width="180" />
        <el-table-column prop="comment" label="注释" min-width="200" show-overflow-tooltip />
        <el-table-column prop="engine" label="引擎" width="100" />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button
              v-permission="'tool:gen:query'"
              link
              type="primary"
              :loading="props.loadingSelect && props.selectedTable === row.name"
              @click.stop="emit('selectTable', row.name)"
            >
              选择
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pager">
        <el-pagination
          v-model:current-page="tablePage"
          v-model:page-size="tableSize"
          background
          layout="total, sizes, prev, pager, next, jumper"
          :total="tableTotal"
          :page-sizes="[10, 20, 50, 100]"
          @current-change="loadTables"
          @size-change="
            () => {
              tablePage = 1
              loadTables()
            }
          "
        />
      </div>
    </div>

    <div v-show="sourceTab === 'entity'">
      <div class="toolbar">
        <el-input
          v-model="entityKeyword"
          clearable
          placeholder="类名 / 表名"
          style="width: 220px"
          @keyup.enter="loadEntities"
        />
        <el-button v-permission="'tool:gen:query'" type="primary" :loading="entitiesLoading" @click="loadEntities">
          刷新
        </el-button>
      </div>
      <el-table
        v-loading="entitiesLoading"
        :data="entities"
        stripe
        @row-click="(row: GenEntityRef) => emit('selectEntity', row.className)"
      >
        <el-table-column prop="simpleName" label="Entity" min-width="140" />
        <el-table-column prop="tableName" label="表名" min-width="160" />
        <el-table-column prop="moduleName" label="模块" width="100" />
        <el-table-column prop="className" label="全限定名" min-width="280" show-overflow-tooltip />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button
              v-permission="'tool:gen:query'"
              link
              type="primary"
              :loading="props.loadingSelect"
              @click.stop="emit('selectEntity', row.className)"
            >
              选择
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <p class="hint">从 JPA Entity 反推配置；不会重新生成 Entity 文件（Entity 为 Schema 真源）。</p>
    </div>

    <div v-show="sourceTab === 'saved'">
      <div class="toolbar">
        <el-button v-permission="'tool:gen:query'" type="primary" :loading="savedLoading" @click="loadSaved">
          刷新
        </el-button>
      </div>
      <el-table
        v-loading="savedLoading"
        :data="savedConfigs"
        stripe
        @row-click="(row: GenConfigSummary) => emit('selectSaved', row.tableName)"
      >
        <el-table-column prop="tableName" label="表名" min-width="160" />
        <el-table-column prop="functionName" label="功能名" min-width="140" />
        <el-table-column prop="tplType" label="模板" width="100" />
        <el-table-column prop="updatedAt" label="更新时间" min-width="180" />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button
              v-permission="'tool:gen:query'"
              link
              type="primary"
              :loading="props.loadingSelect && props.selectedTable === row.tableName"
              @click.stop="emit('selectSaved', row.tableName)"
            >
              加载
            </el-button>
          </template>
        </el-table-column>
      </el-table>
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
.pager {
  display: flex;
  justify-content: flex-end;
  margin-top: 12px;
}
.hint {
  margin-top: 12px;
  color: var(--el-text-color-secondary);
  font-size: 13px;
}
</style>
