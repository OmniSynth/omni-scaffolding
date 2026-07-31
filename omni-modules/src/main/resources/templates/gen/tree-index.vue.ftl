<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import {
  create${functionCamel},
  fetch${functionCamel}Tree,
  remove${functionCamel},
  update${functionCamel},
  type ${functionCamel}View,
} from '@/api/${cfg.moduleName}/${cfg.businessName}'

const loading = ref(false)
const tree = ref<${functionCamel}View[]>([])
const dialogVisible = ref(false)
const editingId = ref<number | null>(null)
const formRef = ref<FormInstance>()

const form = reactive({
<#list formColumns as col>
  ${col.javaField}: <#if col.javaField == cfg.treeParentField>0 as number<#elseif col.javaType == "Boolean">true<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">undefined as number | undefined<#else>''</#if>,
</#list>
})

const rules: FormRules = {
<#list formColumns as col>
<#if col.required>
  ${col.javaField}: [{ required: true, message: '请输入${col.columnComment}', trigger: 'blur' }],
</#if>
</#list>
}

async function load() {
  loading.value = true
  try {
    tree.value = await fetch${functionCamel}Tree()
  } finally {
    loading.value = false
  }
}

function openCreate(parentId = 0) {
  editingId.value = null
  Object.assign(form, {
<#list formColumns as col>
    ${col.javaField}: <#if col.javaField == cfg.treeParentField>parentId<#elseif col.javaType == "Boolean">true<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">undefined<#else>''</#if>,
</#list>
  })
  dialogVisible.value = true
}

function openEdit(row: ${functionCamel}View) {
  editingId.value = row.${cfg.pkField} as number
  Object.assign(form, {
<#list formColumns as col>
    ${col.javaField}: row.${col.javaField}<#if col.javaField == cfg.treeParentField> ?? 0<#elseif col.javaType == "Boolean"> ?? true<#elseif col.javaType != "Integer" && col.javaType != "Long" && col.javaType != "BigDecimal"> ?? ''</#if>,
</#list>
  })
  dialogVisible.value = true
}

async function submit() {
  if (!formRef.value) return
  await formRef.value.validate()
  if (editingId.value == null) {
    await create${functionCamel}({ ...form })
    ElMessage.success('创建成功')
  } else {
    await update${functionCamel}(editingId.value, { ...form })
    ElMessage.success('更新成功')
  }
  dialogVisible.value = false
  await load()
}

async function onRemove(row: ${functionCamel}View) {
  await ElMessageBox.confirm('确认删除该节点？', '提示', { type: 'warning' })
  await remove${functionCamel}(row.${cfg.pkField} as number)
  ElMessage.success('已删除')
  await load()
}

onMounted(load)
</script>

<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-button v-permission="'${perm}:add'" type="primary" @click="openCreate(0)">新增根节点</el-button>
      <el-button @click="load">刷新</el-button>
    </div>
    <el-table v-loading="loading" :data="tree" row-key="${cfg.pkField}" default-expand-all :tree-props="{ children: 'children' }" stripe>
<#list listColumns as col>
      <el-table-column prop="${col.javaField}" label="${col.columnComment}" min-width="140" show-overflow-tooltip />
</#list>
      <el-table-column label="操作" width="220" fixed="right">
        <template v-slot:default="{ row }">
          <el-button v-permission="'${perm}:add'" link type="primary" @click="openCreate(row.${cfg.pkField} as number)">新增子节点</el-button>
          <el-button v-permission="'${perm}:edit'" link type="primary" @click="openEdit(row)">编辑</el-button>
          <el-button v-permission="'${perm}:remove'" link type="danger" @click="onRemove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="editingId == null ? '新增' : '编辑'" width="560px" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
<#list formColumns as col>
        <el-form-item label="${col.columnComment}" prop="${col.javaField}">
<#if col.javaField == cfg.treeParentField>
          <el-tree-select
            v-model="form.${col.javaField}"
            :data="[{ ${cfg.pkField}: 0, ${cfg.treeLabelField}: '根节点', children: tree }]"
            check-strictly
            :props="{ label: '${cfg.treeLabelField}', value: '${cfg.pkField}', children: 'children' }"
            style="width: 100%"
          />
<#elseif col.javaType == "Boolean">
          <el-switch v-model="form.${col.javaField}" />
<#elseif col.javaType == "Integer" || col.javaType == "Long" || col.javaType == "BigDecimal">
          <el-input-number v-model="form.${col.javaField}" style="width: 100%" />
<#else>
          <el-input v-model="form.${col.javaField}" />
</#if>
        </el-form-item>
</#list>
      </el-form>
      <template v-slot:footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">确定</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<style scoped>
.toolbar {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}
</style>
