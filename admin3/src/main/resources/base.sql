-- 系统管理
-- sys_menu: table
create table if not exists `sys_menu` (
                                          `id` int NOT NULL AUTO_INCREMENT,
                                          `parent` int DEFAULT NULL COMMENT '父id',
                                          `menu_name` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '菜单名称',
                                          `path` varchar(120) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '菜单路径',
                                          `order_num` int DEFAULT '0' COMMENT '顺序序号，递增，越大约在后',
                                          `enable_tag` tinyint NOT NULL DEFAULT '1' COMMENT '启用标志',
                                          PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='菜单';



INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (1, 0, '系统管理', '/sysManager', 1000, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (2, 1, '用户管理', '/sysManager/user', 1100, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (3, 1, '角色管理', '/sysManager/role', 1200, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (4, 1, '菜单管理', '/sysManager/menu', 1300, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (5, 1, '操作日志', '/sysManager/operationLog', 1400, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (6, 2, '列表查询', '/user/find', 1101, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (7, 2, '添加用户', '/user/edit', 1102, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (8, 3, '列表查询', '/role/find', 1201, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (9, 3, '添加角色', '/role/edit', 1202, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (10, 3, '删除角色', '/role/del', 1203, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (11, 4, '列表查询', '/menu/find', 1301, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (12, 4, '添加菜单', '/menu/edit', 1302, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (13, 4, '删除菜单', '/menu/del', 1303, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (14, 2, '删除用户', '/user/del', 1103, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (15, 2, '修改密码', '/user/updatePassword', 1104, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (16, 2, '用户信息', '/user/info', 1105, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (17, 2, '个人信息修改', '/user/updateInfo', 1106, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (18, 5, '列表查询', '/operationLog/find', 1401, 1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (19,0,'面板','/dashboard',0,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (20,1,'系统设置','/sysManager/setting',1401,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (21,20,'查询','/setting/find',1402,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (22,20,'更新','/setting/update',1402,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (23,0,'框架权限','/framework',1001,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (24,23,'个人信息修改','/user/updateInfo',1002,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (25,23,'用户信息','/user/info',1003,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (26,23,'文件上传(本地)','/file/toLocal',1004,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (27,23,'文件上传(策略)','/file/uploadStrategy',1004,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (28,23,'文件上传(本地批量)','/file/uploadLocalBatch',1005,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (29,23,'文件上传(策略批量)','/file/uploadStrategyBatch',1005,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (30,23,'大文件上传(检查块)','/file/exists',1006,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (31,23,'大文件上传(合并块)','/file/merge',1006,1);
INSERT ignore INTO sys_menu (id, parent, menu_name, path, order_num, enable_tag) VALUES (32,23,'大文件上传(上传块)','/file/chunk',1006,1);

-- sys_operation_log: table
create table if not exists `sys_operation_log` (
                                                   `id` bigint NOT NULL AUTO_INCREMENT,
                                                   `user_id` int DEFAULT NULL COMMENT '用户',
                                                   `log_name` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '操作人',
                                                   `log_method` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '方法名',
                                                   `log_path` varchar(120) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '路径',
                                                   `log_param` json DEFAULT NULL COMMENT '参数',
                                                   `log_result_code` int DEFAULT NULL COMMENT '响应结果码',
                                                   `log_time` int DEFAULT NULL COMMENT '单位 ms',
                                                   `create_time` datetime NOT NULL DEFAULT (now()),
                                                   `update_time` datetime DEFAULT NULL,
                                                   PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='操作日志';

-- sys_role: table
create table if not exists `sys_role` (
                                          `id` int NOT NULL AUTO_INCREMENT,
                                          `role_name` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色名称',
                                          `menu_ids` json DEFAULT NULL COMMENT '菜单id',
                                          `enable_tag` tinyint NOT NULL DEFAULT '1' COMMENT '启用标志（0不 1启）',
                                          `create_time` datetime DEFAULT (now()),
                                          `update_time` datetime DEFAULT (now()),
                                          PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色';

INSERT ignore INTO sys_role (id, role_name, menu_ids, enable_tag, create_time, update_time) VALUES (1, '超级管理员', '[19, 1, 2, 6, 7, 14, 15, 16, 17, 3, 8, 9, 10, 4, 11, 12, 13, 5, 18, 20, 21, 22, 23, 24, 25, 27, 26, 29, 28, 32, 31, 30]', 1, '2024-05-24 00:00:00', '2024-05-24 00:00:00');

-- sys_user: table
create table if not exists `sys_user` (
                                          `id` int NOT NULL AUTO_INCREMENT,
                                          `role_id` int NOT NULL COMMENT '角色',
                                          `nick_name` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
                                          `account` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
                                          `password` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '密码',
                                          `email` varchar(160) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮件',
                                          `enable_tag` tinyint NOT NULL DEFAULT '1' COMMENT '启用标志（0不启用 1启用0）',
                                          `create_time` datetime DEFAULT (now()),
                                          `update_time` datetime DEFAULT (now()),
                                          `expired_time` datetime DEFAULT (now()),
                                          PRIMARY KEY (`id`),
                                          KEY `sys_user__role_fk` (`role_id`),
                                          CONSTRAINT `sys_user__role_fk` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户表';

INSERT ignore INTO sys_user (id, nick_name, account, password, email, enable_tag, create_time, update_time, role_id,expired_time) VALUES (1, '超级管理员', 'feeb3106e7031b0900487950484b2c3d', '49e364b4be3e3d314b85a953119317f5', '3f4345479bf9616d3bb743c4ad9ad955e7adf2da5ca5d811d4f23d34208d9f9d', 1, '2024-05-24 00:00:00', '2024-05-24 00:00:00', 1,'2100-05-24 00:00:00');

create table if not exists sys_setting
(
    user        json     null,
    application        json     null,
    create_time datetime DEFAULT (now()),
    update_time datetime DEFAULT (now())
);
INSERT ignore INTO  sys_setting (user, application, create_time, update_time) VALUES ('{"closedTime": 30, "errorCount": 3, "passwordInit": "ba730fbeadb1cb249aa559b49eb66b3f", "tokenExpired": 1, "accountLength": 6, "passwordLever": [0, 1, 2], "passwordLength": 6, "passwordExpired": 180, "forcedModification": true}', '{"operationLogStored": 180}', '2025-06-23 13:09:21', '2025-06-23 13:09:23');
