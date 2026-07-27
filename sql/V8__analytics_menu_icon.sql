-- 目录图标改为 Element Plus 已有图标名 DataAnalysis（原 DataLine 不存在）
UPDATE sys_menu SET icon = 'DataAnalysis', updated_at = NOW(3) WHERE id = 600 AND deleted = 0;
