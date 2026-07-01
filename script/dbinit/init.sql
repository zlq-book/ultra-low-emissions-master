CREATE DATABASE  parkyz default character set utf8mb4 collate utf8mb4_general_ci;
USE parkyz;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;
-- ----------------------------
-- 1、部门表
-- ----------------------------
drop table if exists sys_dept;
create table sys_dept (
                          dept_id           bigint(20)      not null auto_increment    comment '部门id',
                          parent_id         bigint(20)      default 0                  comment '父部门id',
                          ancestors         varchar(100)     default ''                 comment '祖级列表',
                          dept_name         varchar(30)     default ''                 comment '部门名称',
                          order_num         int(4)          default 0                  comment '显示顺序',
                          leader            varchar(100)     default null               comment '负责人',
                          phone             varchar(11)     default null               comment '联系电话',
                          email             varchar(100)     default null               comment '邮箱',
                          status            char(1)         default '0'                comment '部门状态（0正常 1停用）',
                          del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
                          create_by         varchar(64)     default ''                 comment '创建者',
                          create_time 	    datetime                                   comment '创建时间',
                          update_by         varchar(64)     default ''                 comment '更新者',
                          update_time       datetime                                   comment '更新时间',
                          primary key (dept_id)
) engine=innodb auto_increment=200 comment = '部门表';
alter table sys_dept
    add dept_desc varchar(500) null comment '部门描述';

-- ----------------------------
-- 初始化-部门表数据
-- ----------------------------
INSERT INTO sys_dept (dept_id, parent_id, ancestors, dept_name, order_num, leader, phone, email, status, del_flag, create_by, create_time, update_by, update_time, dept_desc) VALUES (200, 0, '0,100', '园区管委会', 0, '18867507063', '18867507063', null, '0', '0', 'admin', '2022-01-18 10:27:28', 'admin', '2022-02-25 18:32:25', '2343213');
INSERT INTO sys_dept (dept_id, parent_id, ancestors, dept_name, order_num, leader, phone, email, status, del_flag, create_by, create_time, update_by, update_time, dept_desc) VALUES (201, 0, '0,100', '环保所', 2, '18867507063', null, null, '0', '0', 'admin', '2022-01-18 10:27:40', 'admin', '2022-02-23 16:18:01', null);
INSERT INTO sys_dept (dept_id, parent_id, ancestors, dept_name, order_num, leader, phone, email, status, del_flag, create_by, create_time, update_by, update_time, dept_desc) VALUES (202, 0, '0,100', '生态办', 3, 'stb_manager_1', null, null, '0', '0', 'admin', '2022-01-18 10:27:53', 'admin', '2022-01-25 14:35:09', null);
INSERT INTO sys_dept (dept_id, parent_id, ancestors, dept_name, order_num, leader, phone, email, status, del_flag, create_by, create_time, update_by, update_time, dept_desc) VALUES (203, 0, '0,100', '村建站', 4, 'cjz_manager_1', null, null, '0', '0', 'admin', '2022-01-18 10:28:04', 'admin', '2022-01-25 14:35:15', null);

-- ----------------------------
-- 2、用户信息表
-- ----------------------------
drop table if exists sys_user;
create table sys_user (
                          user_id           bigint(20)      not null auto_increment    comment '用户ID',
                          dept_id           bigint(20)      default null               comment '部门ID',
                          user_name         varchar(30)     not null                   comment '用户账号',
                          nick_name         varchar(30)     not null                   comment '用户昵称',
                          user_type         varchar(2)      default '00'               comment '用户类型（00系统用户）',
                          email             varchar(100)     default ''                 comment '用户邮箱',
                          phonenumber       varchar(11)     default ''                 comment '手机号码',
                          sex               char(1)         default '0'                comment '用户性别（0男 1女 2未知）',
                          avatar            varchar(100)    default ''                 comment '头像地址',
                          password          varchar(100)    default ''                 comment '密码',
                          status            char(1)         default '0'                comment '帐号状态（0正常 1停用）',
                          del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
                          login_ip          varchar(128)    default ''                 comment '最后登录IP',
                          login_date        datetime                                   comment '最后登录时间',
                          create_by         varchar(64)     default ''                 comment '创建者',
                          create_time       datetime                                   comment '创建时间',
                          update_by         varchar(64)     default ''                 comment '更新者',
                          update_time       datetime                                   comment '更新时间',
                          remark            varchar(500)    default null               comment '备注',
                          primary key (user_id)
) engine=innodb auto_increment=100 comment = '用户信息表';

-- ----------------------------
-- 初始化-用户信息表数据
-- ----------------------------
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (1, null, 'admin', 'admin', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2022-02-25 17:58:35', 'admin', '2021-12-31 17:32:43', 'admin', '2022-02-25 17:58:35', '管理员');
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (2, 200, 'gwh_manager_1', '管委会管理员1', '00', 'ry@qq.com', '15666666666', '1', '', '$2a$10$3mSTN5euZKTLjg3qg1.KmOGjAY5haIOGaf5NEQJxUYBPeGCfJtMf2', '0', '0', '59.52.183.201', '2022-02-24 16:01:31', 'admin', '2021-12-31 17:32:43', 'gwh_manager_1', '2022-02-24 16:01:31', '测试员');
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (3, 200, 'gwh_staff_1', '管委会员工1', '00', '', '', '0', '', '$2a$10$eFIgjSeNCeYJ74FmZu3gaO4O9b.Q16dZcYdIh4KKWlSBKSLS2hH3W', '0', '0', '127.0.0.1', '2021-05-30 02:00:37', 'admin', '2021-04-22 09:50:41', 'admin', '2022-02-10 18:34:51', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (4, 201, 'hbs_manager_1', '环保所管理员1', '00', '', '18867507054', '0', '', '$2a$10$/t8NSN3Xmg0freSH9P89zOSXP1thlBQof1txVuVVKPJZJZsdqFIni', '0', '0', '112.10.27.107', '2022-02-13 22:32:10', 'admin', '2021-05-30 01:16:02', 'hbs_manager_1', '2022-02-13 22:32:10', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (100, 201, 'hbs_staff_1', '环保所员工1', '00', '', '', '0', '', '$2a$10$B7g/7BmXpPWBy.O9.0VJJext/VnX.CTgkHPUZriwHYNEXbekQpVB6', '0', '0', '112.10.27.107', '2022-02-13 22:32:55', 'admin', '2022-01-20 18:34:59', 'hbs_staff_1', '2022-02-13 22:32:55', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (101, 202, 'stb_manager_1', '生态办管理员1', '00', '', '', '0', '', '$2a$10$gTLg9hh1Z1bWrHc9WbFLk.uRgmaEjerat0chPdmhzQMApQh2GH7fG', '0', '0', '112.10.27.107', '2022-02-13 22:37:59', 'admin', '2022-01-20 18:36:27', 'stb_manager_1', '2022-02-13 22:37:59', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (102, 202, 'stb_staff_1', '生态办员工1', '00', '', '', '0', '', '$2a$10$/DT1.dKQOqVYp0ZLeJ2R1.SDAPpZC9LwI82ako1ROr9d4wMZo0BDC', '0', '0', '', null, 'admin', '2022-01-20 18:36:55', 'admin', '2022-01-25 14:33:36', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (103, 203, 'cjz_manager_1', '村建站管理员1', '00', '', '18867507052', '0', '', '$2a$10$kI8FIpB7tg/tbCVxwy532ucNOvtkfvBRhdC.4FNKOBQpJGVz.eYbC', '0', '0', '', null, 'admin', '2022-01-20 18:37:39', 'admin', '2022-01-25 14:33:50', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (104, 203, 'cjz_staff_1', '村建站员工1', '00', '', '', '0', '', '$2a$10$lYpzt.2SVzdzgCV/SEgaAuMEitRztSFwgxe0eJnb5X//o0oq8lx2S', '0', '0', '', null, 'admin', '2022-01-20 18:38:10', 'admin', '2022-01-25 14:34:03', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (105, null, 'patrol_staff_1', '巡检人员1', '00', '', '', '0', '', '$2a$10$ulLGtnpHnwfiYxlBF/OuPu81HGPO7f.2AddLco.NJHb2MG3irN9e.', '0', '0', '117.42.100.228', '2022-01-31 20:54:04', 'admin', '2022-01-20 18:38:44', 'patrol_staff_1', '2022-01-31 20:54:04', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (106, null, 'patrol_staff_2', '巡检人员2', '00', '', '', '0', '', '$2a$10$FgFbMvVSWxZaP65dZMJc.u43B26podq2N5vUCgsjRnZd.RGj5Q5ai', '0', '0', '', null, 'admin', '2022-01-20 18:38:59', 'admin', '2022-01-25 14:34:52', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (107, null, 'earth_sewage_1', '大地污水公司员工1', '00', '', '18800000000', '0', '', '$2a$10$iQp52so8jsJZLuTh//tCYednEyxxJRnkAocgxdEy5ZsiWuQpCbUea', '0', '0', '', null, 'admin', '2022-01-25 14:29:54', 'admin', '2022-01-25 14:29:54', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (108, null, 'company_1', '企业用户1', '00', '', '18800000001', '0', '', '$2a$10$HGf7aAEUB9KTCBVr9R6fcejHA8TFqEkQ1hN7Q.IYBNNk7CFBv7INe', '0', '0', '112.10.27.107', '2022-02-11 22:13:29', 'admin', '2022-01-25 16:27:43', 'company_1', '2022-02-11 22:13:29', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (109, null, 'company_2', '企业用户2', '00', '', '18800000002', '0', '', '$2a$10$QgZ2KKC/BkWp0oY122xWxOypyhtPBn0ui4ICiMGVdumXiEjpof0UO', '0', '0', '', null, 'admin', '2022-01-25 16:28:17', 'admin', '2022-01-25 16:28:17', null);
INSERT INTO sys_user (user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_by, create_time, update_by, update_time, remark) VALUES (110, null, 'company_3', '企业用户3', '00', '', '18800000003', '0', '', '$2a$10$aN6X6k8mTFyBBkOO2MnZO./n/.KQu8eS4FN0e8vCnXUEb171fsqzi', '0', '0', '', null, 'admin', '2022-01-25 16:28:35', 'admin', '2022-01-25 16:28:35', null);

-- ----------------------------
-- 3、岗位信息表
-- ----------------------------
drop table if exists sys_post;
create table sys_post
(
    post_id       bigint(20)      not null auto_increment    comment '岗位ID',
    post_code     varchar(64)     not null                   comment '岗位编码',
    post_name     varchar(100)     not null                   comment '岗位名称',
    post_sort     int(4)          not null                   comment '显示顺序',
    status        char(1)         not null                   comment '状态（0正常 1停用）',
    create_by     varchar(64)     default ''                 comment '创建者',
    create_time   datetime                                   comment '创建时间',
    update_by     varchar(64)     default ''			       comment '更新者',
    update_time   datetime                                   comment '更新时间',
    remark        varchar(500)    default null               comment '备注',
    primary key (post_id)
) engine=innodb comment = '岗位信息表';

-- ----------------------------
-- 初始化-岗位信息表数据
-- ----------------------------
insert into sys_post values(1, 'ceo',  '董事长',    1, '0', 'admin', sysdate(), '', null, '');
insert into sys_post values(2, 'se',   '项目经理',  2, '0', 'admin', sysdate(), '', null, '');
insert into sys_post values(3, 'hr',   '人力资源',  3, '0', 'admin', sysdate(), '', null, '');
insert into sys_post values(4, 'user', '普通员工',  4, '0', 'admin', sysdate(), '', null, '');


-- ----------------------------
-- 4、角色信息表
-- ----------------------------
drop table if exists sys_role;
create table sys_role (
                          role_id              bigint(20)      not null auto_increment    comment '角色ID',
                          role_name            varchar(30)     not null                   comment '角色名称',
                          role_key             varchar(100)    not null                   comment '角色权限字符串',
                          role_sort            int(4)          not null                   comment '显示顺序',
                          data_scope           char(1)         default '1'                comment '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
                          menu_check_strictly  tinyint(1)      default 1                  comment '菜单树选择项是否关联显示',
                          dept_check_strictly  tinyint(1)      default 1                  comment '部门树选择项是否关联显示',
                          status               char(1)         not null                   comment '角色状态（0正常 1停用）',
                          del_flag             char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
                          create_by            varchar(64)     default ''                 comment '创建者',
                          create_time          datetime                                   comment '创建时间',
                          update_by            varchar(64)     default ''                 comment '更新者',
                          update_time          datetime                                   comment '更新时间',
                          remark               varchar(500)    default null               comment '备注',
                          primary key (role_id)
) engine=innodb auto_increment=100 comment = '角色信息表';
alter table sys_role
    add role_type int(2) default 0 not null comment '角色类型:0.系统管理员,1.园区管理员,2.园区普通人员,3.巡检,4.企业,5.通知人员';


-- ----------------------------
-- 初始化-角色信息表数据
-- ----------------------------
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (1, '超级管理员', 'admin', 0, '1', 1, 1, '0', '0', 'admin', '2021-12-31 17:32:45', '', null, '超级管理员', 0);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (2, '园区管委会管理员', 'gwh_manager', 1, '1', 1, 1, '0', '0', 'admin', '2021-12-31 17:32:45', 'gwh_manager_1', '2022-02-09 10:29:35', '园区管委会管理员', 1);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (100, '园区管委会员工', 'gwh_staff', 2, '1', 1, 1, '0', '0', 'admin', '2022-01-18 10:36:07', 'admin', '2022-01-18 19:05:46', null, 2);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (101, '环保所管理员', 'hbs_manager', 3, '1', 1, 1, '0', '0', 'admin', '2022-01-18 10:37:07', 'admin', '2022-01-18 10:37:07', null, 1);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (102, '环保所员工', 'hbs_staff', 4, '1', 1, 1, '0', '0', 'admin', '2022-01-18 10:37:53', 'admin', '2022-01-18 10:37:53', null, 2);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (103, '生态办管理员', 'stb_manager', 5, '1', 1, 1, '0', '0', 'admin', '2022-01-18 10:38:23', 'admin', '2022-01-18 10:38:23', null, 1);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (104, '生态办员工', 'stb_staff', 6, '1', 1, 1, '0', '0', 'admin', '2022-01-18 10:38:44', 'admin', '2022-01-18 10:38:44', null, 2);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (105, '村建站管理员', 'cjz_manager', 7, '1', 1, 1, '0', '0', 'admin', '2022-01-18 10:42:31', 'admin', '2022-01-18 10:42:31', null, 1);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (106, '村建站员工', 'cjz_staff', 8, '1', 1, 1, '0', '0', 'admin', '2022-01-18 10:42:45', 'admin', '2022-01-18 11:17:31', null, 2);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (107, '外部巡检管理员', 'patrol_manager', 10, '1', 1, 1, '0', '0', 'admin', '2022-01-18 11:05:24', 'admin', '2022-02-11 14:43:02', null, 3);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (108, '大地污水公司', 'earth_sewage', 20, '1', 1, 1, '0', '0', 'admin', '2022-01-18 11:06:31', 'admin', '2022-01-25 14:53:56', null, 5);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (109, '企业员工', 'company_staff', 31, '1', 0, 1, '0', '0', 'admin', '2022-01-25 10:37:07', 'admin', '2022-02-11 14:43:43', null, 4);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (110, '外部巡检员工', 'patrol_staff', 11, '1', 1, 1, '0', '0', 'admin', '2022-02-09 00:06:03', 'admin', '2022-02-22 11:32:13', null, 0);
INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, update_by, update_time, remark, role_type) VALUES (111, '企业管理员', 'company_manager', 30, '1', 1, 1, '0', '0', 'admin', '2022-02-09 00:10:47', 'admin', '2022-02-11 14:43:24', null, 4);

-- ----------------------------
-- 5、菜单权限表
-- ----------------------------
drop table if exists sys_menu;
create table sys_menu (
                          menu_id           bigint(20)      not null auto_increment    comment '菜单ID',
                          menu_name         varchar(100)     not null                   comment '菜单名称',
                          parent_id         bigint(20)      default 0                  comment '父菜单ID',
                          order_num         int(4)          default 0                  comment '显示顺序',
                          path              varchar(200)    default ''                 comment '路由地址',
                          component         varchar(255)    default null               comment '组件路径',
                          query             varchar(255)    default null               comment '路由参数',
                          is_frame          int(1)          default 1                  comment '是否为外链（0是 1否）',
                          is_cache          int(1)          default 0                  comment '是否缓存（0缓存 1不缓存）',
                          menu_type         char(1)         default ''                 comment '菜单类型（M目录 C菜单 F按钮）',
                          visible           char(1)         default 0                  comment '菜单状态（0显示 1隐藏）',
                          status            char(1)         default 0                  comment '菜单状态（0正常 1停用）',
                          perms             varchar(100)    default null               comment '权限标识',
                          icon              varchar(100)    default '#'                comment '菜单图标',
                          create_by         varchar(64)     default ''                 comment '创建者',
                          create_time       datetime                                   comment '创建时间',
                          update_by         varchar(64)     default ''                 comment '更新者',
                          update_time       datetime                                   comment '更新时间',
                          remark            varchar(500)    default ''                 comment '备注',
                          primary key (menu_id)
) engine=innodb auto_increment=2000 comment = '菜单权限表';
alter table sys_menu
    add navigate_type int(2) default 0 not null comment '导航类型';

-- ----------------------------
-- 初始化-菜单信息表数据
-- ----------------------------

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('系统管理', 0, 1, 'system', null, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2021-12-31 17:32:45', 'admin', '2022-02-21 17:32:06', '系统管理目录', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('系统监控', 0, 2, 'monitor', null, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2021-12-31 17:32:45', 'admin', '2022-02-21 17:32:11', '系统监控目录', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('系统工具', 0, 3, 'tool', null, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2021-12-31 17:32:45', 'admin', '2022-02-21 17:32:16', '系统工具目录', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2021-12-31 17:32:45', 'admin', '2022-02-21 17:32:06', '用户管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2021-12-31 17:32:45', 'admin', '2022-02-21 17:32:06', '角色管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2021-12-31 17:32:46', 'admin', '2022-02-21 17:32:06', '菜单管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2021-12-31 17:32:46', 'admin', '2022-02-21 17:32:06', '部门管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2021-12-31 17:32:46', 'admin', '2022-02-21 17:32:06', '岗位管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2021-12-31 17:32:46', 'admin', '2022-02-21 17:32:06', '字典管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2021-12-31 17:32:46', 'admin', '2022-02-21 17:32:06', '参数设置菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2021-12-31 17:32:46', 'admin', '2022-02-21 17:32:06', '通知公告菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2021-12-31 17:32:46', 'admin', '2022-02-21 17:32:06', '日志管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2021-12-31 17:32:47', 'admin', '2022-02-21 17:32:11', '在线用户菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2021-12-31 17:32:47', 'admin', '2022-02-21 17:32:11', '数据监控菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2021-12-31 17:32:47', 'admin', '2022-02-21 17:32:11', '缓存监控菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2021-12-31 17:32:47', 'admin', '2022-02-21 17:32:16', '表单构建菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2021-12-31 17:32:47', 'admin', '2022-02-21 17:32:16', '代码生成菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2021-12-31 17:32:47', 'admin', '2022-02-21 17:32:16', '系统接口菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('Admin监控', 2, 5, 'Admin', 'monitor/admin/index', '', 1, 0, 'C', '0', '0', 'monitor:admin:list', 'dashboard', 'admin', '2021-12-31 17:32:47', 'admin', '2022-02-21 17:32:11', 'Admin监控菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('文件管理', 1, 10, 'oss', 'system/oss/index', '', 1, 0, 'C', '0', '0', 'system:oss:list', 'upload', 'admin', '2021-12-31 17:32:48', 'admin', '2022-02-21 17:32:06', '文件管理菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('任务调度中心', 2, 5, 'XxlJob', 'monitor/xxljob/index', '', 1, 0, 'C', '0', '0', 'monitor:xxljob:list', 'job', 'admin', '2021-12-31 17:32:48', 'admin', '2022-02-21 17:32:11', 'Xxl-Job控制台菜单', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2021-12-31 17:32:48', '', null, '操作日志菜单', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2021-12-31 17:32:48', '', null, '登录日志菜单', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2021-12-31 17:32:48', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2021-12-31 17:32:48', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2021-12-31 17:32:48', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2021-12-31 17:32:48', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2021-12-31 17:32:48', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2021-12-31 17:32:48', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2021-12-31 17:32:49', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2021-12-31 17:32:49', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2021-12-31 17:32:49', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2021-12-31 17:32:49', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2021-12-31 17:32:49', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2021-12-31 17:32:50', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2021-12-31 17:32:51', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2021-12-31 17:32:52', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2021-12-31 17:32:52', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2021-12-31 17:32:52', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2021-12-31 17:32:52', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2021-12-31 17:32:52', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2021-12-31 17:32:52', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2021-12-31 17:32:52', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('日志导出', 500, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2021-12-31 17:32:53', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('生成查询', 115, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('生成修改', 115, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('生成删除', 115, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('导入代码', 115, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('预览代码', 115, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('生成代码', 115, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2021-12-31 17:32:54', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('文件查询', 118, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:query', '#', 'admin', '2021-12-31 17:32:55', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('文件上传', 118, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:upload', '#', 'admin', '2021-12-31 17:32:55', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('文件下载', 118, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:download', '#', 'admin', '2021-12-31 17:32:55', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('文件删除', 118, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:remove', '#', 'admin', '2021-12-31 17:32:55', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('配置添加', 118, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:add', '#', 'admin', '2021-12-31 17:32:55', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('配置编辑', 118, 6, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:edit', '#', 'admin', '2021-12-31 17:32:55', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保档案', 0, 11, 'pollution-source-mamager/env-doc', null, null, 1, 0, 'M', '0', '0', null, 'education', 'admin', '2022-01-04 15:54:03', 'admin', '2022-02-22 23:47:02', '', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业列表', 2000, 1, 'company', 'pollution-source-mamager/env-doc/company/index', null, 1, 0, 'C', '0', '0', 'biz:company:list', '#', 'admin', '2022-01-05 11:17:08', 'admin', '2022-02-22 23:47:02', '企业菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业查询', 2001, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:company:query', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业新增', 2001, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:company:add', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业修改', 2001, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:company:edit', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业删除', 2001, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:company:remove', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业导出', 2001, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:company:export', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('生产信息', 2000, 2, 'companyProduct', 'pollution-source-mamager/env-doc/companyProduct/index', null, 1, 0, 'C', '0', '0', 'biz:companyProduct:list', '#', 'admin', '2022-01-05 11:17:08', 'admin', '2022-02-22 23:47:02', '企业生产信息菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业生产信息查询', 2007, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProduct:query', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业生产信息新增', 2007, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProduct:add', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业生产信息修改', 2007, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProduct:edit', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业生产信息删除', 2007, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProduct:remove', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业生产信息导出', 2007, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProduct:export', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业水平衡', 2079, 3, 'companyWaterBalance', 'pollution-source-mamager/water-balance/companyWaterBalance/index', null, 1, 0, 'C', '0', '0', 'biz:companyWaterBalance:list', '#', 'admin', '2022-01-05 11:17:08', 'admin', '2022-02-22 23:47:10', '企业水平衡菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业水平衡查询', 2013, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyWaterBalance:query', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业水平衡新增', 2013, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyWaterBalance:add', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业水平衡修改', 2013, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyWaterBalance:edit', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业水平衡删除', 2013, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyWaterBalance:remove', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业水平衡导出', 2013, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyWaterBalance:export', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('信访投诉', 2000, 10, 'companyComplaint', 'pollution-source-mamager/env-doc/companyComplaint/index', null, 1, 0, 'C', '0', '0', 'biz:companyComplaint:list', '#', 'admin', '2022-01-05 11:17:08', 'admin', '2022-02-22 23:47:02', '企业信访投诉菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业信访投诉查询', 2019, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyComplaint:query', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业信访投诉新增', 2019, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyComplaint:add', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业信访投诉修改', 2019, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyComplaint:edit', '#', 'admin', '2022-01-05 11:17:08', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业信访投诉删除', 2019, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyComplaint:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业信访投诉导出', 2019, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyComplaint:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('排水许可', 2000, 9, 'companyDrainLicense', 'pollution-source-mamager/env-doc/companyDrainLicense/index', null, 1, 0, 'C', '0', '0', 'biz:companyDrainLicense:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:02', '企业排水许可菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水许可查询', 2025, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainLicense:query', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水许可新增', 2025, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainLicense:add', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水许可修改', 2025, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainLicense:edit', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水许可删除', 2025, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainLicense:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水许可导出', 2025, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainLicense:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水量', 2079, 2, 'companyDrainRecord', 'pollution-source-mamager/water-balance/companyDrainRecord/index', null, 1, 0, 'C', '0', '0', 'biz:companyDrainRecord:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:10', '企业排水量菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水量查询', 2031, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainRecord:query', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水量新增', 2031, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainRecord:add', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水量修改', 2031, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainRecord:edit', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水量删除', 2031, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainRecord:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排水量导出', 2031, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyDrainRecord:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('应急预案', 2000, 6, 'companyEmergencyPlan', 'pollution-source-mamager/env-doc/companyEmergencyPlan/index', null, 1, 0, 'C', '0', '0', 'biz:companyEmergencyPlan:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:02', '企业应急预案菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业应急预案查询', 2037, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEmergencyPlan:query', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业应急预案新增', 2037, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEmergencyPlan:add', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业应急预案修改', 2037, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEmergencyPlan:edit', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业应急预案删除', 2037, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEmergencyPlan:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业应急预案导出', 2037, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEmergencyPlan:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('环保验收', 2000, 7, 'companyEpAcceptance', 'pollution-source-mamager/env-doc/companyEpAcceptance/index', null, 1, 0, 'C', '0', '0', 'biz:companyEpAcceptance:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:02', '企业环保验收菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保验收查询', 2043, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpAcceptance:query', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保验收新增', 2043, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpAcceptance:add', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保验收修改', 2043, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpAcceptance:edit', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保验收删除', 2043, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpAcceptance:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保验收导出', 2043, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpAcceptance:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('环保设施', 2000, 4, 'companyEpFacility', 'pollution-source-mamager/env-doc/companyEpFacility/index', null, 1, 0, 'C', '0', '0', 'biz:companyEpFacility:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:02', '企业环保设施菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保设施查询', 2049, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpFacility:query', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保设施新增', 2049, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpFacility:add', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保设施修改', 2049, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpFacility:edit', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保设施删除', 2049, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpFacility:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保设施导出', 2049, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyEpFacility:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('建设项目', 2000, 5, 'companyProject', 'pollution-source-mamager/env-doc/companyProject/index', null, 1, 0, 'C', '0', '0', 'biz:companyProject:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:02', '企业建设项目菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业建设项目查询', 2055, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProject:query', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业建设项目新增', 2055, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProject:add', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业建设项目修改', 2055, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProject:edit', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业建设项目删除', 2055, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProject:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业建设项目导出', 2055, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyProject:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('排污许可', 2000, 8, 'companySewageLicense', 'pollution-source-mamager/env-doc/companySewageLicense/index', null, 1, 0, 'C', '0', '0', 'biz:companySewageLicense:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:02', '企业排污许可菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污许可查询', 2061, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewageLicense:query', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污许可新增', 2061, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewageLicense:add', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污许可修改', 2061, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewageLicense:edit', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污许可删除', 2061, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewageLicense:remove', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污许可导出', 2061, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewageLicense:export', '#', 'admin', '2022-01-05 11:17:09', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('排污信息', 2000, 3, 'companySewage', 'pollution-source-mamager/env-doc/companySewage/index', null, 1, 0, 'C', '0', '0', 'biz:companySewage:list', '#', 'admin', '2022-01-05 11:17:09', 'admin', '2022-02-22 23:47:02', '企业排污信息菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污信息查询', 2067, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewage:query', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污信息新增', 2067, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewage:add', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污信息修改', 2067, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewage:edit', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污信息删除', 2067, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewage:remove', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业排污信息导出', 2067, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companySewage:export', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业用水量', 2079, 1, 'companyUsewaterRecord', 'pollution-source-mamager/water-balance/companyUsewaterRecord/index', null, 1, 0, 'C', '0', '0', 'biz:companyUsewaterRecord:list', '#', 'admin', '2022-01-05 11:17:10', 'admin', '2022-02-22 23:47:10', '企业用水量菜单', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业用水量查询', 2073, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyUsewaterRecord:query', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业用水量新增', 2073, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyUsewaterRecord:add', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业用水量修改', 2073, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyUsewaterRecord:edit', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业用水量删除', 2073, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyUsewaterRecord:remove', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业用水量导出', 2073, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:companyUsewaterRecord:export', '#', 'admin', '2022-01-05 11:17:10', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业水平衡监管', 0, 12, 'pollution-source-mamager/water-balance', null, null, 1, 0, 'M', '0', '0', null, 'balance', 'admin', '2022-01-05 15:03:13', 'admin', '2022-02-22 23:47:10', '', 2);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('排水信息化管理', 0, 21, 'smart-drain/info', null, null, 1, 0, 'M', '0', '0', null, 'example', 'admin', '2022-01-05 15:04:06', 'admin', '2022-02-21 17:32:37', '', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('排水智慧化感知', 0, 22, 'smart-drain/device', null, null, 1, 0, 'M', '0', '0', null, 'energy', 'admin', '2022-01-05 15:04:50', 'admin', '2022-03-13 23:17:36', '', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('remove排水设施智慧化感知抽象', 2081, 1, 'drainDevice', 'smart-drain/monitor/drainDevice/index', null, 1, 0, 'C', '1', '0', 'biz:drainDevice:list', '#', 'admin', '2022-01-05 15:27:27', 'gwh_manager_1', '2022-03-15 00:03:49', '智慧排水-雨污管网监控-排水设施智慧化感知抽象菜单', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污管网监控-排水设施智慧化感知抽象查询', 2082, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainDevice:query', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污管网监控-排水设施智慧化感知抽象新增', 2082, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainDevice:add', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污管网监控-排水设施智慧化感知抽象修改', 2082, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainDevice:edit', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污管网监控-排水设施智慧化感知抽象删除', 2082, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainDevice:remove', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污管网监控-排水设施智慧化感知抽象导出', 2082, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainDevice:export', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('入河排口档案', 2080, 2, 'drainIntoRiverArchives', 'smart-drain/info/drainIntoRiverArchives/index', null, 1, 0, 'C', '0', '0', 'biz:drainIntoRiverArchives:list', '#', 'admin', '2022-01-05 15:27:28', 'admin', '2022-02-21 17:32:37', '智慧排水-入河排口档案菜单', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-入河排口档案查询', 2088, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainIntoRiverArchives:query', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-入河排口档案新增', 2088, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainIntoRiverArchives:add', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-入河排口档案修改', 2088, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainIntoRiverArchives:edit', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-入河排口档案删除', 2088, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainIntoRiverArchives:remove', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-入河排口档案导出', 2088, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainIntoRiverArchives:export', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('管网档案', 2080, 1, 'drainPipeNetworkArchives', 'smart-drain/info/drainPipeNetworkArchives/index', null, 1, 0, 'C', '0', '0', 'biz:drainPipeNetworkArchives:list', '#', 'admin', '2022-01-05 15:27:28', 'admin', '2022-02-21 17:32:37', '智慧排水-排水设施信息化管理菜单', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-排水设施信息化管理查询', 2094, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPipeNetworkArchives:query', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-排水设施信息化管理新增', 2094, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPipeNetworkArchives:add', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-排水设施信息化管理修改', 2094, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPipeNetworkArchives:edit', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-排水设施信息化管理删除', 2094, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPipeNetworkArchives:remove', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-排水设施信息化管理导出', 2094, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPipeNetworkArchives:export', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('泵站档案', 2080, 4, 'drainPumpStationArchives', 'smart-drain/info/drainPumpStationArchives/index', null, 1, 0, 'C', '0', '0', 'biz:drainPumpStationArchives:list', '#', 'admin', '2022-01-05 15:27:28', 'admin', '2022-02-21 17:32:37', '智慧排水-泵站档案菜单', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-泵站档案查询', 2100, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPumpStationArchives:query', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-泵站档案新增', 2100, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPumpStationArchives:add', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-泵站档案修改', 2100, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPumpStationArchives:edit', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-泵站档案删除', 2100, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPumpStationArchives:remove', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-泵站档案导出', 2100, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainPumpStationArchives:export', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('雨污井档案', 2080, 3, 'drainRainSewageWellArchives', 'smart-drain/info/drainRainSewageWellArchives/index', null, 1, 0, 'C', '0', '0', 'biz:drainRainSewageWellArchives:list', '#', 'admin', '2022-01-05 15:27:28', 'admin', '2022-02-21 17:32:37', '智慧排水-雨污井档案菜单', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污井档案查询', 2106, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainRainSewageWellArchives:query', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污井档案新增', 2106, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainRainSewageWellArchives:add', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污井档案修改', 2106, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainRainSewageWellArchives:edit', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污井档案删除', 2106, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainRainSewageWellArchives:remove', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-雨污井档案导出', 2106, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainRainSewageWellArchives:export', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('remove智慧排水-传感器-排水设施智慧化感知抽象', 2081, 1, 'drainSensor', 'smart-drain/monitor/drainSensor/index', null, 1, 0, 'C', '1', '0', 'biz:drainSensor:list', '#', 'admin', '2022-01-05 15:27:28', 'gwh_manager_1', '2022-03-15 00:03:42', '智慧排水-传感器-排水设施智慧化感知抽象菜单', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-传感器-排水设施智慧化感知抽象查询', 2112, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainSensor:query', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-传感器-排水设施智慧化感知抽象新增', 2112, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainSensor:add', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-传感器-排水设施智慧化感知抽象修改', 2112, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainSensor:edit', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-传感器-排水设施智慧化感知抽象删除', 2112, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainSensor:remove', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水-传感器-排水设施智慧化感知抽象导出', 2112, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:drainSensor:export', '#', 'admin', '2022-01-05 15:27:28', '', null, '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检管理', 0, 30, 'patrol-center', null, null, 1, 0, 'M', '0', '0', null, 'tree-table', 'admin', '2022-01-15 14:53:47', 'admin', '2022-02-21 17:32:47', '', 6);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司管理', 2154, 3, 'patrolCompany', 'patrol-center/patrolCompany/index', null, 1, 0, 'C', '0', '0', 'biz:patrolCompany:list', '#', 'admin', '2022-01-15 15:00:20', 'admin', '2022-02-21 17:32:47', '巡检公司管理菜单', 6);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司管理查询', 2191, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolCompany:query', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司管理新增', 2191, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolCompany:add', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司管理修改', 2191, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolCompany:edit', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司管理删除', 2191, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolCompany:remove', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司管理导出', 2191, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolCompany:export', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划管理', 2154, 1, 'patrolPlan', 'patrol-center/patrolPlan/index', null, 1, 0, 'C', '0', '0', 'biz:patrolPlan:list', '#', 'admin', '2022-01-15 15:00:20', 'admin', '2022-02-21 17:32:47', '巡检计划管理菜单', 6);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划管理查询', 2197, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlan:query', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划管理新增', 2197, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlan:add', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划管理修改', 2197, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlan:edit', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划管理删除', 2197, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlan:remove', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划管理导出', 2197, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlan:export', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划点位', 2154, 11, 'patrolPlanPoint', 'biz/patrolPlanPoint/index', null, 1, 0, 'C', '1', '1', 'biz:patrolPlanPoint:list', '#', 'admin', '2022-01-15 15:00:20', 'admin', '2022-02-21 17:32:47', '巡检计划点位菜单', 6);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划点位查询', 2203, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlanPoint:query', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划点位新增', 2203, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlanPoint:add', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划点位修改', 2203, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlanPoint:edit', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划点位删除', 2203, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlanPoint:remove', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检计划点位导出', 2203, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolPlanPoint:export', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司人员', 2154, 31, 'patrolStaff', 'biz/patrolStaff/index', null, 1, 0, 'C', '1', '1', 'biz:patrolStaff:list', '#', 'admin', '2022-01-15 15:00:20', 'admin', '2022-02-21 17:32:47', '巡检公司人员菜单', 6);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司人员查询', 2209, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolStaff:query', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司人员新增', 2209, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolStaff:add', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司人员修改', 2209, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolStaff:edit', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司人员删除', 2209, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolStaff:remove', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检公司人员导出', 2209, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolStaff:export', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务管理', 2154, 2, 'patrolTask', 'patrol-center/patrolTask/index', null, 1, 0, 'C', '0', '0', 'biz:patrolTask:list', '#', 'admin', '2022-01-15 15:00:20', 'admin', '2022-02-21 17:32:47', '巡检任务管理菜单', 6);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务管理查询', 2215, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTask:query', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务管理新增', 2215, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTask:add', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务管理修改', 2215, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTask:edit', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务管理删除', 2215, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTask:remove', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务管理导出', 2215, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTask:export', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务点位', 2154, 21, 'patrolTaskPoint', 'biz/patrolTaskPoint/index', null, 1, 0, 'C', '1', '1', 'biz:patrolTaskPoint:list', '#', 'admin', '2022-01-15 15:00:20', 'admin', '2022-02-21 17:32:47', '巡检任务点位菜单', 6);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务点位查询', 2221, 1, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTaskPoint:query', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务点位新增', 2221, 2, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTaskPoint:add', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务点位修改', 2221, 3, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTaskPoint:edit', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务点位删除', 2221, 4, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTaskPoint:remove', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检任务点位导出', 2221, 5, '#', '', null, 1, 0, 'F', '0', '0', 'biz:patrolTaskPoint:export', '#', 'admin', '2022-01-15 15:00:20', '', null, '', 8);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('事件中心', 0, 40, 'event', null, null, 1, 0, 'M', '0', '0', null, 'code', 'admin', '2022-01-18 10:20:20', 'admin', '2022-02-21 17:32:52', '', 7);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('设备告警', 2227, 2, 'alarmMage', 'event-center/alarmMage/index', null, 1, 0, 'C', '0', '0', 'biz:eventCenter:alarmMage', '#', 'admin', '2022-01-18 19:01:37', 'admin', '2022-02-21 17:32:52', '', 7);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('问题上报', 2227, 3, 'problemReport', 'event-center/problemReport/index', null, 1, 0, 'C', '0', '0', 'biz:eventCenter:problemReport', '#', 'admin', '2022-01-18 19:04:52', 'admin', '2022-02-21 17:32:52', '', 7);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('雨水管网监控', 2081, 1, 'rainPipe', 'smart-drain/monitor/rainPipe/index', null, 1, 0, 'C', '0', '0', null, '#', 'admin', '2022-01-20 22:31:45', 'admin', '2022-02-21 17:32:42', '', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('雨排口控制系统', 2081, 2, 'rainOutlet', 'smart-drain/monitor/rainOutlet/index', null, 1, 0, 'C', '0', '0', null, '#', 'admin', '2022-01-20 22:33:07', 'admin', '2022-02-21 17:32:42', '', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('污水管网监控', 2081, 3, 'sewagePipe', 'smart-drain/monitor/sewagePipe/index', null, 1, 0, 'C', '0', '0', null, '#', 'admin', '2022-01-20 22:33:38', 'admin', '2022-02-21 17:32:42', '', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('水质监控', 2081, 4, 'waterQuality', 'smart-drain/monitor/waterQuality/index', null, 1, 0, 'C', '0', '0', null, '#', 'admin', '2022-01-20 22:34:03', 'admin', '2022-02-21 17:32:42', '', 4);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('统计报表', 2227, 1, 'eventStats', 'event-center/eventStats/index', null, 1, 0, 'C', '0', '0', 'biz:eventCenter:eventStats', 'chart', 'admin', '2022-01-29 21:57:04', 'admin', '2022-02-21 17:32:52', '', 7);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('主页导航', 0, 41, 'nav', null, null, 1, 0, 'M', '1', '0', null, '#', 'admin', '2022-03-04 16:20:26', 'admin', '2022-03-04 16:20:35', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('驾驶舱', 2246, 1, '', null, null, 1, 0, 'F', '0', '0', 'nav:one:view', '#', 'admin', '2022-03-04 16:32:20', 'admin', '2022-03-04 16:32:20', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('污染源管控', 2246, 2, '', null, null, 1, 0, 'F', '0', '0', 'nav:two:view', '#', 'admin', '2022-03-04 16:32:50', 'admin', '2022-03-04 16:32:50', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧排水', 2246, 3, '', null, null, 1, 0, 'F', '0', '0', 'nav:three:view', '#', 'admin', '2022-03-04 16:34:20', 'admin', '2022-03-04 16:34:20', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('企业环保码', 2246, 4, '', null, null, 1, 0, 'F', '0', '0', 'nav:four:view', '#', 'admin', '2022-03-04 16:34:42', 'admin', '2022-03-04 16:34:42', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('智慧河道', 2246, 5, '', null, null, 1, 0, 'F', '0', '0', 'nav:five:view', '#', 'admin', '2022-03-04 16:35:14', 'admin', '2022-03-04 16:35:14', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('巡检中心', 2246, 6, '', null, null, 1, 0, 'F', '0', '0', 'nav:six:view', '#', 'admin', '2022-03-04 16:35:38', 'admin', '2022-03-04 16:35:38', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('事件中心', 2246, 7, '', null, null, 1, 0, 'F', '0', '0', 'nav:seven:view', '#', 'admin', '2022-03-04 16:36:00', 'admin', '2022-03-04 16:36:00', '', 0);
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark, navigate_type) VALUES ('系统管理', 2246, 8, '', null, null, 1, 0, 'F', '0', '0', 'nav:eight:view', '#', 'admin', '2022-03-04 16:36:21', 'admin', '2022-03-04 16:36:21', '', 0);


-- ----------------------------
-- 6、用户和角色关联表  用户N-1角色
-- ----------------------------
drop table if exists sys_user_role;
create table sys_user_role (
                               user_id   bigint(20) not null comment '用户ID',
                               role_id   bigint(20) not null comment '角色ID',
                               primary key(user_id, role_id)
) engine=innodb comment = '用户和角色关联表';

-- ----------------------------
-- 初始化-用户和角色关联表数据
-- ----------------------------
INSERT INTO sys_user_role (user_id, role_id) VALUES (1, 1);
INSERT INTO sys_user_role (user_id, role_id) VALUES (2, 2);
INSERT INTO sys_user_role (user_id, role_id) VALUES (3, 100);
INSERT INTO sys_user_role (user_id, role_id) VALUES (4, 101);
INSERT INTO sys_user_role (user_id, role_id) VALUES (100, 102);
INSERT INTO sys_user_role (user_id, role_id) VALUES (101, 103);
INSERT INTO sys_user_role (user_id, role_id) VALUES (102, 104);
INSERT INTO sys_user_role (user_id, role_id) VALUES (103, 105);
INSERT INTO sys_user_role (user_id, role_id) VALUES (104, 106);
INSERT INTO sys_user_role (user_id, role_id) VALUES (105, 107);
INSERT INTO sys_user_role (user_id, role_id) VALUES (106, 107);
INSERT INTO sys_user_role (user_id, role_id) VALUES (107, 108);
INSERT INTO sys_user_role (user_id, role_id) VALUES (108, 109);
INSERT INTO sys_user_role (user_id, role_id) VALUES (109, 109);
INSERT INTO sys_user_role (user_id, role_id) VALUES (110, 109);
INSERT INTO sys_user_role (user_id, role_id) VALUES (111, 2);
INSERT INTO sys_user_role (user_id, role_id) VALUES (112, 107);
INSERT INTO sys_user_role (user_id, role_id) VALUES (114, 106);
INSERT INTO sys_user_role (user_id, role_id) VALUES (115, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (116, 109);
INSERT INTO sys_user_role (user_id, role_id) VALUES (117, 102);
INSERT INTO sys_user_role (user_id, role_id) VALUES (118, 106);
INSERT INTO sys_user_role (user_id, role_id) VALUES (119, 110);
INSERT INTO sys_user_role (user_id, role_id) VALUES (120, 110);
INSERT INTO sys_user_role (user_id, role_id) VALUES (121, 110);
INSERT INTO sys_user_role (user_id, role_id) VALUES (122, 109);
INSERT INTO sys_user_role (user_id, role_id) VALUES (125, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (126, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (127, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (128, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (129, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (130, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (131, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (132, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (133, 111);
INSERT INTO sys_user_role (user_id, role_id) VALUES (139, 100);
INSERT INTO sys_user_role (user_id, role_id) VALUES (140, 107);


-- ----------------------------
-- 7、角色和菜单关联表  角色1-N菜单
-- ----------------------------
drop table if exists sys_role_menu;
create table sys_role_menu (
                               role_id   bigint(20) not null comment '角色ID',
                               menu_id   bigint(20) not null comment '菜单ID',
                               primary key(role_id, menu_id)
) engine=innodb comment = '角色和菜单关联表';

-- ----------------------------
-- 初始化-角色和菜单关联表数据
-- ----------------------------
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (2, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (100, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (101, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (102, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (103, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (104, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (105, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 120);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 500);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 501);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1600);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1603);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1604);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 1605);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2081);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2082);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2083);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2084);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2085);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2086);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2087);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2113);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2114);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2115);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2116);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2117);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2231);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2232);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2234);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2235);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2247);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2251);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (106, 2254);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (107, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2233);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (109, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (110, 2253);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 118);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 1601);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 1602);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2000);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2001);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2002);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2003);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2004);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2005);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2006);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2007);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2008);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2009);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2010);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2011);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2012);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2013);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2014);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2015);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2016);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2017);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2018);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2019);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2020);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2021);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2022);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2023);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2024);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2025);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2026);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2027);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2028);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2029);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2030);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2031);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2032);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2033);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2034);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2035);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2036);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2037);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2038);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2039);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2040);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2041);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2042);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2043);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2044);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2045);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2046);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2047);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2048);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2049);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2050);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2051);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2052);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2053);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2054);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2055);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2056);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2057);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2058);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2059);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2060);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2061);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2062);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2063);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2064);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2065);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2066);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2067);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2068);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2069);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2070);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2071);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2072);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2073);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2074);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2075);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2076);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2077);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2078);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2079);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2080);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2088);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2089);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2090);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2091);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2092);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2093);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2094);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2095);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2096);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2097);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2098);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2099);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2154);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2191);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2192);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2193);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2194);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2195);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2196);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2197);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2198);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2199);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2200);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2201);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2202);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2203);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2204);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2205);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2206);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2207);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2208);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2209);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2210);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2211);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2212);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2213);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2214);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2215);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2216);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2217);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2218);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2219);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2220);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2221);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2222);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2223);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2224);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2225);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2226);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2227);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2228);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2230);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2246);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2248);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2249);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2250);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2252);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (111, 2253);

-- ----------------------------
-- 8、角色和部门关联表  角色1-N部门
-- ----------------------------
drop table if exists sys_role_dept;
create table sys_role_dept (
                               role_id   bigint(20) not null comment '角色ID',
                               dept_id   bigint(20) not null comment '部门ID',
                               primary key(role_id, dept_id)
) engine=innodb comment = '角色和部门关联表';

-- ----------------------------
-- 9、用户与岗位关联表  用户1-N岗位
-- ----------------------------
drop table if exists sys_user_post;
create table sys_user_post
(
    user_id   bigint(20) not null comment '用户ID',
    post_id   bigint(20) not null comment '岗位ID',
    primary key (user_id, post_id)
) engine=innodb comment = '用户与岗位关联表';

-- ----------------------------
-- 初始化-用户与岗位关联表数据
-- ----------------------------
INSERT INTO sys_user_post (user_id, post_id) VALUES (1, 1);
INSERT INTO sys_user_post (user_id, post_id) VALUES (111, 1);
INSERT INTO sys_user_post (user_id, post_id) VALUES (112, 1);
INSERT INTO sys_user_post (user_id, post_id) VALUES (114, 1);
INSERT INTO sys_user_post (user_id, post_id) VALUES (115, 1);
INSERT INTO sys_user_post (user_id, post_id) VALUES (132, 4);
INSERT INTO sys_user_post (user_id, post_id) VALUES (133, 4);
INSERT INTO sys_user_post (user_id, post_id) VALUES (140, 1);


-- ----------------------------
-- 10、操作日志记录
-- ----------------------------
drop table if exists sys_oper_log;
create table sys_oper_log (
                              oper_id           bigint(20)      not null auto_increment    comment '日志主键',
                              title             varchar(100)     default ''                 comment '模块标题',
                              business_type     int(2)          default 0                  comment '业务类型（0其它 1新增 2修改 3删除）',
                              method            varchar(100)    default ''                 comment '方法名称',
                              request_method    varchar(10)     default ''                 comment '请求方式',
                              operator_type     int(1)          default 0                  comment '操作类别（0其它 1后台用户 2手机端用户）',
                              oper_name         varchar(100)     default ''                 comment '操作人员',
                              dept_name         varchar(100)     default ''                 comment '部门名称',
                              oper_url          varchar(255)    default ''                 comment '请求URL',
                              oper_ip           varchar(128)    default ''                 comment '主机地址',
                              oper_location     varchar(255)    default ''                 comment '操作地点',
                              oper_param        varchar(2000)   default ''                 comment '请求参数',
                              json_result       varchar(2000)   default ''                 comment '返回参数',
                              status            int(1)          default 0                  comment '操作状态（0正常 1异常）',
                              error_msg         varchar(2000)   default ''                 comment '错误消息',
                              oper_time         datetime                                   comment '操作时间',
                              primary key (oper_id)
) engine=innodb auto_increment=100 comment = '操作日志记录';


-- ----------------------------
-- 11、字典类型表
-- ----------------------------
drop table if exists sys_dict_type;
create table sys_dict_type
(
    dict_id          bigint(20)      not null auto_increment    comment '字典主键',
    dict_name        varchar(100)    default ''                 comment '字典名称',
    dict_type        varchar(100)    default ''                 comment '字典类型',
    status           char(1)         default '0'                comment '状态（0正常 1停用）',
    create_by        varchar(64)     default ''                 comment '创建者',
    create_time      datetime                                   comment '创建时间',
    update_by        varchar(64)     default ''                 comment '更新者',
    update_time      datetime                                   comment '更新时间',
    remark           varchar(500)    default null               comment '备注',
    primary key (dict_id),
    unique (dict_type)
) engine=innodb auto_increment=100 comment = '字典类型表';

INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2021-12-31 17:33:05', '', null, '用户性别列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2021-12-31 17:33:05', '', null, '菜单状态列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2021-12-31 17:33:06', '', null, '系统开关列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2021-12-31 17:33:06', '', null, '系统是否列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2021-12-31 17:33:06', '', null, '通知类型列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2021-12-31 17:33:06', '', null, '通知状态列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2021-12-31 17:33:06', '', null, '操作类型列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2021-12-31 17:33:06', '', null, '登录状态列表');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (100, '菜单导航类型', 'sys_menu_nav_type', '0', 'admin', '2022-01-12 22:24:37', 'admin', '2022-01-12 22:24:45', '菜单导航类型');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (101, '企业排放类型', 'biz_company_emission_type', '0', 'admin', '2022-01-13 11:58:59', 'admin', '2022-01-13 11:58:59', '企业排放类型');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (102, '设施类别', 'biz_company_facility_type', '0', 'admin', '2022-01-16 16:24:19', 'admin', '2022-01-16 16:24:39', '设施类别');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (103, '项目类别', 'biz_company_project_type', '0', 'admin', '2022-01-16 19:40:09', 'admin', '2022-01-16 19:40:09', '项目类别');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (104, '环保验收结果', 'biz_company_hp_acceptance_result', '0', 'admin', '2022-01-16 19:43:44', 'admin', '2022-01-16 19:43:44', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (105, '用水来源', 'biz_company_water_source', '0', 'admin', '2022-01-17 13:03:33', 'admin', '2022-01-17 13:03:33', '用水来源');
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (106, '数据来源', 'biz_company_data_source', '0', 'admin', '2022-01-19 16:39:46', 'admin', '2022-01-19 16:39:46', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (107, '管网档案-管网类型', 'biz_smart_drain_pipe_type', '0', 'admin', '2022-01-20 14:23:44', 'admin', '2022-01-20 15:08:51', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (108, '入河排口档案-排口类型', 'biz_smart_drain_drain_type', '0', 'admin', '2022-01-20 14:56:42', 'admin', '2022-01-20 15:09:09', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (109, '入河排口档案-排放方式', 'biz_smart_drain_drain_emission_type', '0', 'admin', '2022-01-20 14:57:26', 'admin', '2022-01-20 15:09:13', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (110, '入河排口档案-入河方式', 'biz_smart_drain_into_river_type', '0', 'admin', '2022-01-20 15:07:53', 'admin', '2022-01-20 15:09:17', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (111, '入河排口档案-监控状态', 'biz_smart_drain_monitor_type', '0', 'admin', '2022-01-20 15:08:15', 'admin', '2022-01-20 15:09:21', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (112, '雨污井档案-窨井类别', 'biz_smart_drain_well_type', '0', 'admin', '2022-01-20 20:43:57', 'admin', '2022-01-20 20:43:57', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (113, '泵站档案-泵站类别', 'biz_smart_drain_pump_station_type', '0', 'admin', '2022-01-20 20:46:41', 'admin', '2022-01-20 20:46:41', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (114, '雨水管网监控-设备类型', 'biz_smart_drain_monitor_drain_device_type', '0', 'admin', '2022-01-20 22:01:53', 'admin', '2022-01-20 22:01:53', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (115, '角色类型', 'sys_role_type', '0', 'admin', '2022-01-25 10:20:17', 'admin', '2022-01-25 10:20:17', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (116, '巡检管理-巡检计划-巡检频率', 'biz_patrol_center_patrol_rate', '0', 'admin', '2022-02-07 20:19:05', 'admin', '2022-02-07 20:19:05', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (117, '巡检管理-巡检计划-巡检类型', 'biz_patrol_center_patrol_type', '0', 'admin', '2022-02-07 20:42:41', 'admin', '2022-02-07 20:42:41', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (118, '巡检管理-巡检任务-异常申报', 'biz_patrol_center_patrol_task', '0', 'admin', '2022-02-07 22:23:31', 'admin', '2022-02-07 22:40:43', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (119, '巡检管理-巡检任务-巡检状态', 'biz_patrol_center_patrol_status', '0', 'admin', '2022-02-07 22:39:30', 'admin', '2022-02-07 22:40:48', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (120, '巡检管理-巡检任务-任务类型', 'biz_patrol_center_patrol_task_type', '0', 'admin', '2022-02-07 22:47:58', 'admin', '2022-02-07 22:47:58', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (121, '巡检管理-巡检任务-任务情况', 'biz_patrol_center_task_condition', '0', 'admin', '2022-02-07 22:50:52', 'admin', '2022-02-07 23:16:07', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (122, '巡检管理-巡检任务-任务状态', 'biz_patrol_center_task_status', '0', 'admin', '2022-02-07 23:17:19', 'admin', '2022-02-07 23:17:19', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (123, '通用是否', 'common_yes_no', '0', 'admin', '2022-02-10 17:23:03', 'admin', '2022-02-10 17:23:03', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (124, '企业排污信息-监测方式', 'biz_company_emission_monitor_way', '0', 'admin', '2022-02-11 11:28:58', 'admin', '2022-02-11 11:28:58', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (125, '设备-设备关联类型', 'biz_device_relation_type', '0', 'admin', '2022-02-14 10:30:10', 'admin', '2022-02-14 10:30:10', null);
INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES (126, '处置状态', 'flow_handle_state', '0', 'gwh_manager_1', '2022-02-21 09:22:54', 'gwh_manager_1', '2022-02-21 09:22:54', '处置状态列表');

-- ----------------------------
-- 12、字典数据表
-- ----------------------------
drop table if exists sys_dict_data;
create table sys_dict_data
(
    dict_code        bigint(20)      not null auto_increment    comment '字典编码',
    dict_sort        int(4)          default 0                  comment '字典排序',
    dict_label       varchar(100)    default ''                 comment '字典标签',
    dict_value       varchar(100)    default ''                 comment '字典键值',
    dict_type        varchar(100)    default ''                 comment '字典类型',
    css_class        varchar(100)    default null               comment '样式属性（其他样式扩展）',
    list_class       varchar(100)    default null               comment '表格回显样式',
    is_default       char(1)         default 'N'                comment '是否默认（Y是 N否）',
    status           char(1)         default '0'                comment '状态（0正常 1停用）',
    create_by        varchar(64)     default ''                 comment '创建者',
    create_time      datetime                                   comment '创建时间',
    update_by        varchar(64)     default ''                 comment '更新者',
    update_time      datetime                                   comment '更新时间',
    remark           varchar(500)    default null               comment '备注',
    primary key (dict_code)
) engine=innodb auto_increment=100 comment = '字典数据表';

INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2021-12-31 17:33:06', '', null, '性别男');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2021-12-31 17:33:07', '', null, '性别女');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2021-12-31 17:33:07', '', null, '性别未知');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2021-12-31 17:33:07', '', null, '显示菜单');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:07', '', null, '隐藏菜单');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'success', 'Y', '0', 'admin', '2021-12-31 17:33:07', 'admin', '2022-01-12 22:54:30', '正常状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:07', '', null, '停用状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2021-12-31 17:33:07', '', null, '系统默认是');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:08', '', null, '系统默认否');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2021-12-31 17:33:08', '', null, '通知');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2021-12-31 17:33:08', '', null, '公告');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2021-12-31 17:33:08', '', null, '正常状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:08', '', null, '关闭状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (18, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2021-12-31 17:33:08', '', null, '新增操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (19, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2021-12-31 17:33:08', '', null, '修改操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (20, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:08', '', null, '删除操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (21, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '授权操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (22, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '导出操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (23, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '导入操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (24, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '强退操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (25, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '生成操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (26, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '清空操作');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (27, 1, '正常', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '正常状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (28, 2, '停用', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2021-12-31 17:33:09', '', null, '停用状态');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (100, 1, '驾驶舱', '1', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:25:14', 'admin', '2022-02-21 11:35:39', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (101, 2, '环保数字化档案', '2', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:25:25', 'admin', '2022-02-21 11:35:52', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (102, 3, '污染源管控', '3', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:25:40', 'admin', '2022-02-21 11:36:07', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (103, 4, '企业环保码', '4', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:25:50', 'admin', '2022-02-21 11:36:16', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (104, 5, '智慧河道', '5', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:25:59', 'admin', '2022-02-21 11:36:53', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (105, 6, '巡检中心', '6', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:26:07', 'admin', '2022-02-21 11:37:08', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (106, 7, '事件中心', '7', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:26:19', 'admin', '2022-02-21 11:37:18', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (107, 8, '系统管理', '8', 'sys_menu_nav_type', null, 'primary', 'N', '0', 'admin', '2022-01-12 22:26:27', 'admin', '2022-02-21 11:37:27', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (108, 0, '未分配', '0', 'sys_menu_nav_type', null, 'danger', 'N', '0', 'admin', '2022-01-12 22:53:40', 'admin', '2022-01-12 22:53:40', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (109, 0, '废水废气', '1', 'biz_company_emission_type', null, 'default', 'N', '0', 'admin', '2022-01-13 11:59:23', 'admin', '2022-02-10 16:46:19', '废水废气');
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (110, 1, '废水', '2', 'biz_company_emission_type', null, 'default', 'N', '0', 'admin', '2022-01-13 11:59:35', 'admin', '2022-01-13 11:59:35', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (111, 2, '废气', '3', 'biz_company_emission_type', null, 'default', 'N', '0', 'admin', '2022-01-13 11:59:44', 'admin', '2022-01-13 11:59:44', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (112, 0, '废气处理设施', '1', 'biz_company_facility_type', null, 'default', 'N', '0', 'admin', '2022-01-16 16:24:53', 'admin', '2022-01-16 16:25:18', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (113, 0, '废水处理设施', '2', 'biz_company_facility_type', null, 'default', 'N', '0', 'admin', '2022-01-16 16:25:01', 'admin', '2022-01-16 16:25:01', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (114, 0, '新建', '1', 'biz_company_project_type', null, 'default', 'N', '0', 'admin', '2022-01-16 19:40:36', 'admin', '2022-01-16 19:40:36', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (115, 0, '技改', '2', 'biz_company_project_type', null, 'default', 'N', '0', 'admin', '2022-01-16 19:40:43', 'admin', '2022-01-16 19:40:43', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (116, 0, '扩建', '3', 'biz_company_project_type', null, 'default', 'N', '0', 'admin', '2022-01-16 19:40:50', 'admin', '2022-01-16 19:40:50', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (117, 0, '改建', '4', 'biz_company_project_type', null, 'default', 'N', '0', 'admin', '2022-01-16 19:40:56', 'admin', '2022-01-16 19:40:56', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (118, 0, '通过', '1', 'biz_company_hp_acceptance_result', null, 'success', 'N', '0', 'admin', '2022-01-16 19:44:20', 'admin', '2022-01-16 19:44:46', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (119, 0, '未通过', '2', 'biz_company_hp_acceptance_result', null, 'danger', 'N', '0', 'admin', '2022-01-16 19:44:28', 'admin', '2022-01-16 19:44:51', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (120, 0, '自来水', '1', 'biz_company_water_source', null, 'default', 'N', '0', 'admin', '2022-01-17 13:03:44', 'admin', '2022-01-17 13:03:44', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (121, 0, '河道', '2', 'biz_company_water_source', null, 'default', 'N', '0', 'admin', '2022-01-17 13:03:49', 'admin', '2022-01-17 13:03:49', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (122, 0, '手工填报', '1', 'biz_company_data_source', null, 'default', 'N', '0', 'admin', '2022-01-19 16:39:59', 'admin', '2022-01-19 16:39:59', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (123, 0, '设备监测', '2', 'biz_company_data_source', null, 'default', 'N', '0', 'admin', '2022-01-19 16:40:04', 'admin', '2022-01-19 16:40:04', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (124, 0, '雨水管网', '1', 'biz_smart_drain_pipe_type', null, 'default', 'N', '0', 'admin', '2022-01-20 14:24:03', 'admin', '2022-02-11 10:12:57', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (125, 0, '污水管网', '2', 'biz_smart_drain_pipe_type', null, 'default', 'N', '0', 'admin', '2022-01-20 14:24:13', 'admin', '2022-02-11 10:13:07', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (134, 0, '雨水排口', '1', 'biz_smart_drain_drain_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:09:49', 'admin', '2022-01-20 15:09:49', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (135, 0, '污水排口', '2', 'biz_smart_drain_drain_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:09:56', 'admin', '2022-01-20 15:09:56', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (136, 0, '连续', '1', 'biz_smart_drain_drain_emission_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:10:09', 'admin', '2022-01-20 15:10:09', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (137, 0, '间歇', '2', 'biz_smart_drain_drain_emission_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:10:15', 'admin', '2022-01-20 15:10:15', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (138, 0, '明渠', '1', 'biz_smart_drain_into_river_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:10:27', 'admin', '2022-01-20 15:10:27', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (139, 0, '管道', '2', 'biz_smart_drain_into_river_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:10:33', 'admin', '2022-01-20 15:10:33', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (140, 0, '泵站', '3', 'biz_smart_drain_into_river_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:10:41', 'admin', '2022-01-20 15:10:41', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (141, 0, '涵闸', '4', 'biz_smart_drain_into_river_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:10:48', 'admin', '2022-01-20 15:10:48', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (142, 0, '潜设', '5', 'biz_smart_drain_into_river_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:10:58', 'admin', '2022-01-20 15:10:58', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (143, 0, '其他', '6', 'biz_smart_drain_into_river_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:11:05', 'admin', '2022-01-20 15:11:05', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (144, 0, '在线监测', '1', 'biz_smart_drain_monitor_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:11:19', 'admin', '2022-01-20 15:11:19', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (145, 0, '手工监测', '2', 'biz_smart_drain_monitor_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:11:26', 'admin', '2022-01-20 15:11:26', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (146, 0, '无', '3', 'biz_smart_drain_monitor_type', null, 'default', 'N', '0', 'admin', '2022-01-20 15:11:31', 'admin', '2022-01-20 15:11:31', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (147, 0, '雨水井', '1', 'biz_smart_drain_well_type', null, 'default', 'N', '0', 'admin', '2022-01-20 20:44:08', 'admin', '2022-01-20 20:44:08', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (148, 0, '污水井', '2', 'biz_smart_drain_well_type', null, 'default', 'N', '0', 'admin', '2022-01-20 20:44:14', 'admin', '2022-01-20 20:44:14', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (149, 0, '雨水泵站', '1', 'biz_smart_drain_pump_station_type', null, 'default', 'N', '0', 'admin', '2022-01-20 20:54:23', 'admin', '2022-01-20 20:54:23', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (150, 0, '污水泵站', '2', 'biz_smart_drain_pump_station_type', null, 'default', 'N', '0', 'admin', '2022-01-20 20:54:31', 'admin', '2022-01-20 20:54:31', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (151, 0, '液位', '液位', 'biz_smart_drain_monitor_drain_device_type', null, 'default', 'N', '0', 'admin', '2022-01-20 22:11:17', 'admin', '2022-01-20 22:11:17', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (152, 0, '液位+电导率', '液位,电导率', 'biz_smart_drain_monitor_drain_device_type', null, 'default', 'N', '0', 'admin', '2022-01-20 22:11:37', 'admin', '2022-01-20 22:11:37', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (153, 0, '液位+PH', '液位,PH', 'biz_smart_drain_monitor_drain_device_type', null, 'default', 'N', '0', 'admin', '2022-01-20 22:11:57', 'admin', '2022-01-20 22:11:57', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (154, 1, '园区管理员', '1', 'sys_role_type', null, 'default', 'N', '0', 'admin', '2022-01-25 10:22:30', 'admin', '2022-01-25 10:22:30', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (155, 2, '园区普通人员', '2', 'sys_role_type', null, 'default', 'N', '0', 'admin', '2022-01-25 10:22:52', 'admin', '2022-01-25 10:22:52', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (156, 3, '巡检', '3', 'sys_role_type', null, 'default', 'N', '0', 'admin', '2022-01-25 10:22:59', 'admin', '2022-01-25 10:22:59', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (157, 4, '企业', '4', 'sys_role_type', null, 'default', 'N', '0', 'admin', '2022-01-25 10:23:09', 'admin', '2022-01-25 10:23:09', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (158, 0, '管理员', '0', 'sys_role_type', null, 'default', 'N', '0', 'admin', '2022-01-25 10:37:57', 'admin', '2022-01-25 10:37:57', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (159, 5, '通知人员', '5', 'sys_role_type', null, 'default', 'N', '0', 'admin', '2022-01-25 10:38:31', 'admin', '2022-01-25 10:38:58', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (160, 0, '日检', '1', 'biz_patrol_center_patrol_rate', null, 'default', 'N', '0', 'admin', '2022-02-07 20:19:16', 'admin', '2022-02-07 20:19:16', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (161, 0, '周检', '2', 'biz_patrol_center_patrol_rate', null, 'default', 'N', '0', 'admin', '2022-02-07 20:19:23', 'admin', '2022-02-07 20:19:23', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (162, 0, '月检', '3', 'biz_patrol_center_patrol_rate', null, 'default', 'N', '0', 'admin', '2022-02-07 20:19:27', 'admin', '2022-02-07 20:19:27', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (163, 0, '次检', '4', 'biz_patrol_center_patrol_rate', null, 'default', 'N', '0', 'admin', '2022-02-07 20:19:34', 'admin', '2022-02-07 20:19:39', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (164, 0, '环保设施', '1', 'biz_patrol_center_patrol_type', null, 'default', 'N', '0', 'admin', '2022-02-07 20:43:05', 'admin', '2022-02-07 20:43:05', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (165, 0, '排水设施', '2', 'biz_patrol_center_patrol_type', null, 'default', 'N', '0', 'admin', '2022-02-07 20:43:11', 'admin', '2022-02-07 20:43:11', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (166, 0, '监控设备', '3', 'biz_patrol_center_patrol_type', null, 'default', 'N', '0', 'admin', '2022-02-07 20:43:17', 'admin', '2022-02-07 20:43:17', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (167, 0, '是', '1', 'biz_patrol_center_patrol_task', null, 'default', 'N', '0', 'admin', '2022-02-07 22:24:41', 'admin', '2022-02-07 22:24:41', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (168, 0, '否', '2', 'biz_patrol_center_patrol_task', null, 'default', 'N', '0', 'admin', '2022-02-07 22:24:50', 'admin', '2022-02-07 22:24:50', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (169, 0, '未巡检', '1', 'biz_patrol_center_patrol_status', null, 'default', 'N', '0', 'admin', '2022-02-07 22:39:44', 'admin', '2022-02-07 22:39:44', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (170, 0, '巡检中', '2', 'biz_patrol_center_patrol_status', null, 'default', 'N', '0', 'admin', '2022-02-07 22:39:49', 'admin', '2022-02-07 22:39:49', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (171, 0, '已巡检', '3', 'biz_patrol_center_patrol_status', null, 'default', 'N', '0', 'admin', '2022-02-07 22:39:55', 'admin', '2022-02-07 22:39:55', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (172, 0, '已过期', '4', 'biz_patrol_center_patrol_status', null, 'default', 'N', '0', 'admin', '2022-02-07 22:40:01', 'admin', '2022-02-07 22:40:01', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (173, 0, '超期未完成', '5', 'biz_patrol_center_patrol_status', null, 'default', 'N', '0', 'admin', '2022-02-07 22:40:07', 'admin', '2022-02-07 22:40:07', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (174, 0, '已停检', '6', 'biz_patrol_center_patrol_status', null, 'default', 'N', '0', 'admin', '2022-02-07 22:40:13', 'admin', '2022-02-07 22:40:13', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (175, 0, '排班计划', '1', 'biz_patrol_center_patrol_task_type', null, 'default', 'N', '0', 'admin', '2022-02-07 22:48:05', 'admin', '2022-02-07 22:48:05', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (176, 0, '临时计划', '2', 'biz_patrol_center_patrol_task_type', null, 'default', 'N', '0', 'admin', '2022-02-07 22:48:10', 'admin', '2022-02-07 22:48:10', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (177, 0, '正常', '1', 'biz_patrol_center_task_condition', null, 'default', 'N', '0', 'admin', '2022-02-07 22:51:01', 'admin', '2022-02-07 23:16:18', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (178, 0, '异常', '2', 'biz_patrol_center_task_condition', null, 'default', 'N', '0', 'admin', '2022-02-07 22:51:09', 'admin', '2022-02-07 23:16:24', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (180, 0, '正常', '1', 'biz_patrol_center_task_status', null, 'default', 'N', '0', 'admin', '2022-02-07 23:17:33', 'admin', '2022-02-07 23:17:33', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (181, 0, '暂停', '2', 'biz_patrol_center_task_status', null, 'default', 'N', '0', 'admin', '2022-02-07 23:17:40', 'admin', '2022-02-07 23:17:40', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (182, 0, '是', '1', 'common_yes_no', null, 'default', 'N', '0', 'admin', '2022-02-10 17:23:16', 'admin', '2022-02-10 17:23:16', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (183, 0, '否', '0', 'common_yes_no', null, 'default', 'N', '0', 'admin', '2022-02-10 17:23:21', 'admin', '2022-02-10 17:23:21', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (184, 1, '手工', '1', 'biz_company_emission_monitor_way', null, 'default', 'N', '0', 'admin', '2022-02-11 11:29:15', 'admin', '2022-02-11 11:29:19', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (185, 2, '在线', '2', 'biz_company_emission_monitor_way', null, 'default', 'N', '0', 'admin', '2022-02-11 11:29:26', 'admin', '2022-02-11 11:29:26', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (186, 1, '企业', '1', 'biz_device_relation_type', null, 'default', 'N', '0', 'admin', '2022-02-14 10:30:21', 'admin', '2022-02-14 10:30:21', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (187, 2, '管网档案', '2', 'biz_device_relation_type', null, 'default', 'N', '0', 'admin', '2022-02-14 10:30:30', 'admin', '2022-02-14 10:30:30', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (188, 3, '入河排口档案', '3', 'biz_device_relation_type', null, 'default', 'N', '0', 'admin', '2022-02-14 10:36:56', 'admin', '2022-02-14 10:36:56', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (189, 4, '雨污井档案', '4', 'biz_device_relation_type', null, 'default', 'N', '0', 'admin', '2022-02-14 10:37:10', 'admin', '2022-02-14 10:37:10', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (190, 5, '泵站档案', '5', 'biz_device_relation_type', null, 'default', 'N', '0', 'admin', '2022-02-14 10:37:19', 'admin', '2022-02-14 10:37:19', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (191, 1, '待处置', '1', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:23:57', 'gwh_manager_1', '2022-02-21 09:23:57', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (192, 2, '已指派', '2', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:24:11', 'gwh_manager_1', '2022-02-21 09:24:11', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (193, 3, '已分配', '3', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:24:24', 'gwh_manager_1', '2022-02-21 09:24:24', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (194, 4, '处置中', '4', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:24:41', 'gwh_manager_1', '2022-02-21 09:24:41', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (195, 5, '已提交', '5', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:24:50', 'gwh_manager_1', '2022-02-21 09:24:50', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (196, 6, '已通知', '6', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:25:09', 'gwh_manager_1', '2022-02-21 09:25:09', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (197, 7, '已安排', '9', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:25:28', 'gwh_manager_1', '2022-02-21 09:25:28', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (198, 8, '已处置', '7', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:25:42', 'gwh_manager_1', '2022-02-21 09:25:42', null);
INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, update_by, update_time, remark) VALUES (199, 9, '误报', '8', 'flow_handle_state', null, 'default', 'N', '0', 'gwh_manager_1', '2022-02-21 09:26:06', 'gwh_manager_1', '2022-02-21 09:26:06', null);

-- ----------------------------
-- 13、参数配置表
-- ----------------------------
drop table if exists sys_config;
create table sys_config (
                            config_id         int(5)          not null auto_increment    comment '参数主键',
                            config_name       varchar(100)    default ''                 comment '参数名称',
                            config_key        varchar(100)    default ''                 comment '参数键名',
                            config_value      varchar(500)    default ''                 comment '参数键值',
                            config_type       char(1)         default 'N'                comment '系统内置（Y是 N否）',
                            create_by         varchar(64)     default ''                 comment '创建者',
                            create_time       datetime                                   comment '创建时间',
                            update_by         varchar(64)     default ''                 comment '更新者',
                            update_time       datetime                                   comment '更新时间',
                            remark            varchar(500)    default null               comment '备注',
                            primary key (config_id)
) engine=innodb auto_increment=100 comment = '参数配置表';

INSERT INTO sys_config (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time, remark) VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2021-12-31 17:33:10', '', null, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO sys_config (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time, remark) VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2021-12-31 17:33:10', '', null, '初始化密码 123456');
INSERT INTO sys_config (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time, remark) VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2021-12-31 17:33:10', '', null, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO sys_config (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time, remark) VALUES (4, '账号自助-验证码开关', 'sys.account.captchaOnOff', 'true', 'Y', 'admin', '2021-12-31 17:33:10', '', null, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO sys_config (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time, remark) VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2021-12-31 17:33:10', '', null, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO sys_config (config_id, config_name, config_key, config_value, config_type, create_by, create_time, update_by, update_time, remark) VALUES (11, 'OSS预览列表资源开关', 'sys.oss.previewListResource', 'true', 'Y', 'admin', '2021-12-31 17:33:10', '', null, 'true:开启, false:关闭');

-- ----------------------------
-- 14、系统访问记录
-- ----------------------------
drop table if exists sys_logininfor;
create table sys_logininfor (
                                info_id        bigint(20)     not null auto_increment   comment '访问ID',
                                user_name      varchar(100)    default ''                comment '用户账号',
                                ipaddr         varchar(128)   default ''                comment '登录IP地址',
                                login_location varchar(255)   default ''                comment '登录地点',
                                browser        varchar(100)    default ''                comment '浏览器类型',
                                os             varchar(100)    default ''                comment '操作系统',
                                status         char(1)        default '0'               comment '登录状态（0成功 1失败）',
                                msg            varchar(255)   default ''                comment '提示消息',
                                login_time     datetime                                 comment '访问时间',
                                primary key (info_id)
) engine=innodb auto_increment=100 comment = '系统访问记录';


-- ----------------------------
-- 17、通知公告表
-- ----------------------------
drop table if exists sys_notice;
create table sys_notice (
                            notice_id         int(4)          not null auto_increment    comment '公告ID',
                            notice_title      varchar(100)     not null                   comment '公告标题',
                            notice_type       char(1)         not null                   comment '公告类型（1通知 2公告）',
                            notice_content    longblob        default null               comment '公告内容',
                            status            char(1)         default '0'                comment '公告状态（0正常 1关闭）',
                            create_by         varchar(64)     default ''                 comment '创建者',
                            create_time       datetime                                   comment '创建时间',
                            update_by         varchar(64)     default ''                 comment '更新者',
                            update_time       datetime                                   comment '更新时间',
                            remark            varchar(255)    default null               comment '备注',
                            primary key (notice_id)
) engine=innodb auto_increment=10 comment = '通知公告表';

-- ----------------------------
-- 18、代码生成业务表
-- ----------------------------
drop table if exists gen_table;
create table gen_table (
                           table_id          bigint(20)      not null auto_increment    comment '编号',
                           table_name        varchar(200)    default ''                 comment '表名称',
                           table_comment     varchar(500)    default ''                 comment '表描述',
                           sub_table_name    varchar(64)     default null               comment '关联子表的表名',
                           sub_table_fk_name varchar(64)     default null               comment '子表关联的外键名',
                           class_name        varchar(100)    default ''                 comment '实体类名称',
                           tpl_category      varchar(200)    default 'crud'             comment '使用的模板（crud单表操作 tree树表操作）',
                           package_name      varchar(100)                               comment '生成包路径',
                           module_name       varchar(30)                                comment '生成模块名',
                           business_name     varchar(30)                                comment '生成业务名',
                           function_name     varchar(100)                                comment '生成功能名',
                           function_author   varchar(100)                                comment '生成功能作者',
                           gen_type          char(1)         default '0'                comment '生成代码方式（0zip压缩包 1自定义路径）',
                           gen_path          varchar(200)    default '/'                comment '生成路径（不填默认项目路径）',
                           options           varchar(1000)                              comment '其它生成选项',
                           create_by         varchar(64)     default ''                 comment '创建者',
                           create_time 	    datetime                                   comment '创建时间',
                           update_by         varchar(64)     default ''                 comment '更新者',
                           update_time       datetime                                   comment '更新时间',
                           remark            varchar(500)    default null               comment '备注',
                           primary key (table_id)
) engine=innodb auto_increment=1 comment = '代码生成业务表';


-- ----------------------------
-- 19、代码生成业务表字段
-- ----------------------------
drop table if exists gen_table_column;
create table gen_table_column (
                                  column_id         bigint(20)      not null auto_increment    comment '编号',
                                  table_id          varchar(64)                                comment '归属表编号',
                                  column_name       varchar(200)                               comment '列名称',
                                  column_comment    varchar(500)                               comment '列描述',
                                  column_type       varchar(100)                               comment '列类型',
                                  java_type         varchar(500)                               comment 'JAVA类型',
                                  java_field        varchar(200)                               comment 'JAVA字段名',
                                  is_pk             char(1)                                    comment '是否主键（1是）',
                                  is_increment      char(1)                                    comment '是否自增（1是）',
                                  is_required       char(1)                                    comment '是否必填（1是）',
                                  is_insert         char(1)                                    comment '是否为插入字段（1是）',
                                  is_edit           char(1)                                    comment '是否编辑字段（1是）',
                                  is_list           char(1)                                    comment '是否列表字段（1是）',
                                  is_query          char(1)                                    comment '是否查询字段（1是）',
                                  query_type        varchar(200)    default 'EQ'               comment '查询方式（等于、不等于、大于、小于、范围）',
                                  html_type         varchar(200)                               comment '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
                                  dict_type         varchar(200)    default ''                 comment '字典类型',
                                  sort              int                                        comment '排序',
                                  create_by         varchar(64)     default ''                 comment '创建者',
                                  create_time 	    datetime                                   comment '创建时间',
                                  update_by         varchar(64)     default ''                 comment '更新者',
                                  update_time       datetime                                   comment '更新时间',
                                  primary key (column_id)
) engine=innodb auto_increment=1 comment = '代码生成业务表字段';

-- ----------------------------
-- OSS对象存储表
-- ----------------------------
drop table if exists sys_oss;
create table sys_oss (
                         oss_id          bigint(20)   not null auto_increment    comment '对象存储主键',
                         file_name       varchar(255) not null default ''        comment '文件名',
                         original_name   varchar(255) not null default ''        comment '原名',
                         file_suffix     varchar(10)  not null default ''        comment '文件后缀名',
                         url              varchar(500) not null                   comment 'URL地址',
                         create_time     datetime              default null      comment '创建时间',
                         create_by       varchar(64)           default ''        comment '上传人',
                         update_time     datetime              default null      comment '更新时间',
                         update_by       varchar(64)           default ''        comment '更新人',
                         service         varchar(10)  not null default 'minio'   comment '服务商',
                         primary key (oss_id)
) engine=innodb comment ='OSS对象存储表';

-- ----------------------------
-- OSS对象存储动态配置表
-- ----------------------------
drop table if exists sys_oss_config;
create table sys_oss_config (
                                oss_config_id   bigint(20)   not null auto_increment comment '主建',
                                config_key      varchar(255)  not null default ''     comment '配置key',
                                access_key      varchar(255)            default ''    comment 'accessKey',
                                secret_key      varchar(255)            default ''    comment '秘钥',
                                bucket_name     varchar(255)            default ''    comment '桶名称',
                                prefix           varchar(255)           default ''     comment '前缀',
                                endpoint         varchar(255)           default ''     comment '访问站点',
                                is_https         char(1)                default 'N'    comment '是否https（Y=是,N=否）',
                                region           varchar(255)           default ''     comment '域',
                                status           char(1)                default '1'    comment '状态（0=正常,1=停用）',
                                ext1             varchar(255)           default ''      comment '扩展字段',
                                create_by       varchar(64)             default ''     comment '创建者',
                                create_time     datetime                default null   comment '创建时间',
                                update_by       varchar(64)             default ''      comment '更新者',
                                update_time     datetime                default null    comment '更新时间',
                                remark           varchar(500)           default null    comment '备注',
                                primary key (oss_config_id)
) engine=innodb comment='对象存储配置表';

INSERT INTO sys_oss_config (oss_config_id, config_key, access_key, secret_key, bucket_name, prefix, endpoint, is_https, region, status, ext1, create_by, create_time, update_by, update_time, remark) VALUES (1, 'minio', 'admin', 'xuhao520..', 'admin', '', 'http://123.60.14.93:9000', 'N', '', '0', '', 'admin', '2021-12-31 17:33:12', 'admin', '2022-02-08 19:05:07', null);
INSERT INTO sys_oss_config (oss_config_id, config_key, access_key, secret_key, bucket_name, prefix, endpoint, is_https, region, status, ext1, create_by, create_time, update_by, update_time, remark) VALUES (2, 'qiniu', 'XXXXXXXXXXXXXXX', 'XXXXXXXXXXXXXXX', 'admin', '', 'http://XXX.XXXX.com', 'N', 'z0', '1', '', 'admin', '2021-12-31 17:33:12', 'admin', '2021-12-31 17:33:12', null);
INSERT INTO sys_oss_config (oss_config_id, config_key, access_key, secret_key, bucket_name, prefix, endpoint, is_https, region, status, ext1, create_by, create_time, update_by, update_time, remark) VALUES (3, 'aliyun', 'XXXXXXXXXXXXXXX', 'XXXXXXXXXXXXXXX', 'admin', '', 'http://oss-cn-beijing.aliyuncs.com', 'N', '', '1', '', 'admin', '2021-12-31 17:33:12', 'admin', '2021-12-31 17:33:12', null);
INSERT INTO sys_oss_config (oss_config_id, config_key, access_key, secret_key, bucket_name, prefix, endpoint, is_https, region, status, ext1, create_by, create_time, update_by, update_time, remark) VALUES (4, 'qcloud', 'XXXXXXXXXXXXXXX', 'XXXXXXXXXXXXXXX', 'admin-1250000000', '', 'http://cos.ap-beijing.myqcloud.com', 'N', 'ap-beijing', '1', '', 'admin', '2021-12-31 17:33:12', 'admin', '2021-12-31 17:33:12', null);





CREATE TABLE `xxl_job_info` (
                                `id` int(11) NOT NULL AUTO_INCREMENT,
                                `job_group` int(11) NOT NULL COMMENT '执行器主键ID',
                                `job_desc` varchar(255) NOT NULL,
                                `add_time` datetime DEFAULT NULL,
                                `update_time` datetime DEFAULT NULL,
                                `author` varchar(64) DEFAULT NULL COMMENT '作者',
                                `alarm_email` varchar(255) DEFAULT NULL COMMENT '报警邮件',
                                `schedule_type` varchar(100) NOT NULL DEFAULT 'NONE' COMMENT '调度类型',
                                `schedule_conf` varchar(128) DEFAULT NULL COMMENT '调度配置，值含义取决于调度类型',
                                `misfire_strategy` varchar(100) NOT NULL DEFAULT 'DO_NOTHING' COMMENT '调度过期策略',
                                `executor_route_strategy` varchar(100) DEFAULT NULL COMMENT '执行器路由策略',
                                `executor_handler` varchar(255) DEFAULT NULL COMMENT '执行器任务handler',
                                `executor_param` varchar(512) DEFAULT NULL COMMENT '执行器任务参数',
                                `executor_block_strategy` varchar(100) DEFAULT NULL COMMENT '阻塞处理策略',
                                `executor_timeout` int(11) NOT NULL DEFAULT '0' COMMENT '任务执行超时时间，单位秒',
                                `executor_fail_retry_count` int(11) NOT NULL DEFAULT '0' COMMENT '失败重试次数',
                                `glue_type` varchar(100) NOT NULL COMMENT 'GLUE类型',
                                `glue_source` mediumtext COMMENT 'GLUE源代码',
                                `glue_remark` varchar(128) DEFAULT NULL COMMENT 'GLUE备注',
                                `glue_updatetime` datetime DEFAULT NULL COMMENT 'GLUE更新时间',
                                `child_jobid` varchar(255) DEFAULT NULL COMMENT '子任务ID，多个逗号分隔',
                                `trigger_status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '调度状态：0-停止，1-运行',
                                `trigger_last_time` bigint(13) NOT NULL DEFAULT '0' COMMENT '上次调度时间',
                                `trigger_next_time` bigint(13) NOT NULL DEFAULT '0' COMMENT '下次调度时间',
                                PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `xxl_job_log` (
                               `id` bigint(20) NOT NULL AUTO_INCREMENT,
                               `job_group` int(11) NOT NULL COMMENT '执行器主键ID',
                               `job_id` int(11) NOT NULL COMMENT '任务，主键ID',
                               `executor_address` varchar(255) DEFAULT NULL COMMENT '执行器地址，本次执行的地址',
                               `executor_handler` varchar(255) DEFAULT NULL COMMENT '执行器任务handler',
                               `executor_param` varchar(512) DEFAULT NULL COMMENT '执行器任务参数',
                               `executor_sharding_param` varchar(100) DEFAULT NULL COMMENT '执行器任务分片参数，格式如 1/2',
                               `executor_fail_retry_count` int(11) NOT NULL DEFAULT '0' COMMENT '失败重试次数',
                               `trigger_time` datetime DEFAULT NULL COMMENT '调度-时间',
                               `trigger_code` int(11) NOT NULL COMMENT '调度-结果',
                               `trigger_msg` text COMMENT '调度-日志',
                               `handle_time` datetime DEFAULT NULL COMMENT '执行-时间',
                               `handle_code` int(11) NOT NULL COMMENT '执行-状态',
                               `handle_msg` text COMMENT '执行-日志',
                               `alarm_status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '告警状态：0-默认、1-无需告警、2-告警成功、3-告警失败',
                               PRIMARY KEY (`id`),
                               KEY `I_trigger_time` (`trigger_time`),
                               KEY `I_handle_code` (`handle_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `xxl_job_log_report` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `trigger_day` datetime DEFAULT NULL COMMENT '调度-时间',
                                      `running_count` int(11) NOT NULL DEFAULT '0' COMMENT '运行中-日志数量',
                                      `suc_count` int(11) NOT NULL DEFAULT '0' COMMENT '执行成功-日志数量',
                                      `fail_count` int(11) NOT NULL DEFAULT '0' COMMENT '执行失败-日志数量',
                                      `update_time` datetime DEFAULT NULL,
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `i_trigger_day` (`trigger_day`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `xxl_job_logglue` (
                                   `id` int(11) NOT NULL AUTO_INCREMENT,
                                   `job_id` int(11) NOT NULL COMMENT '任务，主键ID',
                                   `glue_type` varchar(100) DEFAULT NULL COMMENT 'GLUE类型',
                                   `glue_source` mediumtext COMMENT 'GLUE源代码',
                                   `glue_remark` varchar(128) NOT NULL COMMENT 'GLUE备注',
                                   `add_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `xxl_job_registry` (
                                    `id` int(11) NOT NULL AUTO_INCREMENT,
                                    `registry_group` varchar(100) NOT NULL,
                                    `registry_key` varchar(255) NOT NULL,
                                    `registry_value` varchar(255) NOT NULL,
                                    `update_time` datetime DEFAULT NULL,
                                    PRIMARY KEY (`id`),
                                    KEY `i_g_k_v` (`registry_group`,`registry_key`,`registry_value`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `xxl_job_group` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `app_name` varchar(64) NOT NULL COMMENT '执行器AppName',
                                 `title` varchar(12) NOT NULL COMMENT '执行器名称',
                                 `address_type` tinyint(4) NOT NULL DEFAULT '0' COMMENT '执行器地址类型：0=自动注册、1=手动录入',
                                 `address_list` text COMMENT '执行器地址列表，多地址逗号分隔',
                                 `update_time` datetime DEFAULT NULL,
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `xxl_job_user` (
                                `id` int(11) NOT NULL AUTO_INCREMENT,
                                `username` varchar(100) NOT NULL COMMENT '账号',
                                `password` varchar(100) NOT NULL COMMENT '密码',
                                `role` tinyint(4) NOT NULL COMMENT '角色：0-普通用户、1-管理员',
                                `permission` varchar(255) DEFAULT NULL COMMENT '权限：执行器ID列表，多个逗号分割',
                                PRIMARY KEY (`id`),
                                UNIQUE KEY `i_username` (`username`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `xxl_job_lock` (
                                `lock_name` varchar(100) NOT NULL COMMENT '锁名称',
                                PRIMARY KEY (`lock_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `xxl_job_group`(`id`, `app_name`, `title`, `address_type`, `address_list`, `update_time`) VALUES (1, 'xxl-job-executor', '示例执行器', 0, NULL, '2018-11-03 22:21:31' );
INSERT INTO `xxl_job_info`(`id`, `job_group`, `job_desc`, `add_time`, `update_time`, `author`, `alarm_email`, `schedule_type`, `schedule_conf`, `misfire_strategy`, `executor_route_strategy`, `executor_handler`, `executor_param`, `executor_block_strategy`, `executor_timeout`, `executor_fail_retry_count`, `glue_type`, `glue_source`, `glue_remark`, `glue_updatetime`, `child_jobid`) VALUES (1, 1, '测试任务1', '2018-11-03 22:21:31', '2018-11-03 22:21:31', 'XXL', '', 'CRON', '0 0 0 * * ? *', 'DO_NOTHING', 'FIRST', 'demoJobHandler', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2018-11-03 22:21:31', '');
INSERT INTO `xxl_job_user`(`id`, `username`, `password`, `role`, `permission`) VALUES (1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', 1, NULL);
INSERT INTO `xxl_job_lock` ( `lock_name`) VALUES ( 'schedule_lock');

commit;



-- ----------------------------
-- 雨水管网监控默认报警值
-- ----------------------------
insert into sys_config
values (1000, '雨水管网监控默认报警值-液位最大值', 'alarm-setting.rain-pipeline-monitoring.wale.max', '0.7', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1001, '雨水管网监控默认报警值-电导率最大值', 'alarm-setting.rain-pipeline-monitoring.ec.max', '1.56', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1002, '雨水管网监控默认报警值-PH值报警最小值', 'alarm-setting.rain-pipeline-monitoring.ph.min', '6', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1003, '雨水管网监控默认报警值-PH值报警最大值', 'alarm-setting.rain-pipeline-monitoring.ph.max', '6', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
-- ----------------------------
-- 雨排口控制系统默认报警值
-- ----------------------------
insert into sys_config
values (1101, '雨排口控制系统默认报警值-液位最大值', 'alarm-setting.rain-drain-control.wale.max', '0.7', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1102, '雨排口控制系统默认报警值-电导率最大值', 'alarm-setting.rain-drain-control.ec.max', '1.56', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1103, '雨排口控制系统默认报警值-PH值报警最小值', 'alarm-setting.rain-drain-control.ph.min', '6', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1104, '雨排口控制系统默认报警值-PH值报警最大值', 'alarm-setting.rain-drain-control.ph.max', '6', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1105, '雨排口控制系统默认报警值-降雨量最大值', 'alarm-setting.rain-drain-control.raga.max', '0.7', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
-- ----------------------------
-- 污水管网监控默认报警值
-- ----------------------------
insert into sys_config
values (1200, '污水管网监控默认报警值-流量最大值', 'alarm-setting.sewer-pipeline-monitoring.flow.max', '0.7', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
-- ----------------------------
-- 水质监控默认报警值
-- ----------------------------
insert into sys_config
values (1300, '水质监控默认报警值-化学需氧量最大值', 'alarm-setting.water-quality-monitoring.cod.max', '0.7', 'N',
        'admin', '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1301, '水质监控默认报警值-电导率最大值', 'alarm-setting.water-quality-monitoring.ec.max', '1.56', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1302, '水质监控默认报警值-酸碱度最小值', 'alarm-setting.water-quality-monitoring.ph.min', '6', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1303, '水质监控默认报警值-酸碱度最大值', 'alarm-setting.water-quality-monitoring.ph.max', '6', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1304, '水质监控默认报警值-氨氮最大值', 'alarm-setting.water-quality-monitoring.nh3n.max', '0.7', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1305, '水质监控默认报警值-浊度最大值', 'alarm-setting.water-quality-monitoring.turb.max', '1.56', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1306, '水质监控默认报警值-溶解氧最小值', 'alarm-setting.water-quality-monitoring.dio.min', '6', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1307, '水质监控默认报警值-温度最大值', 'alarm-setting.water-quality-monitoring.temp.max', '0.7', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');


## 废水标排口设备传感器默认报警值
insert into sys_config
values (1600, '废水标排口设备默认报警值-流量最大值', 'alarm-setting.fsbpk.flow.max', '1000', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1601, '废水标排口设备默认报警值-PH值最小值', 'alarm-setting.fsbpk.ph.min', '1000', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1602, '废水标排口设备默认报警值-PH值最大值', 'alarm-setting.fsbpk.ph.max', '1000', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1603, '废水标排口设备默认报警值-化学需氧量最大值', 'alarm-setting.fsbpk.cod.max', '1000', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1604, '废水标排口设备默认报警值-氨氮最大值', 'alarm-setting.fsbpk.nh3n.max', '1000', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1605, '废水标排口设备默认报警值-总磷最大值', 'alarm-setting.fsbpk.total_phosphor.max', '1000', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (1606, '废水标排口设备默认报警值-总氮最大值', 'alarm-setting.fsbpk.total_nitrogen.max', '1000', 'N', 'admin',
        '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '无');

-- ----------------------------
-- 企业二维码地址
-- ----------------------------
insert into sys_config
values (2000, '企业二维码地址', 'company.qrcode.url', 'https://www.baidu.com/', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无');

-- ----------------------------
-- 企业水平衡比合理范围默认值
-- ----------------------------
insert into sys_config
values (2100, '企业水平衡比合理范围默认值-最小值', 'company.water-balance.min', '1', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无');
insert into sys_config
values (2101, '企业水平衡比合理范围默认值-最大值', 'company.water-balance.max', '1', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无');

-- ----------------------------
-- 巡检点位距离限制
-- ----------------------------
insert into sys_config
values (3000, '巡检点位距离限制', 'patrol.point.distance', '20', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '单位/m');

-- ----------------------------
-- 工作流配置
-- ----------------------------
insert into sys_config
values (4000, '问题上报异常频发点位默认值', 'problem-report.count.value', '10', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (4100, '设备告警异常频发点位默认值', 'alarm.count.value', '10', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (4101, '设备告警正常间隔时间', 'alarm.normal-interval.value', '120', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '分钟');



# -- ----------------------------
# -- 雨污水预警规则配置
# -- ----------------------------
insert into sys_config
values (5000, '天气规则-天气设备序列号', 'alarm-setting.weather-rule.device-serial', 'Y121325', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5001, '天气规则-降雨量限值', 'alarm-setting.weather-rule.raga-limit', '100', 'N', 'admin', '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (5100, '雨水预警规则-雨天水位电导率-连续时间', 'alarm-setting.water-rule.rain-wale-ec.duration', '30', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5101, '雨水预警规则-雨天水位电导率-液位限值', 'alarm-setting.water-rule.rain-wale-ec.wale-limit', '10', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5102, '雨水预警规则-雨天水位电导率-电导率限值', 'alarm-setting.water-rule.rain-wale-ec.ec-limit', '10', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (5110, '雨水预警规则-晴天水位电导率-连续时间', 'alarm-setting.water-rule.sunny-wale-ec.duration', '30', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5111, '雨水预警规则-晴天水位电导率-液位限值', 'alarm-setting.water-rule.sunny-wale-ec.wale-limit', '10', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5112, '雨水预警规则-晴天水位电导率-电导率限值', 'alarm-setting.water-rule.sunny-wale-ec.ec-limit', '10', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (5120, '雨水预警规则-晴天净水水位电导率连续时间', 'alarm-setting.water-rule.sunny-clean-wale-ec.duration', '30', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '分钟-整数');
insert into sys_config
values (5121, '雨水预警规则-晴天净水水位电导率液位限值', 'alarm-setting.water-rule.sunny-clean-wale-ec.wale-limit', '10000', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无-小数');
insert into sys_config
values (5122, '雨水预警规则-晴天净水水位电导率电导率限值', 'alarm-setting.water-rule.sunny-clean-wale-ec.ec-limit', '10000', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无-小数');

insert into sys_config
values (5200, '雨水预警规则-雨天水位酸碱度-连续时间', 'alarm-setting.water-rule.rain-wale-ph.duration', '30', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5201, '雨水预警规则-雨天水位酸碱度-液位限值', 'alarm-setting.water-rule.rain-wale-ph.wale-limit', '10', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5202, '雨水预警规则-雨天水位酸碱度-酸碱度限值最小值', 'alarm-setting.water-rule.rain-wale-ph.ph-limit.min', '6', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5203, '雨水预警规则-雨天水位酸碱度-酸碱度限值最大值', 'alarm-setting.water-rule.rain-wale-ph.ph-limit.max', '9', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (5210, '雨水预警规则-晴天水位酸碱度-连续时间', 'alarm-setting.water-rule.sunny-wale-ph.duration', '30', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5211, '雨水预警规则-晴天水位酸碱度-液位限值', 'alarm-setting.water-rule.sunny-wale-ph.wale-limit', '10', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5212, '雨水预警规则-晴天水位酸碱度-酸碱度限值最小值', 'alarm-setting.water-rule.sunny-wale-ph.ph-limit.min', '6', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5213, '雨水预警规则-晴天水位酸碱度-酸碱度限值最大值', 'alarm-setting.water-rule.sunny-wale-ph.ph-limit.max', '9', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (5220, '雨水预警规则-晴天净水水位酸碱度连续时间', 'alarm-setting.water-rule.sunny-clean-wale-ph.duration',
        '30', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5221, '雨水预警规则-晴天净水水位酸碱度液位限值', 'alarm-setting.water-rule.sunny-clean-wale-ph.wale-limit',
        '10000', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5222, '雨水预警规则-晴天净水水位酸碱度酸碱度限值最小值', 'alarm-setting.water-rule.sunny-clean-wale-ph.ph-limit.min',
        '1', 'N', 'admin', '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5223, '雨水预警规则-晴天净水水位酸碱度酸碱度限值最大值', 'alarm-setting.water-rule.sunny-clean-wale-ph.ph-limit.max',
        '10000', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (5300, '雨水预警规则-晴天水位连续时间', 'alarm-setting.water-rule.water.duration',
        '30', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5301, '雨水预警规则-晴天水位液位限值', 'alarm-setting.water-rule.water.wale-limit',
        '10000', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (6000, '污水预警规则-污水基础流量判断最近晴天天数', 'alarm-setting.sewage-rule.base-flow-sunny-day', '10', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (6001, '污水预警规则-默认基础流量', 'alarm-setting.sewage-rule.default-base-flow', '0', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (6002, '污水预警规则-报警值', 'alarm-setting.sewage-rule.alarm-value', '1.6', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '');


-- ----------------------------
-- 智慧排水-管网档案
-- ----------------------------
drop table if exists drain_pipe_network_archives;
create table drain_pipe_network_archives
(
    id                         bigint(20)     not null auto_increment comment '主建',
    pipe_serial                varchar(100)   NULL comment '管段id',
    pipe_name                  varchar(100)   NULL comment '管段编号',
    pipe_type                  int(2)         NULL comment '管网类型:1.雨水管网,2.污水管网',
    pipe_diameter              decimal(9, 2)  NULL comment '管径（DN ）',
    pipe_length                decimal(9, 2)  NULL comment '管段长度（m）',
    pipe_Material              varchar(100)    NULL comment '管材',
    elevation                  varchar(255)   NULL comment '标高（m）',
    monitoring_points_number   int(2)         NULL comment '监测点位数量',
    protect_count              int(2)         NULL comment '维护次数',
    event_count                int(2)         NULL comment '事件数量',
    cctv_detection_information varchar(255)   NULL comment 'CCTV检测信息',
    lon                        decimal(10, 6) NULL comment '经度',
    lat                        decimal(10, 6) NULL comment '纬度',
    lon_end                    decimal(10, 6) NULL comment '末端经度',
    lat_end                    decimal(10, 6) NULL comment '末端纬度',
    location_name              varchar(100)    NULL comment '位置名称',
    create_time                datetime       NULL DEFAULT NULL COMMENT '创建时间',
    create_by                  varchar(64)    NULL DEFAULT NULL COMMENT '创建人',
    update_time                datetime       NULL DEFAULT NULL COMMENT '更新时间',
    update_by                  varchar(64)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag                   int(2)         NULL DEFAULT 0 COMMENT '删除标志',
    primary key (id)
) engine = innodb comment ='智慧排水-管网档案';

-- ----------------------------
-- 智慧排水-入河排口档案
-- ----------------------------
drop table if exists drain_into_river_archives;
create table drain_into_river_archives
(
    id                  bigint(20)     not null auto_increment comment '主建',
    drain_serial        varchar(100)   NULL comment '排口编号',
    drain_name          varchar(100)   NULL comment '排口名称',
    drain_company       varchar(100)    NULL comment '排放企业',
    drain_company_id    bigint(20)     NULL comment '排放企业id',
    drain_type          int(2)         NULL comment '排口类型:1.雨水排口,2.污水排口',
    drain_location      varchar(100)    NULL comment '排口位置',
    drain_river_name    varchar(100)    NULL comment '排入水体名称',
    drain_emission_type int(2)         NULL comment '排放方式',
    river_length        varchar(100)   NULL comment '河道河长',
    river_manager_phone varchar(100)   NULL comment '河长联系方式',
    into_river_type     int(2)         NULL comment '入河方式',
    drain_photo         varchar(255)   NULL comment '排口照片',
    monitor_type        int(2)         NULL comment '监控状态',
    lon                 decimal(10, 6) NULL comment '经度',
    lat                 decimal(10, 6) NULL comment '纬度',
    create_time         datetime       NULL DEFAULT NULL COMMENT '创建时间',
    create_by           varchar(64)    NULL DEFAULT NULL COMMENT '创建人',
    update_time         datetime       NULL DEFAULT NULL COMMENT '更新时间',
    update_by           varchar(64)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag            int(2)         NULL DEFAULT 0 COMMENT '删除标志',
    primary key (id)
) engine = innodb comment ='智慧排水-入河排口档案';



-- ----------------------------
-- 智慧排水-雨污井档案
-- ----------------------------
drop table if exists drain_rain_sewage_well_archives;
create table drain_rain_sewage_well_archives
(
    id            bigint(20)     not null auto_increment comment '主建',
    well_serial   varchar(100)   NULL comment '窨井ID',
    well_name     varchar(100)   NULL comment '窨井名称',
    well_type     int(2)         NULL comment '窨井类别',
    well_material varchar(100)   NULL comment '窨井材质',
    lon           decimal(10, 6) NULL comment '经度',
    lat           decimal(10, 6) NULL comment '纬度',
    location_name varchar(100)    NULL comment '位置名称',
    create_time   datetime       NULL DEFAULT NULL COMMENT '创建时间',
    create_by     varchar(64)    NULL DEFAULT NULL COMMENT '创建人',
    update_time   datetime       NULL DEFAULT NULL COMMENT '更新时间',
    update_by     varchar(64)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag      int(2)         NULL DEFAULT 0 COMMENT '删除标志',
    primary key (id)
) engine = innodb comment ='智慧排水-雨污井档案';

-- ----------------------------
-- 智慧排水-泵站档案
-- ----------------------------
drop table if exists drain_pump_station_archives;
create table drain_pump_station_archives
(
    id                  bigint(20)     not null auto_increment comment '主建',
    pump_station_serial varchar(100)   NULL comment '泵站编号',
    pump_station_name   varchar(100)   NULL comment '泵站名称',
    pump_station_type   int(2)         NULL comment '泵站类别',
    water_pump_count    int(2)         NULL comment '水泵数量',
    water_pump_type     varchar(100)   NULL comment '水泵型号',
    lon                 decimal(10, 6) NULL comment '经度',
    lat                 decimal(10, 6) NULL comment '纬度',
    location_name       varchar(100)    NULL comment '位置名称',
    create_time         datetime       NULL DEFAULT NULL COMMENT '创建时间',
    create_by           varchar(64)    NULL DEFAULT NULL COMMENT '创建人',
    update_time         datetime       NULL DEFAULT NULL COMMENT '更新时间',
    update_by           varchar(64)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag            int(2)         NULL DEFAULT 0 COMMENT '删除标志',
    primary key (id)
) engine = innodb comment ='智慧排水-泵站档案';


-- ----------------------------
-- 智慧排水-传感器表==>排水设施智慧化感知
-- ----------------------------
drop table if exists drain_sensor;
create table drain_sensor
(
    id                       bigint(20)    not null auto_increment comment '主建',
    device_id                bigint(20)    NULL comment '设备id',
    device_name              varchar(100)  NULL comment '设备名称',
    sensor_name              varchar(100)  NULL comment '传感器名称',
    sensor_code              varchar(100)  NULL comment '传感器编码',
    sensor_latest_value      decimal(9, 2) NULL comment '传感器最新值',
    sensor_warning_min_value decimal(9, 2) NULL comment '传感器预警值最小值',
    sensor_warning_max_value decimal(9, 2) NULL comment '传感器预警值最大值',
    sensor_unit              varchar(100)  NULL comment '传感器单位',
    create_time              datetime      NULL DEFAULT NULL COMMENT '创建时间',
    create_by                varchar(64)   NULL DEFAULT NULL COMMENT '创建人',
    update_time              datetime      NULL DEFAULT NULL COMMENT '更新时间',
    update_by                varchar(64)   NULL DEFAULT NULL COMMENT '更新人',
    del_flag                 int(2)        NULL DEFAULT 0 COMMENT '删除标志',
    primary key (id)
) engine = innodb comment ='智慧排水-传感器表-排水设施智慧化感知抽象';


-- ----------------------------
-- 智慧排水-设备表==>排水设施智慧化感知
-- ----------------------------
drop table if exists drain_device;
create table drain_device
(
    id               bigint auto_increment comment '主建'
        primary key,
    device_name      varchar(200)     null comment '设备名称',
    device_serial    varchar(200)     null comment '设备编号',
    camera_serial    varchar(500)     null comment '摄像头编号',
    device_type      int(2)           null comment '设备类型',
    sensor_names     varchar(2000)    null comment '传感器名称(多个以,隔开)',
    relation_type    int(2)           null comment '关联类型',
    relation_id      bigint           null comment '关联ID',
    relation_name    varchar(2000)      null comment '关联目标名称(多个以,隔开)',
    valve_status     int(2)           null comment '阀门状态 0:开 1：关-入河排口时用',
    lon              decimal(10, 6)   null comment '经度',
    lat              decimal(10, 6)   null comment '纬度',
    location_name    varchar(100)      null comment '位置名称',
    device_status    int(2) default 0 null comment '设备状态:1.离线,2.正常,3.报警,4.故障',
    data_report_time datetime         null comment '数据上报时间',
    active_time      datetime         null comment '最后连接时间',
    create_time      datetime         null comment '创建时间',
    create_by        varchar(64)      null comment '创建人',
    update_time      datetime         null comment '更新时间-更新传感器数据时候要更新一下',
    update_by        varchar(64)      null comment '更新人',
    del_flag         int(2) default 0 null comment '删除标志'
)
    comment '智慧排水-设备表-排水设施智慧化感知抽象' charset = utf8;

-- 设备关联表
drop table if exists drain_device_relation;
create table drain_device_relation
(
    id            bigint(20)   not null auto_increment comment '主建',
    relation_type int(2)       NULL comment '关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案',
    device_id     bigint(20)   NULL comment '设备id',
    device_type   int(2)       NULL comment '设备类型',
    target_id     bigint(20)   NULL comment '关联目标id',
    target_no     varchar(200) NULL comment '关联目标编号',
    target_name   varchar(200) NULL comment '关联目标名称',
    create_time   datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by     varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time   datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by     varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag      int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    primary key (id)
) engine = innodb comment ='智慧排水-设备关联表';



-- 企业信息
-- 企业表
DROP TABLE if EXISTS company;
CREATE TABLE company
(
    id                  bigint(20)    NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_name        varchar(100)   NOT NULL DEFAULT '' COMMENT '企业名称',
    company_credit_code varchar(100)   NOT NULL DEFAULT '' COMMENT '信用代码',
    industry_type       varchar(255)  NULL COMMENT '行业类型',
    emission_type       int(2)        NULL COMMENT '排放类型:1.废水废气,2.废水,3.废气',
    company_area        varchar(100)  NULL COMMENT '厂区面积(单位m2)',
    dept_id             bigint(20)    NULL COMMENT '所属部门id',
    dept_name           varchar(100)   NULL COMMENT '所属部门',
    manage_user_id      bigint(20)    NULL COMMENT '管理人员id',
    manage_user_name    varchar(100)   NULL COMMENT '管理人员',
    legal_person        varchar(100)   NULL COMMENT '法人',
    registered_capital  varchar(100)   NULL COMMENT '注册资本',
    company_phone       varchar(100)   NULL COMMENT '联系方式',
    company_img         varchar(2000) NULL COMMENT '图片',
    company_longitude   varchar(100)   NULL COMMENT '经度',
    company_latitude    varchar(100)   NULL COMMENT '纬度',
    company_position    varchar(255)  NOT NULL DEFAULT '' COMMENT '企业位置',
    company_address     varchar(255)  NOT NULL DEFAULT '' COMMENT '通讯地址',
    create_time         datetime      NULL     DEFAULT NULL COMMENT '创建时间',
    create_by           varchar(64)   NULL     DEFAULT NULL COMMENT '创建人',
    update_time         datetime      NULL     DEFAULT NULL COMMENT '更新时间',
    update_by           varchar(64)   NULL     DEFAULT NULL COMMENT '更新人',
    del_flag            int(2)        NULL     DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业表';

-- 企业产品信息表
DROP TABLE if EXISTS company_product;
CREATE TABLE company_product
(
    id                    bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id            bigint(20)   NULL COMMENT '企业id',
    company_name          varchar(100)  NULL COMMENT '企业名称',
    product_name          varchar(100)  NULL COMMENT '产品名称',
    production_line_count int(10)      NULL COMMENT '产线数量',
    production_scale      varchar(100) NULL COMMENT '生产规模',
    material_name         varchar(200) NULL COMMENT '原辅材料名称',
    flow_file             varchar(500) NULL COMMENT '工艺流程图',
    create_time           datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by             varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time           datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by             varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag              int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业生产信息表';

-- 企业排污信息表
DROP TABLE if EXISTS company_sewage;
CREATE TABLE company_sewage
(
    id            bigint(20)  NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id    bigint(20)  NULL COMMENT '企业id',
    company_name  varchar(100) NULL COMMENT '企业名称',
    product_id    varchar(100) NULL COMMENT '产品id(多个用,分隔)',
    product_name  varchar(100) NULL COMMENT '产品名称(多个用,分隔)',
    emission_type int(2)      NULL COMMENT '排放类型:1.废水废气,2.废水,3.废气',
    drain_count   int(2)      NULL COMMENT '排口数量',
    sewage_factor varchar(100) NULL COMMENT '特征排污因子',
    monitor_way   int(2)      NULL COMMENT '监测方式:1.手工,2.在线',
    create_time   datetime    NULL DEFAULT NULL COMMENT '创建时间',
    create_by     varchar(64) NULL DEFAULT NULL COMMENT '创建人',
    update_time   datetime    NULL DEFAULT NULL COMMENT '更新时间',
    update_by     varchar(64) NULL DEFAULT NULL COMMENT '更新人',
    del_flag      int(2)      NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业排污信息表';

-- 企业排污许可表
DROP TABLE if EXISTS company_sewage_license;
CREATE TABLE company_sewage_license
(
    id                    bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id            bigint(20)   NULL COMMENT '企业id',
    company_name          varchar(100)  NULL COMMENT '企业名称',
    license_no            varchar(100)  NULL COMMENT '许可证编号',
    issuance_date         datetime     NULL COMMENT '发证时间',
    valid_start_date      datetime     NULL COMMENT '有效期开始时间',
    valid_end_date        datetime     NULL COMMENT '有效期结束时间',
    license_original_file varchar(200) NULL COMMENT '许可证正本',
    license_copy_file     varchar(200) NULL COMMENT '许可证副本',
    create_time           datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by             varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time           datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by             varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag              int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业排污许可表';

-- 企业排水许可表
DROP TABLE if EXISTS company_drain_license;
CREATE TABLE company_drain_license
(
    id               bigint(20)    NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id       bigint(20)    NULL COMMENT '企业id',
    company_name     varchar(100)   NULL COMMENT '企业名称',
    license_no       varchar(100)   NULL COMMENT '许可证编号',
    issuance_date    varchar(100)   NULL COMMENT '发证时间',
    valid_start_date varchar(100)   NULL COMMENT '有效期开始时间',
    valid_end_date   varchar(100)   NULL COMMENT '有效期结束时间',
    drain_where      varchar(100)   NULL COMMENT '排水去向',
    drain_size       double(9, 2)  NULL COMMENT '排水量（m³/日）',
    license_file     varchar(200)  NULL COMMENT '排水许可证',
    pipe_network_img varchar(2000) NULL COMMENT '管网平面图',
    create_time      datetime      NULL DEFAULT NULL COMMENT '创建时间',
    create_by        varchar(64)   NULL DEFAULT NULL COMMENT '创建人',
    update_time      datetime      NULL DEFAULT NULL COMMENT '更新时间',
    update_by        varchar(64)   NULL DEFAULT NULL COMMENT '更新人',
    del_flag         int(2)        NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业排水许可表';


-- 企业建设项目表
DROP TABLE if EXISTS company_project;
CREATE TABLE company_project
(
    id                   bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id           bigint(20)   NULL COMMENT '企业id',
    company_name         varchar(100)  NULL COMMENT '企业名称',
    project_name         varchar(100)  NULL COMMENT '项目名称',
    project_type         int(2)       NULL COMMENT '项目类型:1.新建,2.技改,3.扩建,4.改建',
    start_date           datetime     NULL COMMENT '开始时间',
    end_date             datetime     NULL COMMENT '完成时间',
    production_area      varchar(100)  NULL COMMENT '生产区域',
    approve_unit         varchar(100)  NULL COMMENT '审批单位',
    hp_report_file       varchar(200) NULL COMMENT '环评报告',
    hp_approval_file     varchar(200) NULL COMMENT '环评批复文件',
    hp_acceptance_result int(2)       NULL COMMENT '环保验收结果:1.通过,2.未通过',
    approval_no          varchar(200) NULL COMMENT '批复文号',
    approval_date        datetime     NULL COMMENT '批复时间',
    create_time          datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by            varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time          datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by            varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag             int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业建设项目表';

-- 企业环保验收表
DROP TABLE if EXISTS company_ep_acceptance;
CREATE TABLE company_ep_acceptance
(
    id                     bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id             bigint(20)   NULL COMMENT '企业id',
    company_name           varchar(100)  NULL COMMENT '企业名称',
    project_id             bigint(20)   NULL COMMENT '项目id',
    project_name           varchar(100)  NULL COMMENT '项目名称',
    acceptance_date        datetime     NULL COMMENT '验收时间',
    acceptance_report_file varchar(200) NULL COMMENT '验收报告',
    create_time            datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by              varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time            datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by              varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag               int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业环保验收表';

-- 企业应急预案表
DROP TABLE if EXISTS company_emergency_plan;
CREATE TABLE company_emergency_plan
(
    id           bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id   bigint(20)   NULL COMMENT '企业id',
    company_name varchar(100)  NULL COMMENT '企业名称',
    plan_date    datetime     NULL COMMENT '备案时间',
    plan_no      varchar(100)  NULL COMMENT '备案号',
    plan_file    varchar(200) NULL COMMENT '应急预案',
    create_time  datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by    varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time  datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by    varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag     int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业应急预案表';

-- 企业信访投诉表
DROP TABLE if EXISTS company_complaint;
CREATE TABLE company_complaint
(
    id                bigint(20)  NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id        bigint(20)  NULL COMMENT '企业id',
    company_name      varchar(100) NULL COMMENT '企业名称',
    pollution_type    varchar(100) NULL COMMENT '污染类型',
    complaint_content varchar(100) NULL COMMENT '反映内容',
    petition_date     datetime    NULL COMMENT '信访日期',
    is_reply          tinyint(2)  NULL COMMENT '是否回复:0.否,1.是',
    create_time       datetime    NULL DEFAULT NULL COMMENT '创建时间',
    create_by         varchar(64) NULL DEFAULT NULL COMMENT '创建人',
    update_time       datetime    NULL DEFAULT NULL COMMENT '更新时间',
    update_by         varchar(64) NULL DEFAULT NULL COMMENT '更新人',
    del_flag          int(2)      NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业信访投诉表';

-- 企业环保设施表
DROP TABLE if EXISTS company_ep_facility;
CREATE TABLE company_ep_facility
(
    id                 bigint(20)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id         bigint(20)     NULL COMMENT '企业id',
    company_name       varchar(100)    NULL COMMENT '企业名称',
    facility_name      varchar(100)    NULL COMMENT '设施名称',
    facility_type      int(2)         NULL COMMENT '设施类别:1.废气处理设施,2.废水处理设施',
    facility_location  varchar(100)    NULL COMMENT '安装位置',
    pollutant          varchar(100)    NULL COMMENT '主要处理污染物',
    facility_longitude decimal(10, 6) NULL COMMENT '设施经度',
    facility_latitude  decimal(10, 6) NULL COMMENT '设施纬度',
    create_time        datetime       NULL DEFAULT NULL COMMENT '创建时间',
    create_by          varchar(64)    NULL DEFAULT NULL COMMENT '创建人',
    update_time        datetime       NULL DEFAULT NULL COMMENT '更新时间',
    update_by          varchar(64)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag           int(2)         NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业环保设施表';

-- 企业用水量表
DROP TABLE if EXISTS company_usewater_record;
CREATE TABLE company_usewater_record
(
    id           bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id   bigint(20)   NULL COMMENT '企业id',
    company_name varchar(100)  NULL COMMENT '企业名称',
    water_source int(2)       NULL COMMENT '用水来源:1.自来水,2.河道',
    water_volume double(9, 2) NULL COMMENT '水量（m³）',
    record_month varchar(100)  NULL COMMENT '统计月份',
    create_time  datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by    varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time  datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by    varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag     int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业用水量表';

-- 企业排水量表
DROP TABLE if EXISTS company_drain_record;
CREATE TABLE company_drain_record
(
    id           bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id   bigint(20)   NULL COMMENT '企业id',
    company_name varchar(100)  NULL COMMENT '企业名称',
    data_source  int(2)       NULL COMMENT '数据来源:1.手工填报,2.设备监测',
    water_volume double(9, 2) NULL COMMENT '水量（m³）',
    record_month varchar(100)  NULL COMMENT '统计月份',
    create_time  datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by    varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time  datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by    varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag     int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业排水量表';

-- 企业水平衡表
DROP TABLE if EXISTS company_water_balance;
CREATE TABLE company_water_balance
(
    id                bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id        bigint(20)   NULL COMMENT '企业id',
    company_name      varchar(100)  NULL COMMENT '企业名称',
    water_balance_min double(9, 2) NULL COMMENT '水平衡最小值',
    water_balance_max double(9, 2) NULL COMMENT '水平衡最大值',
    create_time       datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by         varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time       datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by         varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag          int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业水平衡表';


-- 巡检信息
-- 巡检公司表
DROP TABLE if EXISTS patrol_company;
CREATE TABLE patrol_company
(
    id              bigint(20)  NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_no      varchar(100) NULL COMMENT '公司编号',
    company_name    varchar(100) NULL COMMENT '公司名称',
    principal_id    bigint(20)  NULL COMMENT '负责人id',
    principal_name  varchar(100) NULL COMMENT '负责人名称',
    company_id      bigint(20)  NULL COMMENT '关联企业id',
    data_source     int(2)      NULL DEFAULT 1 COMMENT '数据来源:1.手工录入,2.企业数据同步',
    patrol_type     int(2)      NULL COMMENT '巡检类型:1.环保设施,2.排水设施,3.监控设备',
    trust_dept_id   bigint(20)  NULL COMMENT '委托部门id',
    trust_dept_name varchar(100) NULL COMMENT '委托部门名称',
    is_freeze       tinyint(2)  NULL COMMENT '是否冻结:0.否,1.是',
    create_time     datetime    NULL DEFAULT NULL COMMENT '创建时间',
    create_by       varchar(64) NULL DEFAULT NULL COMMENT '创建人',
    update_time     datetime    NULL DEFAULT NULL COMMENT '更新时间',
    update_by       varchar(64) NULL DEFAULT NULL COMMENT '更新人',
    del_flag        int(2)      NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检公司表';

-- 巡检公司人员表
DROP TABLE if EXISTS patrol_staff;
CREATE TABLE patrol_staff
(
    id                  bigint(20)  NOT NULL AUTO_INCREMENT COMMENT 'id',
    patrol_company_id   bigint(20)  NULL COMMENT '巡检公司id',
    patrol_company_name varchar(100) NULL COMMENT '巡检公司名称',
    company_id          bigint(20)  NULL COMMENT '关联企业id',
    staff_type          int(2)      NULL COMMENT '人员类型:1.管理员,2.巡检人员',
    sys_user_id         bigint(20)  NULL COMMENT '系统用户id',
    create_time         datetime    NULL DEFAULT NULL COMMENT '创建时间',
    create_by           varchar(64) NULL DEFAULT NULL COMMENT '创建人',
    update_time         datetime    NULL DEFAULT NULL COMMENT '更新时间',
    update_by           varchar(64) NULL DEFAULT NULL COMMENT '更新人',
    del_flag            int(2)      NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检公司人员表';

-- 巡检计划表
DROP TABLE if EXISTS patrol_plan;
CREATE TABLE patrol_plan
(
    id             bigint(20)  NOT NULL AUTO_INCREMENT COMMENT 'id',
    plan_name      varchar(100) NULL COMMENT '计划名称',
    plan_no        varchar(100) NULL COMMENT '计划编号',
    plan_type      int(2)      NULL default 1 COMMENT '计划类型:1.排班计划,2.临时计划',
    patrol_type    int(2)      NULL COMMENT '巡检类型:1.环保设施,2.排水设施,3.监控设备',
    patrol_rate    int(2)      NULL COMMENT '巡检频率:1.日检,2.周检,3.月检,4.次检',
    start_date     datetime    NULL COMMENT '计划开始时间',
    end_date       datetime    NULL COMMENT '计划结束时间',
    company_id     bigint(20)  NULL COMMENT '巡检公司id',
    company_name   varchar(100) NULL COMMENT '巡检公司',
    principal_id   bigint(20)  NULL COMMENT '负责人员id',
    principal_name varchar(100) NULL COMMENT '负责人员名称',
    executor_ids   varchar(100) NULL COMMENT '执行人员id(多个已,隔开)',
    executor_names varchar(100) NULL COMMENT '执行人员名称',
    plan_status    int(2)      NULL default 1 COMMENT '计划状态:1.正常,2.暂停',
    create_time    datetime    NULL DEFAULT NULL COMMENT '创建时间',
    create_by      varchar(64) NULL DEFAULT NULL COMMENT '创建人',
    update_time    datetime    NULL DEFAULT NULL COMMENT '更新时间',
    update_by      varchar(64) NULL DEFAULT NULL COMMENT '更新人',
    del_flag       int(2)      NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检计划表';

-- 巡检计划点位表
DROP TABLE if EXISTS patrol_plan_point;
CREATE TABLE patrol_plan_point
(
    id                  bigint(20)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id          bigint(20)     NULL COMMENT '巡检公司id',
    company_name        varchar(100)    NULL COMMENT '巡检公司',
    plan_id             bigint(20)     NULL COMMENT '计划id',
    plan_name           varchar(100)    NULL COMMENT '计划名称',
    plan_no             varchar(100)    NULL COMMENT '计划编号',
    point_id            bigint(20)     NULL COMMENT '点位id',
    point_type          int(2)         NULL COMMENT '点位类型',
    point_no            varchar(100)    NULL COMMENT '点位编号',
    point_name          varchar(100)    NULL COMMENT '点位名称',
    point_location      varchar(100)    NULL COMMENT '点位位置',
    point_longitude     decimal(10, 6) NULL COMMENT '点位经度',
    point_latitude      decimal(10, 6) NULL COMMENT '点位纬度',
    point_longitude_end decimal(10, 6) NULL COMMENT '点位末端经度',
    point_latitude_end  decimal(10, 6) NULL COMMENT '点位末端纬度',
    create_time         datetime       NULL DEFAULT NULL COMMENT '创建时间',
    create_by           varchar(64)    NULL DEFAULT NULL COMMENT '创建人',
    update_time         datetime       NULL DEFAULT NULL COMMENT '更新时间',
    update_by           varchar(64)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag            int(2)         NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检计划点位表';

-- 巡检任务表
DROP TABLE if EXISTS patrol_task;
CREATE TABLE patrol_task
(
    id             bigint(20)  NOT NULL AUTO_INCREMENT COMMENT 'id',
    plan_id        bigint(20)  NULL COMMENT '计划id',
    plan_name      varchar(100) NULL COMMENT '计划名称',
    plan_no        varchar(100) NULL COMMENT '计划编号',
    task_name      varchar(100) NULL COMMENT '任务名称',
    task_no        varchar(100) NULL COMMENT '任务编号',
    start_date     datetime    NULL COMMENT '任务开始时间',
    end_date       datetime    NULL COMMENT '任务结束时间',
    task_type      int(2)      NULL COMMENT '任务类型:1.排班计划,2.临时计划',
    company_id     bigint(20)  NULL COMMENT '巡检公司id',
    company_name   varchar(100) NULL COMMENT '巡检公司',
    principal_id   bigint(20)  NULL COMMENT '负责人员id',
    principal_name varchar(100) NULL COMMENT '负责人员名称',
    executor_ids   varchar(100) NULL COMMENT '执行人员id(多个已,隔开)',
    executor_names varchar(100) NULL COMMENT '执行人员名称',
    task_condition int(2)      NULL COMMENT '任务情况:1.正常,2.异常',
    task_status    int(2)      NULL COMMENT '任务状态:1.正常,2.暂停',
    patrol_status  int(2)      NULL COMMENT '巡检状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检',
    verify_status  int(2)      NULL COMMENT '审核状态:1.未审核,2.通过,3.拒绝',
    create_time    datetime    NULL DEFAULT NULL COMMENT '创建时间',
    create_by      varchar(64) NULL DEFAULT NULL COMMENT '创建人',
    update_time    datetime    NULL DEFAULT NULL COMMENT '更新时间',
    update_by      varchar(64) NULL DEFAULT NULL COMMENT '更新人',
    del_flag       int(2)      NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检任务表';

-- 巡检任务点位表
DROP TABLE if EXISTS patrol_task_point;
CREATE TABLE patrol_task_point
(
    id                       bigint(20)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    plan_id                  bigint(20)     NULL COMMENT '计划id',
    plan_name                varchar(100)    NULL COMMENT '计划名称',
    plan_no                  varchar(100)    NULL COMMENT '计划编号',
    task_id                  bigint(20)     NULL COMMENT '任务id',
    task_name                varchar(100)    NULL COMMENT '任务名称',
    task_no                  varchar(100)    NULL COMMENT '任务编号',
    point_id                 bigint(20)     NULL COMMENT '点位id',
    point_type               int(2)         NULL COMMENT '点位类型',
    point_no                 varchar(100)    NULL COMMENT '点位编号',
    point_name               varchar(100)    NULL COMMENT '点位名称',
    point_location           varchar(100)    NULL COMMENT '点位位置',
    point_longitude          decimal(10, 6) NULL COMMENT '点位经度',
    point_latitude           decimal(10, 6) NULL COMMENT '点位纬度',
    point_longitude_end      decimal(10, 6) NULL COMMENT '点位末端经度',
    point_latitude_end       decimal(10, 6) NULL COMMENT '点位末端纬度',
    start_date               datetime       NULL COMMENT '任务开始时间',
    end_date                 datetime       NULL COMMENT '任务结束时间',
    task_type                int(2)         NULL COMMENT '任务类型:1.排班计划,2.临时计划',
    company_id               bigint(20)     NULL COMMENT '巡检公司id',
    company_name             varchar(100)    NULL COMMENT '巡检公司',
    principal_id             bigint(20)     NULL COMMENT '负责人员id',
    principal_name           varchar(100)    NULL COMMENT '负责人员名称',
    executor_ids             varchar(100)    NULL COMMENT '执行人员id(多个已,隔开)',
    executor_names           varchar(100)    NULL COMMENT '执行人员名称',
    patrol_task_point_status int(2)         NULL default 1 COMMENT '巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检',
    real_executor_id         bigint(20)     NULL COMMENT '实际执行人员id',
    real_executor_name       varchar(100)    NULL COMMENT '实际执行人员名称',
    patrol_status            int(2)         NULL COMMENT '巡检设施状态:1.正常,2.异常',
    patrol_remark            varchar(500)   NULL COMMENT '巡检描述',
    patrol_img               varchar(2000)  NULL COMMENT '巡检图片(多个已,隔开)',
    patrol_time              datetime       NULL COMMENT '巡检时间',
    create_time              datetime       NULL DEFAULT NULL COMMENT '创建时间',
    create_by                varchar(64)    NULL DEFAULT NULL COMMENT '创建人',
    update_time              datetime       NULL DEFAULT NULL COMMENT '更新时间',
    update_by                varchar(64)    NULL DEFAULT NULL COMMENT '更新人',
    del_flag                 int(2)         NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检任务点位表';

-- 告警信息表
DROP TABLE IF EXISTS `fl_alarm_info`;
CREATE TABLE `fl_alarm_info`
(
    `id`                  bigint(20)                                              NOT NULL AUTO_INCREMENT,
    `alarm_content`       varchar(255)  NULL     DEFAULT NULL COMMENT '报警内容',
    `data_type`           int(11)                                                 NULL     DEFAULT 1 COMMENT '数据类型:1.设备,2.管网档案',
    `device_id`           bigint(20)                                              NOT NULL COMMENT '设备id',
    `device_name`         varchar(64)   NOT NULL COMMENT '设备名称',
    `serial_number`       varchar(64)   NOT NULL COMMENT '序列号',
    `device_type`         int(11)                                                 NULL     DEFAULT NULL COMMENT '设备类型',
    `device_place`        varchar(128)  NULL     DEFAULT NULL COMMENT '设备位置',
    `sensor`              varchar(64)   NULL     DEFAULT NULL COMMENT '传感器名称',
    `alarm_data`          varchar(64)   NULL     DEFAULT NULL COMMENT '报警数值',
    `alarm_size`          int(11)                                                 NOT NULL DEFAULT 1 COMMENT '设备告警次数',
    `report_time`         datetime(0)                                             NOT NULL COMMENT '上报时间',
    `affirm_time`         datetime(0)                                             NULL     DEFAULT NULL COMMENT '确认时间',
    `last_report_time`    datetime(0)                                             NULL     DEFAULT NULL COMMENT '最后上报时间',
    `filing_time`         datetime(0)                                             NULL     DEFAULT NULL COMMENT '流程归档时间',
    `flow_instance_id`    varchar(64)   NOT NULL COMMENT '流程实例id',
    `flow_id`             varchar(64)   NOT NULL COMMENT '流程id\n',
    `state`               int(11)                                                 NOT NULL COMMENT '信息状态\n0:待处置，1：误报，2：处置中：3：已完成 ',
    `point_serial_number` varchar(64)   NULL     DEFAULT NULL COMMENT '点位编号，展示统计表格字段，\n故障上报次数根据此字段统计',
    `point_name`          varchar(64)   NULL     DEFAULT NULL COMMENT '点位名称，统计点位字段',
    `point_place`         varchar(64)   NULL     DEFAULT NULL COMMENT '点位位置，展示统计表格字段',
    `point_mark`          varchar(64)   NULL     DEFAULT NULL COMMENT '点位标识，展示统计表格字段',
    `point_type`          int(2)                                                  NULL     DEFAULT NULL COMMENT '点位类型',
    `create_time`         datetime(0)                                             NULL     DEFAULT NULL COMMENT '创建时间',
    `create_by`           varchar(64)   NULL     DEFAULT NULL COMMENT '创建人',
    `update_time`         datetime(0)                                             NULL     DEFAULT NULL COMMENT '更新时间',
    `update_by`           varchar(64)   NULL     DEFAULT NULL COMMENT '更新人',
    `del_flag`            int(11)                                                 NULL     DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '告警信息表';

-- 告警信息用户处理数据表
DROP TABLE IF EXISTS `fl_alarm_user_handle`;
CREATE TABLE `fl_alarm_user_handle`
(
    `id`               bigint(20)                                              NOT NULL AUTO_INCREMENT,
    `user_id`          bigint(20)                                              NULL     DEFAULT NULL COMMENT '用户id',
    `alarm_id`         bigint(20)                                              NULL     DEFAULT NULL COMMENT '告警信息表id',
    `device_name`      varchar(64)   NULL     DEFAULT NULL COMMENT '设备名称',
    `serial_number`    varchar(64)   NULL     DEFAULT NULL COMMENT '序列号',
    `device_type`      int(11)                                                 NULL     DEFAULT NULL COMMENT '设备类型',
    `device_place`     varchar(128)  NULL     DEFAULT NULL COMMENT '设备位置',
    `alarm_data`       varchar(32)   NULL     DEFAULT NULL COMMENT '报警数值',
    `report_time`      datetime(0)                                             NOT NULL COMMENT '上报时间',
    `handle_state`     int(11)                                                 NULL     DEFAULT NULL COMMENT '流程1处置状态\n1:待处置（任务第一节点待开始）\n2:已指派（园区管委会负责人指派给负责人-企业或者其他部门）\n3:已分配（负责人分配给处置人员）\n4:处置中（点击处置按钮后到提交前）\n5:已提交（提交处置结果，园区管委会审核）\n6:已通知（超时未整改/整改审核不通过，通知环保所负责人）\n    不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知\n7:已处置（提交处置结果并审核通过了）\n8：误报\n9:已安排（环保所负责人安排处置人员）\n\n2.3流程处置状态\n1.待处置（任务第一节点待开始）\n3.已分配（负责人分配给处置人员）\n4.处置中（点击处置按钮后到提交前）\n5.已提交（提交处置结果，等待审核）\n6.已处置（提交处置结果并审核通过了）',
    `handle_result`    varchar(500)  NULL     DEFAULT NULL COMMENT '处置结果',
    `handle_pic`       varchar(500)  NULL     DEFAULT NULL COMMENT '处置图片多个逗号分割',
    `handle_time`      datetime(0)                                             NULL     DEFAULT NULL COMMENT '处置时间',
    `handle_id`        bigint(20)                                              NULL     DEFAULT NULL COMMENT '处置人员id',
    `flow_id`          varchar(64)   NULL     DEFAULT NULL COMMENT '流程key',
    `handled`          int(11)                                                 NOT NULL DEFAULT 0 COMMENT '0:未处置过任务，1：处置过任务',
    `flow_instance_id` varchar(64)   NULL     DEFAULT NULL COMMENT '流程实例id\n',
    `sub_dept_id`      bigint(20)                                              NULL     DEFAULT NULL COMMENT '子流程部门id',
    `task_id`          varchar(64)   NULL     DEFAULT NULL COMMENT '候选任务id',
    `user_task_id`     varchar(64)   NULL     DEFAULT NULL COMMENT '用户任务节点id',
    `is_process_task`  int(11)                                                 NULL     DEFAULT NULL COMMENT '是否能处理任务\n1:能，2：否',
    `create_time`      datetime(0)                                             NULL     DEFAULT NULL COMMENT '创建时间',
    `create_by`        varchar(64)   NULL     DEFAULT NULL COMMENT '创建人',
    `update_time`      datetime(0)                                             NULL     DEFAULT NULL COMMENT '更新时间',
    `update_by`        varchar(64)   NULL     DEFAULT NULL COMMENT '更新人',
    `deadline`         datetime(0)                                             NULL     DEFAULT NULL COMMENT '企业整改截止时间',
    `del_flag`         int(11)                                                 NULL     DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '告警信息用户处理数据表';

-- 问题上报表
DROP TABLE IF EXISTS `fl_report_info`;
CREATE TABLE `fl_report_info`
(
    `id`                  int(11)                                                 NOT NULL AUTO_INCREMENT,
    `problem_place`       varchar(100)  NULL DEFAULT NULL COMMENT '问题位置',
    `problem_type`        int(11)                                                 NULL DEFAULT NULL COMMENT '问题类型\n1:巡检异常\n2:监管上报',
    `problem_describe`    varchar(500)  NULL DEFAULT NULL COMMENT '问题描述',
    `image`               varchar(500)  NULL DEFAULT NULL COMMENT '图片，多张图片逗号分隔 ',
    `report_id`           int(11)                                                 NULL DEFAULT NULL COMMENT '上报用户',
    `affirm_time`         datetime(0)                                             NULL DEFAULT NULL COMMENT '确认时间',
    `report_time`         datetime(0)                                             NOT NULL COMMENT '上报时间',
    `filing_time`         datetime(0)                                             NULL DEFAULT NULL COMMENT '流程归档时间',
    `state`               int(11)                                                 NOT NULL COMMENT '信息状态\n0:待处置，1：误报，2：处置中：3：已完成 ',
    `problem_source`      int(11)                                                 NOT NULL COMMENT '问题来源',
    `table_type`          int(11)                                                 NOT NULL COMMENT '数据来源表',
    `table_id`            bigint(20)                                              NULL DEFAULT NULL COMMENT '表数据id',
    `point_serial_number` varchar(64)   NULL DEFAULT NULL COMMENT '点位编号，展示统计表格字段，\n故障上报次数根据此字段统计',
    `point_name`          varchar(64)   NULL DEFAULT NULL COMMENT '点位名称，统计点位字段',
    `point_place`         varchar(64)   NULL DEFAULT NULL COMMENT '点位位置，展示统计表格字段',
    `point_mark`          varchar(64)   NULL DEFAULT NULL COMMENT '点位标识，展示统计表格字段',
    `point_type`          int(2)                                                  NULL DEFAULT NULL COMMENT '点位类型',
    `flow_instance_id`    varchar(64)   NULL DEFAULT NULL COMMENT '流程实例id',
    `create_time`         datetime(0)                                             NULL DEFAULT NULL COMMENT '创建时间',
    `flow_id`             varchar(64)   NOT NULL COMMENT '流程id',
    `create_by`           varchar(64)   NULL DEFAULT NULL COMMENT '创建人',
    `update_time`         datetime(0)                                             NULL DEFAULT NULL COMMENT '修改时间',
    `update_by`           varchar(64)   NULL DEFAULT NULL COMMENT '修改人',
    `del_flag`            int(11)                                                 NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '问题上报表';

-- 问题上报用户处理数据表
DROP TABLE IF EXISTS `fl_report_user_handle`;
CREATE TABLE `fl_report_user_handle`
(
    `id`               int(11)                                                 NOT NULL AUTO_INCREMENT,
    `report_info_id`   bigint(20)                                              NOT NULL COMMENT '问题上报id',
    `user_id`          bigint(20)                                              NOT NULL COMMENT '用户id',
    `problem_place`    varchar(128)  NULL     DEFAULT NULL COMMENT '问题位置',
    `problem_type`     int(11)                                                 NULL     DEFAULT NULL COMMENT '问题类型\n1:巡检异常\n2:监管上报',
    `problem_describe` varchar(500)  NULL     DEFAULT NULL COMMENT '问题描述',
    `image`            varchar(500)  NULL     DEFAULT NULL COMMENT '图片，多张图片逗号分隔 ',
    `report_id`        int(11)                                                 NULL     DEFAULT NULL COMMENT '上报用户',
    `report_time`      datetime(0)                                             NOT NULL COMMENT '上报时间',
    `handle_state`     int(11)                                                 NOT NULL COMMENT '流程1处置状态\n1:待处置（任务第一节点待开始）\n2:已指派（园区管委会负责人指派给负责人-企业或者其他部门）\n3:已分配（负责人分配给处置人员）\n4:处置中（点击处置按钮后到提交前）\n5:已提交（提交处置结果，园区管委会审核）\n6:已通知（超时未整改/整改审核不通过，通知环保所负责人）\n    不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知\n7:已处置（提交处置结果并审核通过了）\n8：误报\n9:已安排（环保所负责人安排处置人员）\n\n2.3流程处置状态\n1.待处置（任务第一节点待开始）\n3.已分配（负责人分配给处置人员）\n4.处置中（点击处置按钮后到提交前）\n5.已提交（提交处置结果，等待审核）\n6.已处置（提交处置结果并审核通过了）',
    `handle_id`        bigint(20)                                              NULL     DEFAULT NULL COMMENT '处置人员id',
    `handle_time`      datetime(0)                                             NULL     DEFAULT NULL COMMENT '处置时间 ',
    `handle_result`    varchar(500)  NULL     DEFAULT NULL COMMENT '处置结果',
    `handle_pic`       varchar(500)  NULL     DEFAULT NULL COMMENT '处置图片多个逗号分割',
    `flow_id`          varchar(64)   NOT NULL COMMENT '流程id',
    `handled`          int(11)                                                 NOT NULL DEFAULT 0 COMMENT '0:未处置过任务，1：处置过任务',
    `flow_instance_id` varchar(64)   NULL     DEFAULT NULL COMMENT '流程实例id',
    `sub_dept_id`      int(11)                                                 NULL     DEFAULT NULL COMMENT '子流程部门id',
    `task_id`          varchar(64)   NULL     DEFAULT NULL COMMENT '候选任务id',
    `is_process_task`  int(11)                                                 NULL     DEFAULT NULL COMMENT '是否能处理任务\n1:能，2：否',
    `user_task_id`     varchar(64)   NULL     DEFAULT NULL COMMENT '用户任务节点id',
    `create_time`      datetime(0)                                             NULL     DEFAULT NULL COMMENT '创建时间',
    `create_by`        varchar(64)   NULL     DEFAULT NULL COMMENT '创建人',
    `update_by`        varchar(64)   NULL     DEFAULT NULL COMMENT '修改人',
    `update_time`      datetime(0)                                             NULL     DEFAULT NULL COMMENT '修改时间',
    `deadline`         datetime(0)                                             NULL     DEFAULT NULL COMMENT '企业整改截止时间',
    `del_flag`         int(11)                                                 NULL     DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '问题上报用户处理数据';

-- 动态表单数据表
DROP TABLE IF EXISTS `workflow_formdata`;
CREATE TABLE `workflow_formdata`
(
    `id`                 int(11)                                                 NOT NULL AUTO_INCREMENT COMMENT '唯一标识符',
    `business_key`       varchar(64)   NULL DEFAULT NULL COMMENT '业务id',
    `form_key`           varchar(255)  NULL DEFAULT NULL COMMENT '表单Key',
    `control_id`         varchar(64)   NULL DEFAULT NULL COMMENT '表单id',
    `type`               varchar(64)   NOT NULL COMMENT '表单类型',
    `control_name`       varchar(64)   NULL DEFAULT NULL COMMENT '表单名',
    `control_value`      varchar(2000)  NULL DEFAULT NULL COMMENT '表单值',
    `control_show_value` varchar(2000)  NULL DEFAULT NULL COMMENT '表单显示值',
    `task_node_name`     varchar(64)   NULL DEFAULT NULL COMMENT '任务节点名称',
    `flow_instance_id`   varchar(64)   NOT NULL COMMENT '流程实例id',
    `create_name`        varchar(64)   NULL DEFAULT NULL COMMENT '创建者姓名',
    `create_by`          varchar(64)   NULL DEFAULT NULL COMMENT '创建者',
    `create_time`        datetime(0)                                             NULL DEFAULT NULL COMMENT '创建时间',
    `update_time`        datetime(0)                                             NULL DEFAULT NULL COMMENT '更新时间',
    `update_by`          varchar(64)   NULL DEFAULT NULL COMMENT '更新人',
    `del_flag`           int(11)                                                 NULL DEFAULT 0 COMMENT '删除标志',
    `batch_no`           varchar(64)   NOT NULL COMMENT '批次号',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '动态表单数据表';



-- 事件信息
-- 数据统计表
DROP TABLE if EXISTS event_stats;
CREATE TABLE event_stats
(
    id                                   bigint(20)    NOT NULL AUTO_INCREMENT COMMENT 'id',
    stats_month                          varchar(100)  NULL COMMENT '月份',
    company_green_code                   int(9)        NULL COMMENT '企业绿码数',
    company_yellow_code                  int(9)        NULL COMMENT '企业黄码数',
    company_red_code                     int(9)        NULL COMMENT '企业红码数',
    question_count                       int(9)        NULL COMMENT '问题上报-问题数',
    question_first_month_count           int(9)        NULL COMMENT '问题上报-上月问题数',
    question_handle_count                int(9)        NULL COMMENT '问题上报-处置问题数',
    question_first_month_handle_count    int(9)        NULL COMMENT '问题上报-上月处置问题数',
    question_confirm_count               int(9)        NULL COMMENT '问题上报-确认问题数',
    question_first_month_confirm_count   int(9)        NULL COMMENT '问题上报-上月确认问题数',
    question_ignore_count                int(9)        NULL COMMENT '问题上报-忽略问题数',
    question_first_month_ignore_count    int(9)        NULL COMMENT '问题上报-上月忽略问题数',
    question_no_handle_count             int(9)        NULL COMMENT '问题上报-未处置问题数',
    question_first_month_no_handle_count int(9)        NULL COMMENT '问题上报-上月未处置问题数',
    question_usually_point_count         int(9)        NULL COMMENT '问题上报-异常频发点位数',
    question_usually_point_no            varchar(500)  NULL COMMENT '问题上报-异常频发点位编号(多个,隔开)',
    question_usually_point_place         varchar(2000) NULL COMMENT '问题上报-异常频发点位位置(多个,隔开)',
    question_usually_point_mark          varchar(500)  NULL COMMENT '问题上报-异常频发点位标识(多个,隔开)',
    question_usually_point_report_count  varchar(500)  NULL COMMENT '问题上报-异常频发点位故障上报次数(多个,隔开)',
    question_avg_handle_time             double(9, 2)  NULL COMMENT '问题上报-平均处置时间(小时)',
    question_first_month_avg_handle_time double(9, 2)  NULL COMMENT '问题上报-上月平均处置时间(小时)',
    warn_count                           int(9)        NULL COMMENT '设备告警-告警数',
    warn_assign_count                    int(9)        NULL COMMENT '设备告警-指派数',
    warn_handle_count                    int(9)        NULL COMMENT '设备告警-人工处理数',
    warn_usually_point_count             int(9)        NULL COMMENT '设备告警-报警频报点位数',
    warn_usually_point_no                varchar(500)  NULL COMMENT '设备告警-报警频报点位编号(多个,隔开)',
    warn_usually_point_place             varchar(2000) NULL COMMENT '设备告警-报警频报点位位置(多个,隔开)',
    warn_usually_point_mark              varchar(500)  NULL COMMENT '设备告警-报警频报点位标识(多个,隔开)',
    warn_usually_point_report_count      varchar(500)  NULL COMMENT '设备告警-报警频报点位报警上报次数(多个,隔开)',
    warn_avg_handle_time                 double(9, 2)  NULL COMMENT '设备告警-平均处置时间',
    warn_first_month_avg_handle_time     double(9, 2)  NULL COMMENT '设备告警-上月平均处置时间',
    person_count                         int(9)        NULL COMMENT '人员工作统计-参与人员数',
    person_handle_warn_count             int(9)        NULL COMMENT '人员工作统计-处理告警数',
    person_handle_question_count         int(9)        NULL COMMENT '人员工作统计-处理问题数',
    person_user_id                       varchar(255)  NULL COMMENT '人员工作统计-人员id(多个,隔开)',
    person_user_name                     varchar(255)  NULL COMMENT '人员工作统计-人员名称(多个,隔开)',
    person_user_handle_warn_count        varchar(255)  NULL COMMENT '人员工作统计-人员处理告警数(多个,隔开)',
    person_user_handle_question_count    varchar(255)  NULL COMMENT '人员工作统计-人员处理问题数(多个,隔开)',
    serve_sms_count                      int(9)        NULL COMMENT '服务统计-短信条数',
    serve_call_duration                  int(9)        NULL COMMENT '服务统计-语音电话时长(分钟)',
    create_time                          datetime      NULL DEFAULT NULL COMMENT '创建时间',
    create_by                            varchar(64)   NULL DEFAULT NULL COMMENT '创建人',
    update_time                          datetime      NULL DEFAULT NULL COMMENT '更新时间',
    update_by                            varchar(64)   NULL DEFAULT NULL COMMENT '更新人',
    del_flag                             int(2)        NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '数据统计表';

-- 水质类别数据统计表
DROP TABLE if EXISTS event_stats_water_quality;
CREATE TABLE event_stats_water_quality
(
    id                  bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    stats_id            bigint(20)   NULL COMMENT '统计id',
    stats_month         varchar(100) NULL COMMENT '月份',
    site_name           varchar(100) NULL COMMENT '站点名称',
    river_name          varchar(100) NULL COMMENT '所属河道',
    water_quality_level int(2)       NULL COMMENT '水质类别',
    create_time         datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by           varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time         datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by           varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag            int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '水质类别数据统计表';

-- 传感器报警数据统计表
DROP TABLE if EXISTS event_stats_warn_sensor;
CREATE TABLE event_stats_warn_sensor
(
    id                      bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    stats_id                bigint(20)   NULL COMMENT '统计id',
    stats_month             varchar(100) NULL COMMENT '月份',
    sensor_name             varchar(100) NULL COMMENT '传感器名称',
    sensor_code             varchar(100) NULL COMMENT '传感器编码',
    first_month_warn_count int(9)       NULL COMMENT '上月报警数',
    warn_count              int(9)       NULL COMMENT '本月报警数',
    create_time             datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by               varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time             datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by               varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag                int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '传感器报警数据统计表';
