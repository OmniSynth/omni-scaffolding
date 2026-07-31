<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import type { GenFileView } from '@/api/tool/gen'

const props = defineProps<{
  files: GenFileView[]
  previewLoading?: boolean
  downloadLoading?: boolean
}>()

const emit = defineEmits<{
  back: []
  refresh: []
  download: []
}>()

const activeFile = ref('')
const fileFilter = ref('')
const copyLoading = ref(false)

const filteredFiles = computed(() => {
  const kw = fileFilter.value.trim().toLowerCase()
  if (!kw) return props.files
  return props.files.filter((f) => f.path.toLowerCase().includes(kw))
})

const activeContent = computed(() => {
  const hit = props.files.find((f) => f.path === activeFile.value)
  return hit?.content || ''
})

const previewLang = computed(() => {
  const path = activeFile.value
  if (path.endsWith('.java')) return 'java'
  if (path.endsWith('.vue')) return 'vue'
  if (path.endsWith('.ts')) return 'typescript'
  if (path.endsWith('.xml')) return 'xml'
  if (path.endsWith('.sql')) return 'sql'
  if (path.endsWith('.md')) return 'markdown'
  return 'text'
})

watch(
  () => props.files,
  (files) => {
    if (!files.length) {
      activeFile.value = ''
      return
    }
    if (!files.some((f) => f.path === activeFile.value)) {
      activeFile.value = filteredFiles.value[0]?.path || files[0].path
    }
  },
  { immediate: true },
)

watch(filteredFiles, (files) => {
  if (files.length && !files.some((f) => f.path === activeFile.value)) {
    activeFile.value = files[0].path
  }
})

async function copyActiveFile() {
  if (!activeContent.value) {
    ElMessage.warning('没有可复制的内容')
    return
  }
  copyLoading.value = true
  try {
    await navigator.clipboard.writeText(activeContent.value)
    ElMessage.success('已复制到剪贴板')
  } catch {
    ElMessage.error('复制失败，请手动选择文本')
  } finally {
    copyLoading.value = false
  }
}
</script>

<template>
  <div>
    <div class="actions">
      <el-button @click="emit('back')">返回配置</el-button>
      <el-button v-permission="'tool:gen:preview'" :loading="previewLoading" @click="emit('refresh')">刷新预览</el-button>
      <el-button :loading="copyLoading" @click="copyActiveFile">复制当前文件</el-button>
      <el-button v-permission="'tool:gen:code'" type="success" :loading="downloadLoading" @click="emit('download')">
        下载 ZIP
      </el-button>
      <el-tag size="small" type="info">{{ previewLang }}</el-tag>
    </div>
    <el-row :gutter="12">
      <el-col :span="8">
        <el-input
          v-model="fileFilter"
          clearable
          size="small"
          placeholder="过滤文件路径"
          style="margin-bottom: 8px"
        />
        <el-scrollbar height="520px">
          <el-menu :default-active="activeFile" @select="(path: string) => (activeFile = path)">
            <el-menu-item v-for="f in filteredFiles" :key="f.path" :index="f.path">
              <span class="file-path" :title="f.path">{{ f.path }}</span>
            </el-menu-item>
          </el-menu>
          <el-empty v-if="!filteredFiles.length" description="无匹配文件" :image-size="60" />
        </el-scrollbar>
      </el-col>
      <el-col :span="16">
        <el-input
          type="textarea"
          :model-value="activeContent"
          :rows="28"
          readonly
          class="code-view"
          :class="'lang-' + previewLang"
        />
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.actions {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
  align-items: center;
}
.file-path {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-size: 12px;
}
.code-view :deep(textarea) {
  font-family: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
  font-size: 12px;
  line-height: 1.45;
}
.code-view.lang-java :deep(textarea),
.code-view.lang-typescript :deep(textarea),
.code-view.lang-vue :deep(textarea) {
  tab-size: 2;
}
</style>
