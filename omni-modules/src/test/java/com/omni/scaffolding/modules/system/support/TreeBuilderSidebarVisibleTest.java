package com.omni.scaffolding.modules.system.support;

import com.omni.scaffolding.modules.system.dto.menu.MenuTreeNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link TreeBuilder#retainEffectiveSidebarMenus} 单元测试。
 */
class TreeBuilderSidebarVisibleTest {

    @Test
    void hidesChildrenWhenParentInvisible() {
        MenuTreeNode dir = node(300L, 0L, "DIR", true, false);
        MenuTreeNode menu = node(330L, 300L, "MENU", true, true);

        List<MenuTreeNode> kept = TreeBuilder.retainEffectiveSidebarMenus(List.of(dir, menu));

        assertTrue(kept.isEmpty());
    }

    @Test
    void hidesChildrenWhenParentDisabled() {
        MenuTreeNode dir = node(300L, 0L, "DIR", false, true);
        MenuTreeNode menu = node(330L, 300L, "MENU", true, true);

        List<MenuTreeNode> kept = TreeBuilder.retainEffectiveSidebarMenus(List.of(dir, menu));

        assertTrue(kept.isEmpty());
    }

    @Test
    void keepsSubtreeWhenAncestorsEffective() {
        MenuTreeNode dir = node(300L, 0L, "DIR", true, true);
        MenuTreeNode menu = node(330L, 300L, "MENU", true, true);
        MenuTreeNode buttonLike = node(331L, 330L, "MENU", true, true);

        List<MenuTreeNode> kept = TreeBuilder.retainEffectiveSidebarMenus(List.of(dir, menu, buttonLike));

        assertEquals(3, kept.size());
    }

    @Test
    void orphanKeepsSelfVisibility() {
        MenuTreeNode orphan = node(330L, 300L, "MENU", true, true);
        MenuTreeNode hiddenOrphan = node(331L, 300L, "MENU", true, false);

        List<MenuTreeNode> kept = TreeBuilder.retainEffectiveSidebarMenus(List.of(orphan, hiddenOrphan));

        assertEquals(1, kept.size());
        assertEquals(330L, kept.getFirst().getId());
    }

    private static MenuTreeNode node(Long id, Long parentId, String type, boolean status, boolean visible) {
        MenuTreeNode n = new MenuTreeNode();
        n.setId(id);
        n.setParentId(parentId);
        n.setType(type);
        n.setStatus(status);
        n.setVisible(visible);
        n.setSort(1);
        n.setName("n-" + id);
        return n;
    }
}
