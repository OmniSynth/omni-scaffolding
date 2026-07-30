import type { MenuTreeNode } from '@/types/api'

export function joinMenuPath(parentPath: string | undefined | null, path: string | undefined | null): string {
  const child = (path || '').trim()
  if (!child) {
    return parentPath || ''
  }
  if (child.startsWith('/')) {
    return child
  }
  const base = (parentPath || '').replace(/\/$/, '')
  if (!base) {
    return `/${child}`
  }
  return `${base}/${child}`
}

export interface SidebarItem {
  id: number
  title: string
  path?: string
  icon?: string | null
  children?: SidebarItem[]
}

export function toSidebarItems(nodes: MenuTreeNode[], parentPath = ''): SidebarItem[] {
  const items: SidebarItem[] = []
  for (const node of nodes) {
    if (node.type === 'BUTTON') {
      continue
    }
    if (node.type === 'DIR') {
      const children = toSidebarItems(node.children || [], node.path || parentPath)
      if (children.length) {
        items.push({ id: node.id, title: node.name, icon: node.icon, children })
      }
      continue
    }
    if (node.type === 'MENU') {
      items.push({
        id: node.id,
        title: node.name,
        icon: node.icon,
        path: joinMenuPath(parentPath, node.path),
      })
    }
  }
  return items
}

export function collectMenuPaths(nodes: MenuTreeNode[], parentPath = ''): string[] {
  const paths: string[] = []
  for (const node of nodes) {
    if (node.type === 'DIR') {
      paths.push(...collectMenuPaths(node.children || [], node.path || parentPath))
    } else if (node.type === 'MENU') {
      paths.push(joinMenuPath(parentPath, node.path))
    }
  }
  return paths
}

/**
 * 收集菜单树叶子节点 ID（无 children）。
 * 角色授权回显时只能 setCheckedKeys(叶子)，否则父 DIR 会被当成全选并勾上全部子菜单。
 */
export function collectLeafMenuIds(nodes: MenuTreeNode[]): Set<number> {
  const leaves = new Set<number>()
  const walk = (list: MenuTreeNode[]) => {
    for (const node of list) {
      const children = node.children || []
      if (!children.length) {
        leaves.add(node.id)
      } else {
        walk(children)
      }
    }
  }
  walk(nodes)
  return leaves
}

/** 从已保存的 menuIds 中筛出叶子 ID，供 el-tree 回显。 */
export function filterLeafMenuIds(nodes: MenuTreeNode[], menuIds: number[]): number[] {
  const leaves = collectLeafMenuIds(nodes)
  return menuIds.filter((id) => leaves.has(Number(id))).map((id) => Number(id))
}

/**
 * 按关键字过滤侧栏菜单（匹配标题；子项命中时保留父目录）。
 */
export function filterSidebarItems(items: SidebarItem[], keyword: string): SidebarItem[] {
  const q = keyword.trim().toLowerCase()
  if (!q) {
    return items
  }
  const result: SidebarItem[] = []
  for (const item of items) {
    const titleHit = item.title.toLowerCase().includes(q)
    if (item.children?.length) {
      const children = filterSidebarItems(item.children, keyword)
      if (titleHit) {
        // 目录名命中：保留全部子项，便于浏览该目录
        result.push({ ...item, children: item.children })
      } else if (children.length) {
        result.push({ ...item, children })
      }
      continue
    }
    if (titleHit) {
      result.push(item)
    }
  }
  return result
}
