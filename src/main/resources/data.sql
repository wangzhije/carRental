INSERT INTO sys_role (role_name, role_code, description, status) VALUES
                                                                     ('超级管理员', 'SUPER_ADMIN', '系统超级管理员，拥有所有权限', 1),
                                                                     ('平台管理员', 'PLATFORM_ADMIN', '平台管理员，管理平台日常运营', 1),
                                                                     ('门店经理', 'STORE_MANAGER', '门店经理，管理门店运营', 1),
                                                                     ('门店操作员', 'STORE_OPERATOR', '门店操作员，处理日常业务', 1),
                                                                     ('企业用户', 'ENTERPRISE_USER', '企业用户', 1),
                                                                     ('普通用户', 'NORMAL_USER', '普通注册用户', 1);

INSERT INTO sys_permission (permission_name, permission_code, description, status) VALUES
                                                                                       ('用户管理', 'user:manage', '用户增删改查权限', 1),
                                                                                       ('角色管理', 'role:manage', '角色增删改查权限', 1),
                                                                                       ('菜单管理', 'menu:manage', '菜单增删改查权限', 1),
                                                                                       ('权限管理', 'permission:manage', '权限增删改查权限', 1),
                                                                                       ('日志查看', 'log:view', '查看系统日志权限', 1);

INSERT INTO sys_menu (parent_id, menu_name, menu_url, menu_icon, permission, menu_type, sort_order, status) VALUES
                                                                                                                (0, '系统管理', '/system', 'system', NULL, 1, 1, 1),
                                                                                                                (1, '用户管理', '/system/users', 'user', 'user:manage', 2, 1, 1),
                                                                                                                (1, '角色管理', '/system/roles', 'role', 'role:manage', 2, 2, 1),
                                                                                                                (1, '菜单管理', '/system/menus', 'menu', 'menu:manage', 2, 3, 1),
                                                                                                                (1, '权限管理', '/system/permissions', 'permission', 'permission:manage', 2, 4, 1),
                                                                                                                (1, '日志管理', '/system/logs', 'log', 'log:view', 2, 5, 1);

INSERT INTO sys_role_permission (role_id, permission_id) VALUES
                                                             (1, 1), (1, 2), (1, 3), (1, 4), (1, 5),
                                                             (2, 1), (2, 2), (2, 3), (2, 4), (2, 5),
                                                             (3, 1), (3, 5),
                                                             (4, 5);

INSERT INTO sys_user (username, password, real_name, phone, email, status, user_type) VALUES
                                                                                          ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '超级管理员', '13800138000', 'admin@example.com', 1, 4),
                                                                                          ('manager', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '平台管理员', '13800138001', 'manager@example.com', 1, 3),
                                                                                          ('store_manager', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '门店经理', '13800138002', 'store@example.com', 1, 5),
                                                                                          ('user1', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '张三', '13800138003', 'user1@example.com', 1, 1),
                                                                                          ('user2', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '李四', '13800138004', 'user2@example.com', 1, 1);

INSERT INTO sys_user_role (user_id, role_id) VALUES
                                                 (1, 1),
                                                 (2, 2),
                                                 (3, 3),
                                                 (4, 6),
                                                 (5, 6);