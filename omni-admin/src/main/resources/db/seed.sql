-- Omni empty-DB seed (INSERT only).
-- Dev：表可由 JPA ddl-auto=update 创建；Prod：先用 sql/ 审阅脚本建表，再启动（ddl-auto=validate）。
-- Executed once by DataSeedRunner when sys_user has no rows.
-- admin 演示口令 admin123，首次登录须改密（must_change_pwd=TRUE）。

INSERT INTO sys_user (id, username, password_hash, nickname, real_name, mobile, email, gender, avatar_file_id, dept_id, enabled, must_change_pwd, pwd_changed_at, deleted, created_at, updated_at, version)
VALUES (1, 'admin', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', 'Administrator', '系统管理员', '13800000001', 'admin@omni.local', 'MALE', NULL, 1, TRUE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role (id, code, name, data_scope, status, deleted, created_at, updated_at, version)
VALUES (1, 'ADMIN', 'Administrator', 'ALL', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_user_role (user_id, role_id) VALUES (1, 1);

INSERT INTO demo_product (id, sku, name, category, price_cents, stock, status, deleted, created_at, updated_at, version)
VALUES
    (1001, 'SKU-BOOK-001', 'Java Concurrency in Practice', 'BOOK', 5999, 100, 'ACTIVE', 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (1002, 'SKU-BOOK-002', 'Effective Java', 'BOOK', 4999, 80, 'ACTIVE', 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_dept (id, parent_id, name, sort, ancestors, status, deleted, created_at, updated_at, version)
VALUES
    (1, 0, '总部', 0, '0', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (2, 1, '研发部', 1, '0,1', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (3, 1, '销售部', 2, '0,1', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (1, 0, 'DIR', '系统管理', '/system', NULL, 'Setting', NULL, 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (10, 1, 'MENU', '用户管理', 'user', 'system/user/index', 'User', 'system:user:list', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (11, 10, 'BUTTON', '用户查询', NULL, NULL, NULL, 'system:user:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (12, 10, 'BUTTON', '用户新增', NULL, NULL, NULL, 'system:user:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (13, 10, 'BUTTON', '用户修改', NULL, NULL, NULL, 'system:user:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (14, 10, 'BUTTON', '用户删除', NULL, NULL, NULL, 'system:user:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (15, 10, 'BUTTON', '重置密码', NULL, NULL, NULL, 'system:user:resetPwd', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (20, 1, 'MENU', '角色管理', 'role', 'system/role/index', 'UserFilled', 'system:role:list', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (21, 20, 'BUTTON', '角色查询', NULL, NULL, NULL, 'system:role:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (22, 20, 'BUTTON', '角色新增', NULL, NULL, NULL, 'system:role:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (23, 20, 'BUTTON', '角色修改', NULL, NULL, NULL, 'system:role:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (24, 20, 'BUTTON', '角色删除', NULL, NULL, NULL, 'system:role:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (30, 1, 'MENU', '部门管理', 'dept', 'system/dept/index', 'OfficeBuilding', 'system:dept:list', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (31, 30, 'BUTTON', '部门查询', NULL, NULL, NULL, 'system:dept:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (32, 30, 'BUTTON', '部门新增', NULL, NULL, NULL, 'system:dept:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (33, 30, 'BUTTON', '部门修改', NULL, NULL, NULL, 'system:dept:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (34, 30, 'BUTTON', '部门删除', NULL, NULL, NULL, 'system:dept:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (40, 1, 'MENU', '菜单管理', 'menu', 'system/menu/index', 'Menu', 'system:menu:list', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (41, 40, 'BUTTON', '菜单查询', NULL, NULL, NULL, 'system:menu:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (42, 40, 'BUTTON', '菜单新增', NULL, NULL, NULL, 'system:menu:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (43, 40, 'BUTTON', '菜单修改', NULL, NULL, NULL, 'system:menu:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (44, 40, 'BUTTON', '菜单删除', NULL, NULL, NULL, 'system:menu:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (100, 0, 'DIR', '运维', '/ops', NULL, 'Monitor', NULL, 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (200, 0, 'DIR', '演示', '/demo', NULL, 'Goods', NULL, 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (210, 200, 'MENU', '商品演示', 'product', NULL, 'Box', 'demo:product:list', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (211, 210, 'BUTTON', '商品查询', NULL, NULL, NULL, 'demo:product:read', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (212, 210, 'BUTTON', '商品写入', NULL, NULL, NULL, 'demo:product:write', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, id FROM sys_menu WHERE deleted = 0;

INSERT INTO sys_role (id, code, name, data_scope, status, deleted, created_at, updated_at, version)
VALUES
    (2, 'RD_MANAGER', '研发经理', 'DEPT_AND_CHILD', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (3, 'SALES', '销售员', 'SELF', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
    (2, 1), (2, 10), (2, 11), (2, 12), (2, 13),
    (3, 1), (3, 10), (3, 11);

INSERT INTO sys_user (id, username, password_hash, nickname, real_name, mobile, email, gender, avatar_file_id, dept_id, enabled, must_change_pwd, pwd_changed_at, deleted, created_at, updated_at, version)
VALUES
    (2, 'rd_mgr', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '研发经理', '研发经理', '13800000002', 'rd_mgr@omni.local', 'MALE', NULL, 2, TRUE, FALSE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (3, 'sales1', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '销售甲', '销售甲', '13800000003', 'sales1@omni.local', 'FEMALE', NULL, 3, TRUE, FALSE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (4, 'rd_dev', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '研发开发', '研发开发', '13800000004', 'rd_dev@omni.local', 'MALE', NULL, 2, TRUE, FALSE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_user_role (user_id, role_id) VALUES (2, 2), (3, 3), (4, 3);

INSERT INTO sys_post (id, code, name, sort, status, deleted, created_at, updated_at, version)
VALUES
    (1, 'ENGINEER', '工程师', 1, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (2, 'MANAGER', '经理', 2, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (3, 'SALES', '销售专员', 3, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_user_post (user_id, post_id) VALUES (1, 2), (2, 2), (3, 3), (4, 1);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (50, 1, 'MENU', '岗位管理', 'post', 'system/post/index', 'Postcard', 'system:post:list', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (51, 50, 'BUTTON', '岗位查询', NULL, NULL, NULL, 'system:post:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (52, 50, 'BUTTON', '岗位新增', NULL, NULL, NULL, 'system:post:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (53, 50, 'BUTTON', '岗位修改', NULL, NULL, NULL, 'system:post:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (54, 50, 'BUTTON', '岗位删除', NULL, NULL, NULL, 'system:post:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 50), (1, 51), (1, 52), (1, 53), (1, 54);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (300, 0, 'DIR', '日志管理', '/log', NULL, 'Document', NULL, 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (310, 300, 'MENU', '登录日志', 'login-log', 'system/login-log/index', 'Key', 'system:loginLog:list', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (311, 310, 'BUTTON', '登录日志查询', NULL, NULL, NULL, 'system:loginLog:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (312, 310, 'BUTTON', '登录日志删除', NULL, NULL, NULL, 'system:loginLog:remove', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (320, 300, 'MENU', '操作日志', 'oper-log', 'system/oper-log/index', 'Tickets', 'system:operLog:list', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (321, 320, 'BUTTON', '操作日志查询', NULL, NULL, NULL, 'system:operLog:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (322, 320, 'BUTTON', '操作日志删除', NULL, NULL, NULL, 'system:operLog:remove', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (330, 300, 'MENU', '慢SQL日志', 'slow-sql', 'system/slow-sql/index', 'Timer', 'system:slowSql:list', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (331, 330, 'BUTTON', '慢SQL日志查询', NULL, NULL, NULL, 'system:slowSql:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (332, 330, 'BUTTON', '慢SQL日志删除', NULL, NULL, NULL, 'system:slowSql:remove', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 300), (1, 310), (1, 311), (1, 312), (1, 320), (1, 321), (1, 322), (1, 330), (1, 331), (1, 332);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (16, 10, 'BUTTON', '用户导出', NULL, NULL, NULL, 'system:user:export', 6, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (25, 20, 'BUTTON', '角色导出', NULL, NULL, NULL, 'system:role:export', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (35, 30, 'BUTTON', '部门导出', NULL, NULL, NULL, 'system:dept:export', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (55, 50, 'BUTTON', '岗位导出', NULL, NULL, NULL, 'system:post:export', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 16), (1, 25), (1, 35), (1, 55);

INSERT INTO sys_dict_type (id, code, name, remark, sort, status, deleted, created_at, updated_at, version)
VALUES
    (1, 'sys_gender', '用户性别', '对齐用户 gender 字段', 1, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (2, 'sys_yes_no', '是否', '通用是否', 2, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (3, 'sys_normal_disable', '系统状态', '正常/停用', 3, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_dict_data (id, type_code, label, `value`, sort, css_class, default_flag, status, remark, deleted, created_at, updated_at, version)
VALUES
    (1, 'sys_gender', '未知', 'UNKNOWN', 1, 'info', TRUE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (2, 'sys_gender', '男', 'MALE', 2, '', FALSE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (3, 'sys_gender', '女', 'FEMALE', 3, '', FALSE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (4, 'sys_yes_no', '是', 'Y', 1, 'success', FALSE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (5, 'sys_yes_no', '否', 'N', 2, 'info', TRUE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (6, 'sys_normal_disable', '正常', '0', 1, 'success', TRUE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (7, 'sys_normal_disable', '停用', '1', 2, 'danger', FALSE, TRUE, NULL, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (60, 1, 'MENU', '数据字典', 'dict', 'system/dict/index', 'Collection', 'system:dict:list', 6, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (61, 60, 'BUTTON', '字典查询', NULL, NULL, NULL, 'system:dict:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (62, 60, 'BUTTON', '字典新增', NULL, NULL, NULL, 'system:dict:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (63, 60, 'BUTTON', '字典修改', NULL, NULL, NULL, 'system:dict:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (64, 60, 'BUTTON', '字典删除', NULL, NULL, NULL, 'system:dict:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (65, 60, 'BUTTON', '字典导出', NULL, NULL, NULL, 'system:dict:export', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 60), (1, 61), (1, 62), (1, 63), (1, 64), (1, 65);

INSERT INTO sys_config (id, config_key, config_name, config_value, remark, sort, status, builtin, deleted, created_at, updated_at, version)
VALUES
    (1, 'sys.account.initPassword', '用户初始密码', 'Admin@123', '新建用户或重置密码时的默认明文密码提示值', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (2, 'sys.user.defaultAvatar', '默认头像', '', '用户未上传头像时的默认地址', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (3, 'sys.ui.title', '系统标题', 'Omni Admin', '浏览器标题 / 登录页展示名', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (70, 1, 'MENU', '系统参数', 'config', 'system/config/index', 'Setting', 'system:config:list', 7, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (71, 70, 'BUTTON', '参数查询', NULL, NULL, NULL, 'system:config:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (72, 70, 'BUTTON', '参数新增', NULL, NULL, NULL, 'system:config:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (73, 70, 'BUTTON', '参数修改', NULL, NULL, NULL, 'system:config:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (74, 70, 'BUTTON', '参数删除', NULL, NULL, NULL, 'system:config:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (75, 70, 'BUTTON', '参数导出', NULL, NULL, NULL, 'system:config:export', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 70), (1, 71), (1, 72), (1, 73), (1, 74), (1, 75);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (80, 1, 'MENU', '在线用户', 'online', 'system/online/index', 'Connection', 'system:online:list', 8, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (81, 80, 'BUTTON', '在线查询', NULL, NULL, NULL, 'system:online:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (82, 80, 'BUTTON', '强制下线', NULL, NULL, NULL, 'system:online:kick', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 80), (1, 81), (1, 82);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (83, 1, 'MENU', '通知公告', 'notice', 'system/notice/index', 'Bell', 'system:notice:list', 9, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (84, 83, 'BUTTON', '公告查询', NULL, NULL, NULL, 'system:notice:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (85, 83, 'BUTTON', '公告新增', NULL, NULL, NULL, 'system:notice:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (86, 83, 'BUTTON', '公告修改', NULL, NULL, NULL, 'system:notice:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (87, 83, 'BUTTON', '公告删除', NULL, NULL, NULL, 'system:notice:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 83), (1, 84), (1, 85), (1, 86), (1, 87);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (130, 100, 'MENU', 'Redis', 'redis', 'ops/redis/index', 'Coin', 'ops:redis:list', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (131, 130, 'BUTTON', 'Redis查询', NULL, NULL, NULL, 'ops:redis:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (132, 130, 'BUTTON', 'Redis修改', NULL, NULL, NULL, 'ops:redis:edit', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (133, 130, 'BUTTON', 'Redis删除', NULL, NULL, NULL, 'ops:redis:remove', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 130), (1, 131), (1, 132), (1, 133);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (140, 100, 'MENU', '系统详情', 'server', 'ops/server/index', 'Monitor', 'ops:server:list', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (141, 140, 'BUTTON', '系统详情查询', NULL, NULL, NULL, 'ops:server:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 140), (1, 141);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (150, 100, 'MENU', 'Druid监控', 'druid', 'ops/druid/index', 'DataAnalysis', 'ops:druid:list', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (151, 150, 'BUTTON', 'Druid查看', NULL, NULL, NULL, 'ops:druid:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 150), (1, 151);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (160, 100, 'MENU', 'MySQL', 'mysql', 'ops/mysql/index', 'Grid', 'ops:mysql:list', 6, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (161, 160, 'BUTTON', 'MySQL查询', NULL, NULL, NULL, 'ops:mysql:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (162, 160, 'BUTTON', 'MySQL修改', NULL, NULL, NULL, 'ops:mysql:edit', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (163, 160, 'BUTTON', 'MySQL删除', NULL, NULL, NULL, 'ops:mysql:remove', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 160), (1, 161), (1, 162), (1, 163);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (88, 1, 'MENU', '定时任务', 'job', 'system/job/index', 'Timer', 'system:job:list', 9, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (89, 88, 'BUTTON', '任务查询', NULL, NULL, NULL, 'system:job:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (90, 88, 'BUTTON', '任务新增', NULL, NULL, NULL, 'system:job:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (91, 88, 'BUTTON', '任务修改', NULL, NULL, NULL, 'system:job:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (92, 88, 'BUTTON', '任务删除', NULL, NULL, NULL, 'system:job:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (93, 88, 'BUTTON', '任务执行', NULL, NULL, NULL, 'system:job:run', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 88), (1, 89), (1, 90), (1, 91), (1, 92), (1, 93);

INSERT INTO sys_ip_whitelist (id, ip_addr, remark, status, deleted, created_at, updated_at, version)
VALUES
    (1, '127.0.0.1', '本机 IPv4', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (2, '0:0:0:0:0:0:0:1', '本机 IPv6', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (94, 1, 'MENU', 'IP白名单', 'ip-whitelist', 'system/ip-whitelist/index', 'Lock', 'system:ipWhitelist:list', 10, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (95, 94, 'BUTTON', '白名单查询', NULL, NULL, NULL, 'system:ipWhitelist:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (96, 94, 'BUTTON', '白名单新增', NULL, NULL, NULL, 'system:ipWhitelist:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (97, 94, 'BUTTON', '白名单修改', NULL, NULL, NULL, 'system:ipWhitelist:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (98, 94, 'BUTTON', '白名单删除', NULL, NULL, NULL, 'system:ipWhitelist:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 94), (1, 95), (1, 96), (1, 97), (1, 98);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (76, 70, 'BUTTON', '参数刷新缓存', NULL, NULL, NULL, 'system:config:refresh', 6, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (99, 94, 'BUTTON', '白名单刷新缓存', NULL, NULL, NULL, 'system:ipWhitelist:refresh', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 76), (1, 99);

INSERT INTO sys_config (id, config_key, config_name, config_value, remark, sort, status, builtin, deleted, created_at, updated_at, version)
VALUES (5, 'sys.ui.watermark', '前端水印', 'true', '是否在管理端展示水印；true 展示，false 关闭', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (400, 0, 'DIR', '工具', '/tool', NULL, 'Tools', NULL, 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (410, 400, 'MENU', '代码生成', 'gen', 'tool/gen/index', 'Document', 'tool:gen:list', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (411, 410, 'BUTTON', '生成查询', NULL, NULL, NULL, 'tool:gen:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (412, 410, 'BUTTON', '生成预览', NULL, NULL, NULL, 'tool:gen:preview', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (413, 410, 'BUTTON', '生成代码', NULL, NULL, NULL, 'tool:gen:code', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (414, 410, 'BUTTON', '保存配置', NULL, NULL, NULL, 'tool:gen:edit', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (415, 410, 'BUTTON', '删除配置', NULL, NULL, NULL, 'tool:gen:remove', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 400), (1, 410), (1, 411), (1, 412), (1, 413), (1, 414), (1, 415);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (110, 1, 'MENU', '文件管理', 'file', 'system/file/index', 'FolderOpened', 'system:file:list', 11, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (111, 110, 'BUTTON', '文件查询', NULL, NULL, NULL, 'system:file:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (112, 110, 'BUTTON', '文件上传', NULL, NULL, NULL, 'system:file:upload', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (113, 110, 'BUTTON', '文件删除', NULL, NULL, NULL, 'system:file:remove', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES (1, 110), (1, 111), (1, 112), (1, 113);

INSERT INTO open_api_endpoint (id, code, name, http_method, path_pattern, remark, status, deleted, created_at, updated_at, version)
VALUES (1, 'open.demo.ping', '开放演示 Ping', 'GET', '/api/open/demo/ping', '脚手架演示接口', TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_menu (id, parent_id, type, name, path, component, icon, perms, sort, visible, status, deleted, created_at, updated_at, version)
VALUES
    (500, 0, 'DIR', '开放管理', '/open', NULL, 'Key', NULL, 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (510, 500, 'MENU', '接口目录', 'endpoint', 'open/endpoint/index', 'Link', 'open:endpoint:list', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (511, 510, 'BUTTON', '接口查询', NULL, NULL, NULL, 'open:endpoint:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (512, 510, 'BUTTON', '接口新增', NULL, NULL, NULL, 'open:endpoint:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (513, 510, 'BUTTON', '接口修改', NULL, NULL, NULL, 'open:endpoint:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (514, 510, 'BUTTON', '接口删除', NULL, NULL, NULL, 'open:endpoint:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (520, 500, 'MENU', '客户端管理', 'client', 'open/client/index', 'Avatar', 'open:client:list', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (521, 520, 'BUTTON', '客户端查询', NULL, NULL, NULL, 'open:client:query', 1, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (522, 520, 'BUTTON', '客户端新增', NULL, NULL, NULL, 'open:client:add', 2, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (523, 520, 'BUTTON', '客户端修改', NULL, NULL, NULL, 'open:client:edit', 3, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (524, 520, 'BUTTON', '客户端删除', NULL, NULL, NULL, 'open:client:remove', 4, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (525, 520, 'BUTTON', '重置密钥', NULL, NULL, NULL, 'open:client:resetKey', 5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

INSERT INTO sys_role_menu (role_id, menu_id)
VALUES
    (1, 500), (1, 510), (1, 511), (1, 512), (1, 513), (1, 514),
    (1, 520), (1, 521), (1, 522), (1, 523), (1, 524), (1, 525);

INSERT INTO sys_config (id, config_key, config_name, config_value, remark, sort, status, builtin, deleted, created_at, updated_at, version)
VALUES
    (6, 'sys.security.session-limit.enabled', '并发登录限制开关', 'true',
     '是否限制同账号同时在线设备数；true 开启，false 关闭。关闭或 max-devices≤0 时不限制',
     5, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    (7, 'sys.security.session-limit.max-devices', '最大同时在线设备数', '3',
     '每用户最大同时在线设备数；超限踢最旧会话。整数，≤0 表示不限制',
     6, TRUE, TRUE, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);
