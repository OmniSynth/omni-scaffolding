-- H2 mirror: fix analytics DIR icon
UPDATE sys_menu SET icon = 'DataAnalysis', updated_at = CURRENT_TIMESTAMP WHERE id = 600 AND deleted = 0;
