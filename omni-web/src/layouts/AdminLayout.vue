<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ArrowDown, HomeFilled, Search, SwitchButton, User } from '@element-plus/icons-vue'
import { ElMessageBox } from 'element-plus'
import { getConfigValue } from '@/api/system/config'
import { ConfigKeys } from '@/constants/configKeys'
import { useUserStore } from '@/stores/user'
import { useTagsViewStore } from '@/stores/tagsView'
import { filterSidebarItems, toSidebarItems } from '@/utils/menu'
import { resolveMenuIcon } from '@/utils/icons'
import TagsView from '@/components/TagsView.vue'
import NoticePrompt from '@/components/NoticePrompt.vue'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const tagsStore = useTagsViewStore()

const watermarkEnabled = ref(false)
/** 防止侧栏连点触发并发导航互相取消 */
const navigating = ref(false)
const menuKeyword = ref('')

const activeMenu = computed(() => route.path)
const sidebarAll = computed(() => toSidebarItems(userStore.menus))
const sidebar = computed(() => filterSidebarItems(sidebarAll.value, menuKeyword.value))
/** 有搜索词时展开命中的目录 */
const openedMenus = computed(() => {
  if (!menuKeyword.value.trim()) {
    return [] as string[]
  }
  return sidebar.value.filter((item) => item.children?.length).map((item) => `dir-${item.id}`)
})
/** 菜单树身份 / 搜索变化时重挂载 el-menu，避免动态权限刷新后点击失灵，并应用展开态 */
const menuRenderKey = computed(
  () =>
    `${userStore.menus.map((m) => `${m.id}:${m.type}:${m.path || ''}`).join('|')}|${menuKeyword.value.trim()}`,
)
const avatarLetter = computed(() => (userStore.displayName || userStore.username || '?').slice(0, 1))
const watermarkContent = computed(() => {
  const name = userStore.displayName || userStore.username || 'Omni'
  return [name, userStore.username && userStore.username !== name ? userStore.username : ''].filter(Boolean)
})

async function loadWatermarkFlag() {
  try {
    const raw = await getConfigValue(ConfigKeys.UI_WATERMARK)
    watermarkEnabled.value = String(raw ?? '').trim().toLowerCase() === 'true'
  } catch {
    watermarkEnabled.value = false
  }
}

async function onMenuSelect(index: string) {
  if (!index || index.startsWith('dir-') || index === route.path || navigating.value) {
    return
  }
  navigating.value = true
  try {
    await router.push(index)
  } finally {
    navigating.value = false
  }
}

async function onCommand(command: string) {
  if (command === 'profile') {
    await router.push('/profile')
    return
  }
  if (command === 'logout') {
    await ElMessageBox.confirm('确认退出登录？', '提示', { type: 'warning' })
    tagsStore.reset()
    await userStore.logout()
    await router.replace('/login')
  }
}

onMounted(loadWatermarkFlag)
</script>

<template>
  <el-watermark
    class="watermark-root"
    :content="watermarkEnabled ? watermarkContent : ''"
    :font="{ color: 'rgba(15, 23, 42, 0.12)', fontSize: 14 }"
    :gap="[140, 120]"
    :z-index="9"
  >
    <el-container class="layout">
      <el-aside width="220px" class="aside">
        <div class="brand">Omni Admin</div>
        <div class="menu-search">
          <el-input
            v-model="menuKeyword"
            clearable
            placeholder="搜索菜单"
            :prefix-icon="Search"
          />
        </div>
        <el-menu
          :key="menuRenderKey"
          :default-active="activeMenu"
          :default-openeds="openedMenus"
          background-color="#0f172a"
          text-color="#cbd5e1"
          active-text-color="#fff"
          @select="onMenuSelect"
        >
          <el-menu-item index="/home">
            <el-icon><HomeFilled /></el-icon>
            <span>首页</span>
          </el-menu-item>
          <template v-for="item in sidebar" :key="item.id">
            <el-sub-menu v-if="item.children?.length" :index="`dir-${item.id}`">
              <template #title>
                <el-icon v-if="resolveMenuIcon(item.icon)">
                  <component :is="resolveMenuIcon(item.icon)" />
                </el-icon>
                <span>{{ item.title }}</span>
              </template>
              <el-menu-item v-for="child in item.children" :key="child.id" :index="child.path">
                <el-icon v-if="resolveMenuIcon(child.icon)">
                  <component :is="resolveMenuIcon(child.icon)" />
                </el-icon>
                <span>{{ child.title }}</span>
              </el-menu-item>
            </el-sub-menu>
            <el-menu-item v-else-if="item.path" :index="item.path">
              <el-icon v-if="resolveMenuIcon(item.icon)">
                <component :is="resolveMenuIcon(item.icon)" />
              </el-icon>
              <span>{{ item.title }}</span>
            </el-menu-item>
          </template>
        </el-menu>
        <div v-if="menuKeyword.trim() && !sidebar.length" class="menu-empty">无匹配菜单</div>
      </el-aside>
      <el-container>
        <el-header class="header">
          <div class="header-title">{{ route.meta.title || '控制台' }}</div>
          <div class="header-right">
            <NoticePrompt />
            <el-dropdown trigger="click" @command="onCommand">
              <div class="user-entry">
                <el-avatar :size="32" :src="userStore.avatar || undefined">{{ avatarLetter }}</el-avatar>
                <span class="username">{{ userStore.displayName || userStore.username }}</span>
                <el-icon class="caret"><ArrowDown /></el-icon>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="profile" :icon="User">个人中心</el-dropdown-item>
                  <el-dropdown-item divided command="logout" :icon="SwitchButton">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>
        <TagsView />
        <el-main class="main">
          <router-view v-slot="{ Component, route: viewRoute }">
            <keep-alive :exclude="tagsStore.excludeNames">
              <component :is="Component" :key="tagsStore.viewKey(viewRoute.path)" />
            </keep-alive>
          </router-view>
        </el-main>
      </el-container>
    </el-container>
  </el-watermark>
</template>


<style scoped>
.watermark-root {
  display: block;
  min-height: 100vh;
}
.layout {
  min-height: 100vh;
}
.aside {
  background: #0f172a;
  overflow-x: hidden;
  overflow-y: auto;
}
.brand {
  height: 56px;
  display: flex;
  align-items: center;
  padding: 0 20px;
  color: #fff;
  font-weight: 700;
  letter-spacing: 0.04em;
  border-bottom: 1px solid rgba(148, 163, 184, 0.2);
}
.menu-search {
  padding: 12px 12px 8px;
}
.menu-search :deep(.el-input__wrapper) {
  background: rgba(15, 23, 42, 0.65);
  box-shadow: 0 0 0 1px rgba(148, 163, 184, 0.35) inset;
}
.menu-search :deep(.el-input__inner) {
  color: #e2e8f0;
}
.menu-search :deep(.el-input__inner::placeholder) {
  color: #94a3b8;
}
.menu-search :deep(.el-input__prefix),
.menu-search :deep(.el-input__suffix) {
  color: #94a3b8;
}
.menu-empty {
  padding: 16px 20px;
  color: #64748b;
  font-size: 13px;
}
.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: #fff;
  border-bottom: 1px solid #e2e8f0;
}
.header-title {
  font-size: 16px;
  font-weight: 600;
  color: #0f172a;
}
.header-right {
  display: flex;
  align-items: center;
}
.user-entry {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 4px 8px;
  border-radius: 8px;
  outline: none;
}
.user-entry:hover {
  background: #f1f5f9;
}
.username {
  color: #334155;
  font-size: 14px;
  max-width: 140px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.caret {
  color: #94a3b8;
  font-size: 12px;
}
.main {
  background: #f1f5f9;
}
.el-menu {
  border-right: none;
}
</style>
