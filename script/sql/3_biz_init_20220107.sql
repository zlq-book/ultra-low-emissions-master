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
values (5120, '雨水预警规则·水位和电导率·疑似晴天有净水排入雨水管网-连续时间', 'alarm-setting.water-rule.sunny-clean-wale-ec.duration', '30', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '分钟-整数');
insert into sys_config
values (5121, '雨水预警规则·水位和电导率·疑似晴天有净水排入雨水管网-液位限值', 'alarm-setting.water-rule.sunny-clean-wale-ec.wale-limit', '10000', 'N', 'admin',
        '2021-12-31 17:33:10',
        'admin', '2021-12-31 17:33:10', '无-小数');
insert into sys_config
values (5122, '雨水预警规则·水位和电导率·疑似晴天有净水排入雨水管网-电导率限值', 'alarm-setting.water-rule.sunny-clean-wale-ec.ec-limit', '10000', 'N', 'admin',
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
values (5220, '雨水预警规则·水位酸碱度·疑似晴天有净水排入雨水管网-连续时间', 'alarm-setting.water-rule.sunny-clean-wale-ph.duration',
        '30', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5221, '雨水预警规则·水位酸碱度·疑似晴天有净水排入雨水管网液位限值', 'alarm-setting.water-rule.sunny-clean-wale-ph.wale-limit',
        '10000', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5222, '雨水预警规则·水位酸碱度·疑似晴天有净水排入雨水管网PH限值最小值', 'alarm-setting.water-rule.sunny-clean-wale-ph.ph-limit.min',
        '1', 'N', 'admin', '2021-12-31 17:33:10', 'admin', '2021-12-31 17:33:10', '');
insert into sys_config
values (5223, '雨水预警规则·水位酸碱度·疑似晴天有净水排入雨水管网PH限值最大值', 'alarm-setting.water-rule.sunny-clean-wale-ph.ph-limit.max',
        '10000', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '');

insert into sys_config
values (5300, '雨水预警规则·水位·晴天雨水管网水位异常-连续时间', 'alarm-setting.water-rule.water.duration',
        '30', 'N', 'admin','2021-12-31 17:33:10','admin', '2021-12-31 17:33:10', '分钟');
insert into sys_config
values (5301, '雨水预警规则·水位·晴天雨水管网水位异常-液位限值', 'alarm-setting.water-rule.water.wale-limit',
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
    pipe_Material              varchar(100)   NULL comment '管材',
    elevation                  varchar(255)   NULL comment '标高（m）',
    monitoring_points_number   int(2)         NULL comment '监测点位数量',
    protect_count              int(2)         NULL comment '维护次数',
    event_count                int(2)         NULL comment '事件数量',
    cctv_detection_information varchar(255)   NULL comment 'CCTV检测信息',
    lon                        decimal(10, 6) NULL comment '经度',
    lat                        decimal(10, 6) NULL comment '纬度',
    lon_end                    decimal(10, 6) NULL comment '末端经度',
    lat_end                    decimal(10, 6) NULL comment '末端纬度',
    location_name              varchar(100)   NULL comment '位置名称',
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
    drain_company       varchar(100)   NULL comment '排放企业',
    drain_company_id    bigint(20)     NULL comment '排放企业id',
    drain_type          int(2)         NULL comment '排口类型:1.雨水排口,2.污水排口',
    drain_location      varchar(100)   NULL comment '排口位置',
    drain_river_name    varchar(100)   NULL comment '排入水体名称',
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
    location_name varchar(100)   NULL comment '位置名称',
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
    location_name       varchar(100)   NULL comment '位置名称',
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
    relation_name    varchar(2000)    null comment '关联目标名称(多个以,隔开)',
    valve_status     int(2)           null comment '阀门状态 0:开 1：关-入河排口时用',
    lon              decimal(10, 6)   null comment '经度',
    lat              decimal(10, 6)   null comment '纬度',
    location_name    varchar(100)     null comment '位置名称',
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



## 企业信息
-- 企业表
DROP TABLE if EXISTS company;
CREATE TABLE company
(
    id                  bigint(20)    NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_name        varchar(100)  NOT NULL DEFAULT '' COMMENT '企业名称',
    company_credit_code varchar(100)  NOT NULL DEFAULT '' COMMENT '信用代码',
    industry_type       varchar(255)  NULL COMMENT '行业类型',
    emission_type       int(2)        NULL COMMENT '排放类型:1.废水废气,2.废水,3.废气',
    company_area        varchar(100)  NULL COMMENT '厂区面积(单位m2)',
    dept_id             bigint(20)    NULL COMMENT '所属部门id',
    dept_name           varchar(100)  NULL COMMENT '所属部门',
    manage_user_id      bigint(20)    NULL COMMENT '管理人员id',
    manage_user_name    varchar(100)  NULL COMMENT '管理人员',
    legal_person        varchar(100)  NULL COMMENT '法人',
    registered_capital  varchar(100)  NULL COMMENT '注册资本',
    company_phone       varchar(100)  NULL COMMENT '联系方式',
    company_img         varchar(2000) NULL COMMENT '图片',
    company_longitude   varchar(100)  NULL COMMENT '经度',
    company_latitude    varchar(100)  NULL COMMENT '纬度',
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
    company_name          varchar(100) NULL COMMENT '企业名称',
    product_name          varchar(100) NULL COMMENT '产品名称',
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
    id            bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id    bigint(20)   NULL COMMENT '企业id',
    company_name  varchar(100) NULL COMMENT '企业名称',
    product_id    varchar(100) NULL COMMENT '产品id(多个用,分隔)',
    product_name  varchar(100) NULL COMMENT '产品名称(多个用,分隔)',
    emission_type int(2)       NULL COMMENT '排放类型:1.废水废气,2.废水,3.废气',
    drain_count   int(2)       NULL COMMENT '排口数量',
    sewage_factor varchar(100) NULL COMMENT '特征排污因子',
    monitor_way   int(2)       NULL COMMENT '监测方式:1.手工,2.在线',
    create_time   datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by     varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time   datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by     varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag      int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业排污信息表';

-- 企业排污许可表
DROP TABLE if EXISTS company_sewage_license;
CREATE TABLE company_sewage_license
(
    id                    bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id            bigint(20)   NULL COMMENT '企业id',
    company_name          varchar(100) NULL COMMENT '企业名称',
    license_no            varchar(100) NULL COMMENT '许可证编号',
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
    company_name     varchar(100)  NULL COMMENT '企业名称',
    license_no       varchar(100)  NULL COMMENT '许可证编号',
    issuance_date    varchar(100)  NULL COMMENT '发证时间',
    valid_start_date varchar(100)  NULL COMMENT '有效期开始时间',
    valid_end_date   varchar(100)  NULL COMMENT '有效期结束时间',
    drain_where      varchar(100)  NULL COMMENT '排水去向',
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
    company_name         varchar(100) NULL COMMENT '企业名称',
    project_name         varchar(100) NULL COMMENT '项目名称',
    project_type         int(2)       NULL COMMENT '项目类型:1.新建,2.技改,3.扩建,4.改建',
    start_date           datetime     NULL COMMENT '开始时间',
    end_date             datetime     NULL COMMENT '完成时间',
    production_area      varchar(100) NULL COMMENT '生产区域',
    approve_unit         varchar(100) NULL COMMENT '审批单位',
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
    company_name           varchar(100) NULL COMMENT '企业名称',
    project_id             bigint(20)   NULL COMMENT '项目id',
    project_name           varchar(100) NULL COMMENT '项目名称',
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
    company_name varchar(100) NULL COMMENT '企业名称',
    plan_date    datetime     NULL COMMENT '备案时间',
    plan_no      varchar(100) NULL COMMENT '备案号',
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
    id                bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id        bigint(20)   NULL COMMENT '企业id',
    company_name      varchar(100) NULL COMMENT '企业名称',
    pollution_type    varchar(100) NULL COMMENT '污染类型',
    complaint_content varchar(100) NULL COMMENT '反映内容',
    petition_date     datetime     NULL COMMENT '信访日期',
    is_reply          tinyint(2)   NULL COMMENT '是否回复:0.否,1.是',
    create_time       datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by         varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time       datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by         varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag          int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业信访投诉表';

-- 企业环保设施表
DROP TABLE if EXISTS company_ep_facility;
CREATE TABLE company_ep_facility
(
    id                 bigint(20)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id         bigint(20)     NULL COMMENT '企业id',
    company_name       varchar(100)   NULL COMMENT '企业名称',
    facility_name      varchar(100)   NULL COMMENT '设施名称',
    facility_type      int(2)         NULL COMMENT '设施类别:1.废气处理设施,2.废水处理设施',
    facility_location  varchar(100)   NULL COMMENT '安装位置',
    pollutant          varchar(100)   NULL COMMENT '主要处理污染物',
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
    company_name varchar(100) NULL COMMENT '企业名称',
    water_source int(2)       NULL COMMENT '用水来源:1.自来水,2.河道',
    water_volume double(9, 2) NULL COMMENT '水量（m³）',
    record_month varchar(100) NULL COMMENT '统计月份',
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
    company_name varchar(100) NULL COMMENT '企业名称',
    data_source  int(2)       NULL COMMENT '数据来源:1.手工填报,2.设备监测',
    water_volume double(9, 2) NULL COMMENT '水量（m³）',
    record_month varchar(100) NULL COMMENT '统计月份',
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
    company_name      varchar(100) NULL COMMENT '企业名称',
    water_balance_min double(9, 2) NULL COMMENT '水平衡最小值',
    water_balance_max double(9, 2) NULL COMMENT '水平衡最大值',
    create_time       datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by         varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time       datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by         varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag          int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业水平衡表';

-- 企业水平衡记录表
DROP TABLE if EXISTS company_water_balance_record;
CREATE TABLE company_water_balance_record
(
    id                bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id        bigint(20)   NULL COMMENT '企业id',
    company_name      varchar(100) NULL COMMENT '企业名称',
    record_month      varchar(100) NULL COMMENT '统计月份',
    use_volume        double(9, 2) NULL COMMENT '用水量（m³）',
    drain_volume      double(9, 2) NULL COMMENT '排水量（m³）',
    balance_calculate double(9, 2) NULL COMMENT '核算比',
    is_error          tinyint(2)   NULL COMMENT '是否异常:0.否,1.是',
    create_time       datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by         varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time       datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by         varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag          int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '企业水平衡记录表';


## 巡检信息
-- 巡检公司表
DROP TABLE if EXISTS patrol_company;
CREATE TABLE patrol_company
(
    id              bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_no      varchar(100) NULL COMMENT '公司编号',
    company_name    varchar(100) NULL COMMENT '公司名称',
    principal_id    bigint(20)   NULL COMMENT '负责人id',
    principal_name  varchar(100) NULL COMMENT '负责人名称',
    company_id      bigint(20)   NULL COMMENT '关联企业id',
    data_source     int(2)       NULL DEFAULT 1 COMMENT '数据来源:1.手工录入,2.企业数据同步',
    patrol_type     int(2)       NULL COMMENT '巡检类型:1.环保设施,2.排水设施,3.监控设备',
    trust_dept_id   bigint(20)   NULL COMMENT '委托部门id',
    trust_dept_name varchar(100) NULL COMMENT '委托部门名称',
    is_freeze       tinyint(2)   NULL COMMENT '是否冻结:0.否,1.是',
    create_time     datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by       varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time     datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by       varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag        int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检公司表';

-- 巡检公司人员表
DROP TABLE if EXISTS patrol_staff;
CREATE TABLE patrol_staff
(
    id                  bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    patrol_company_id   bigint(20)   NULL COMMENT '巡检公司id',
    patrol_company_name varchar(100) NULL COMMENT '巡检公司名称',
    company_id          bigint(20)   NULL COMMENT '关联企业id',
    staff_type          int(2)       NULL COMMENT '人员类型:1.管理员,2.巡检人员',
    sys_user_id         bigint(20)   NULL COMMENT '系统用户id',
    create_time         datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by           varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time         datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by           varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag            int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检公司人员表';

-- 巡检计划表
DROP TABLE if EXISTS patrol_plan;
CREATE TABLE patrol_plan
(
    id             bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    plan_name      varchar(100) NULL COMMENT '计划名称',
    plan_no        varchar(100) NULL COMMENT '计划编号',
    plan_type      int(2)       NULL default 1 COMMENT '计划类型:1.排班计划,2.临时计划',
    patrol_type    int(2)       NULL COMMENT '巡检类型:1.环保设施,2.排水设施,3.监控设备',
    patrol_rate    int(2)       NULL COMMENT '巡检频率:1.日检,2.周检,3.月检,4.次检',
    start_date     datetime     NULL COMMENT '计划开始时间',
    end_date       datetime     NULL COMMENT '计划结束时间',
    company_id     bigint(20)   NULL COMMENT '巡检公司id',
    company_name   varchar(100) NULL COMMENT '巡检公司',
    principal_id   bigint(20)   NULL COMMENT '负责人员id',
    principal_name varchar(100) NULL COMMENT '负责人员名称',
    executor_ids   varchar(100) NULL COMMENT '执行人员id(多个已,隔开)',
    executor_names varchar(100) NULL COMMENT '执行人员名称',
    plan_status    int(2)       NULL default 1 COMMENT '计划状态:1.正常,2.暂停',
    create_time    datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by      varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time    datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by      varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag       int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检计划表';

-- 巡检计划点位表
DROP TABLE if EXISTS patrol_plan_point;
CREATE TABLE patrol_plan_point
(
    id                  bigint(20)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    company_id          bigint(20)     NULL COMMENT '巡检公司id',
    company_name        varchar(100)   NULL COMMENT '巡检公司',
    plan_id             bigint(20)     NULL COMMENT '计划id',
    plan_name           varchar(100)   NULL COMMENT '计划名称',
    plan_no             varchar(100)   NULL COMMENT '计划编号',
    point_id            bigint(20)     NULL COMMENT '点位id',
    point_type          int(2)         NULL COMMENT '点位类型',
    point_no            varchar(100)   NULL COMMENT '点位编号',
    point_name          varchar(100)   NULL COMMENT '点位名称',
    point_location      varchar(100)   NULL COMMENT '点位位置',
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
    id             bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    plan_id        bigint(20)   NULL COMMENT '计划id',
    plan_name      varchar(100) NULL COMMENT '计划名称',
    plan_no        varchar(100) NULL COMMENT '计划编号',
    task_name      varchar(100) NULL COMMENT '任务名称',
    task_no        varchar(100) NULL COMMENT '任务编号',
    start_date     datetime     NULL COMMENT '任务开始时间',
    end_date       datetime     NULL COMMENT '任务结束时间',
    task_type      int(2)       NULL COMMENT '任务类型:1.排班计划,2.临时计划',
    company_id     bigint(20)   NULL COMMENT '巡检公司id',
    company_name   varchar(100) NULL COMMENT '巡检公司',
    principal_id   bigint(20)   NULL COMMENT '负责人员id',
    principal_name varchar(100) NULL COMMENT '负责人员名称',
    executor_ids   varchar(100) NULL COMMENT '执行人员id(多个已,隔开)',
    executor_names varchar(100) NULL COMMENT '执行人员名称',
    task_condition int(2)       NULL COMMENT '任务情况:1.正常,2.异常',
    task_status    int(2)       NULL COMMENT '任务状态:1.正常,2.暂停',
    patrol_status  int(2)       NULL COMMENT '巡检状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检',
    verify_status  int(2)       NULL COMMENT '审核状态:1.未审核,2.通过,3.拒绝',
    create_time    datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by      varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time    datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by      varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag       int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '巡检任务表';

-- 巡检任务点位表
DROP TABLE if EXISTS patrol_task_point;
CREATE TABLE patrol_task_point
(
    id                       bigint(20)     NOT NULL AUTO_INCREMENT COMMENT 'id',
    plan_id                  bigint(20)     NULL COMMENT '计划id',
    plan_name                varchar(100)   NULL COMMENT '计划名称',
    plan_no                  varchar(100)   NULL COMMENT '计划编号',
    task_id                  bigint(20)     NULL COMMENT '任务id',
    task_name                varchar(100)   NULL COMMENT '任务名称',
    task_no                  varchar(100)   NULL COMMENT '任务编号',
    point_id                 bigint(20)     NULL COMMENT '点位id',
    point_type               int(2)         NULL COMMENT '点位类型',
    point_no                 varchar(100)   NULL COMMENT '点位编号',
    point_name               varchar(100)   NULL COMMENT '点位名称',
    point_location           varchar(100)   NULL COMMENT '点位位置',
    point_longitude          decimal(10, 6) NULL COMMENT '点位经度',
    point_latitude           decimal(10, 6) NULL COMMENT '点位纬度',
    point_longitude_end      decimal(10, 6) NULL COMMENT '点位末端经度',
    point_latitude_end       decimal(10, 6) NULL COMMENT '点位末端纬度',
    start_date               datetime       NULL COMMENT '任务开始时间',
    end_date                 datetime       NULL COMMENT '任务结束时间',
    task_type                int(2)         NULL COMMENT '任务类型:1.排班计划,2.临时计划',
    company_id               bigint(20)     NULL COMMENT '巡检公司id',
    company_name             varchar(100)   NULL COMMENT '巡检公司',
    principal_id             bigint(20)     NULL COMMENT '负责人员id',
    principal_name           varchar(100)   NULL COMMENT '负责人员名称',
    executor_ids             varchar(100)   NULL COMMENT '执行人员id(多个已,隔开)',
    executor_names           varchar(100)   NULL COMMENT '执行人员名称',
    patrol_task_point_status int(2)         NULL default 1 COMMENT '巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检',
    real_executor_id         bigint(20)     NULL COMMENT '实际执行人员id',
    real_executor_name       varchar(100)   NULL COMMENT '实际执行人员名称',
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
    `id`                  bigint(20)                                                 NOT NULL AUTO_INCREMENT,
    `alarm_content`       varchar(255) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '报警内容',
    `data_type`           int(11)                                                    NULL     DEFAULT 1 COMMENT '数据类型:1.设备,2.管网档案',
    `device_id`           bigint(20)                                                 NOT NULL COMMENT '设备id',
    `device_name`         varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '设备名称',
    `serial_number`       varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '序列号',
    `device_type`         int(11)                                                    NULL     DEFAULT NULL COMMENT '设备类型',
    `device_place`        varchar(128) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '设备位置',
    `sensor`              varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '传感器名称',
    `alarm_data`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '报警数值',
    `unit`                varchar(100) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '报警数值单位',
    `alarm_size`          int(11)                                                    NOT NULL DEFAULT 1 COMMENT '设备告警次数',
    `report_time`         datetime(0)                                                NOT NULL COMMENT '上报时间',
    `affirm_time`         datetime(0)                                                NULL     DEFAULT NULL COMMENT '确认时间',
    `last_report_time`    datetime(0)                                                NULL     DEFAULT NULL COMMENT '最后上报时间',
    `filing_time`         datetime(0)                                                NULL     DEFAULT NULL COMMENT '流程归档时间',
    `flow_instance_id`    varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '流程实例id',
    `flow_id`             varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '流程id\n',
    `state`               int(11)                                                    NOT NULL COMMENT '信息状态\n0:待处置，1：误报，2：处置中：3：已完成 ',
    `point_serial_number` varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '点位编号，展示统计表格字段，\n故障上报次数根据此字段统计',
    `point_name`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '点位名称，统计点位字段',
    `point_place`         varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '点位位置，展示统计表格字段',
    `point_mark`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '点位标识，展示统计表格字段',
    `point_type`          int(2)                                                     NULL     DEFAULT NULL COMMENT '点位类型',
    `create_time`         datetime(0)                                                NULL     DEFAULT NULL COMMENT '创建时间',
    `create_by`           varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '创建人',
    `update_time`         datetime(0)                                                NULL     DEFAULT NULL COMMENT '更新时间',
    `update_by`           varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '更新人',
    `del_flag`            int(11)                                                    NULL     DEFAULT 0 COMMENT '删除标志',
    `point_longitude`     double                                                     NULL     DEFAULT NULL COMMENT '点位经度',
    `point_latitude`      double                                                     NULL     DEFAULT NULL COMMENT '点位纬度',
    `point_longitude_end` double                                                     NULL     DEFAULT NULL COMMENT '点位末端经度',
    `point_latitude_end`  double                                                     NULL     DEFAULT NULL COMMENT '点位末端纬度',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '告警信息表';

-- 告警信息用户处理数据表
DROP TABLE IF EXISTS `fl_alarm_user_handle`;
CREATE TABLE `fl_alarm_user_handle`
(
    `id`               bigint(20)                                                  NOT NULL AUTO_INCREMENT,
    `user_id`          bigint(20)                                                  NULL     DEFAULT NULL COMMENT '用户id',
    `alarm_id`         bigint(20)                                                  NULL     DEFAULT NULL COMMENT '告警信息表id',
    `device_name`      varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '设备名称',
    `serial_number`    varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '序列号',
    `device_type`      int(11)                                                     NULL     DEFAULT NULL COMMENT '设备类型',
    `device_place`     varchar(128) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '设备位置',
    `alarm_data`       varchar(32) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '报警数值',
    `report_time`      datetime(0)                                                 NOT NULL COMMENT '上报时间',
    `handle_state`     int(11)                                                     NULL     DEFAULT NULL COMMENT '流程1处置状态\n1:待处置（任务第一节点待开始）\n2:已指派（园区管委会负责人指派给负责人-企业或者其他部门）\n3:已分配（负责人分配给处置人员）\n4:处置中（点击处置按钮后到提交前）\n5:已提交（提交处置结果，园区管委会审核）\n6:已通知（超时未整改/整改审核不通过，通知环保所负责人）\n    不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知\n7:已处置（提交处置结果并审核通过了）\n8：误报\n9:已安排（环保所负责人安排处置人员）\n\n2.3流程处置状态\n1.待处置（任务第一节点待开始）\n3.已分配（负责人分配给处置人员）\n4.处置中（点击处置按钮后到提交前）\n5.已提交（提交处置结果，等待审核）\n6.已处置（提交处置结果并审核通过了）',
    `handle_result`    varchar(500) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '处置结果',
    `handle_pic`       varchar(2000) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '处置图片多个逗号分割',
    `handle_time`      datetime(0)                                                 NULL     DEFAULT NULL COMMENT '处置时间',
    `handle_id`        bigint(20)                                                  NULL     DEFAULT NULL COMMENT '处置人员id',
    `flow_id`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '流程key',
    `handled`          int(11)                                                     NOT NULL DEFAULT 0 COMMENT '0:未处置过任务，1：处置过任务',
    `flow_instance_id` varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '流程实例id\n',
    `sub_dept_id`      bigint(20)                                                  NULL     DEFAULT NULL COMMENT '子流程部门id',
    `task_id`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '候选任务id',
    `user_task_id`     varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '用户任务节点id',
    `is_process_task`  int(11)                                                     NULL     DEFAULT NULL COMMENT '是否能处理任务\n1:能，2：否',
    `create_time`      datetime(0)                                                 NULL     DEFAULT NULL COMMENT '创建时间',
    `create_by`        varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '创建人',
    `update_time`      datetime(0)                                                 NULL     DEFAULT NULL COMMENT '更新时间',
    `update_by`        varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '更新人',
    `deadline`         datetime(0)                                                 NULL     DEFAULT NULL COMMENT '企业整改截止时间',
    `del_flag`         int(11)                                                     NULL     DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '告警信息用户处理数据表';

-- 问题上报表
DROP TABLE IF EXISTS `fl_report_info`;
CREATE TABLE `fl_report_info`
(
    `id`                  int(11)                                                     NOT NULL AUTO_INCREMENT,
    `problem_place`       varchar(100) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '问题位置',
    `problem_type`        int(11)                                                     NULL DEFAULT NULL COMMENT '问题类型\n1:巡检异常\n2:监管上报',
    `problem_describe`    varchar(500) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '问题描述',
    `image`               varchar(2000) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片，多张图片逗号分隔 ',
    `report_id`           int(11)                                                     NULL DEFAULT NULL COMMENT '上报用户',
    `affirm_time`         datetime(0)                                                 NULL DEFAULT NULL COMMENT '确认时间',
    `report_time`         datetime(0)                                                 NOT NULL COMMENT '上报时间',
    `filing_time`         datetime(0)                                                 NULL DEFAULT NULL COMMENT '流程归档时间',
    `state`               int(11)                                                     NOT NULL COMMENT '信息状态\n0:待处置，1：误报，2：处置中：3：已完成 ',
    `problem_source`      int(11)                                                     NOT NULL COMMENT '问题来源',
    `table_type`          int(11)                                                     NOT NULL COMMENT '数据来源表',
    `table_id`            bigint(20)                                                  NULL DEFAULT NULL COMMENT '表数据id',
    `point_serial_number` varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '点位编号，展示统计表格字段，\n故障上报次数根据此字段统计',
    `point_name`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '点位名称，统计点位字段',
    `point_place`         varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '点位位置，展示统计表格字段',
    `point_mark`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '点位标识，展示统计表格字段',
    `point_type`          int(2)                                                      NULL DEFAULT NULL COMMENT '点位类型',
    `flow_instance_id`    varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '流程实例id',
    `create_time`         datetime(0)                                                 NULL DEFAULT NULL COMMENT '创建时间',
    `flow_id`             varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '流程id',
    `create_by`           varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '创建人',
    `update_time`         datetime(0)                                                 NULL DEFAULT NULL COMMENT '修改时间',
    `update_by`           varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '修改人',
    `del_flag`            int(11)                                                     NULL DEFAULT 0 COMMENT '删除标志',
    `point_longitude`     double                                                      NULL DEFAULT NULL COMMENT '点位经度',
    `point_latitude`      double                                                      NULL DEFAULT NULL COMMENT '点位纬度',
    `point_longitude_end` double                                                      NULL DEFAULT NULL COMMENT '点位末端经度',
    `point_latitude_end`  double                                                      NULL DEFAULT NULL COMMENT '点位末端纬度',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '问题上报表';

-- 问题上报用户处理数据表
DROP TABLE IF EXISTS `fl_report_user_handle`;
CREATE TABLE `fl_report_user_handle`
(
    `id`               int(11)                                                     NOT NULL AUTO_INCREMENT,
    `report_info_id`   bigint(20)                                                  NOT NULL COMMENT '问题上报id',
    `user_id`          bigint(20)                                                  NOT NULL COMMENT '用户id',
    `problem_place`    varchar(128) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '问题位置',
    `problem_type`     int(11)                                                     NULL     DEFAULT NULL COMMENT '问题类型\n1:巡检异常\n2:监管上报',
    `problem_describe` varchar(500) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '问题描述',
    `image`            varchar(2000) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '图片，多张图片逗号分隔 ',
    `report_id`        int(11)                                                     NULL     DEFAULT NULL COMMENT '上报用户',
    `report_time`      datetime(0)                                                 NOT NULL COMMENT '上报时间',
    `handle_state`     int(11)                                                     NOT NULL COMMENT '流程1处置状态\n1:待处置（任务第一节点待开始）\n2:已指派（园区管委会负责人指派给负责人-企业或者其他部门）\n3:已分配（负责人分配给处置人员）\n4:处置中（点击处置按钮后到提交前）\n5:已提交（提交处置结果，园区管委会审核）\n6:已通知（超时未整改/整改审核不通过，通知环保所负责人）\n    不通过的话有两种结果，1通知给环保所负责人，由环保所处置，此时状态为已通知\n7:已处置（提交处置结果并审核通过了）\n8：误报\n9:已安排（环保所负责人安排处置人员）\n\n2.3流程处置状态\n1.待处置（任务第一节点待开始）\n3.已分配（负责人分配给处置人员）\n4.处置中（点击处置按钮后到提交前）\n5.已提交（提交处置结果，等待审核）\n6.已处置（提交处置结果并审核通过了）',
    `handle_id`        bigint(20)                                                  NULL     DEFAULT NULL COMMENT '处置人员id',
    `handle_time`      datetime(0)                                                 NULL     DEFAULT NULL COMMENT '处置时间 ',
    `handle_result`    varchar(500) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '处置结果',
    `handle_pic`       varchar(2000) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '处置图片多个逗号分割',
    `flow_id`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '流程id',
    `handled`          int(11)                                                     NOT NULL DEFAULT 0 COMMENT '0:未处置过任务，1：处置过任务',
    `flow_instance_id` varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '流程实例id',
    `sub_dept_id`      int(11)                                                     NULL     DEFAULT NULL COMMENT '子流程部门id',
    `task_id`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '候选任务id',
    `is_process_task`  int(11)                                                     NULL     DEFAULT NULL COMMENT '是否能处理任务\n1:能，2：否',
    `user_task_id`     varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '用户任务节点id',
    `create_time`      datetime(0)                                                 NULL     DEFAULT NULL COMMENT '创建时间',
    `create_by`        varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '创建人',
    `update_by`        varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '修改人',
    `update_time`      datetime(0)                                                 NULL     DEFAULT NULL COMMENT '修改时间',
    `deadline`         datetime(0)                                                 NULL     DEFAULT NULL COMMENT '企业整改截止时间',
    `del_flag`         int(11)                                                     NULL     DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '问题上报用户处理数据';

-- 动态表单数据表
DROP TABLE IF EXISTS `workflow_formdata`;
CREATE TABLE `workflow_formdata`
(
    `id`                 int(11)                                                     NOT NULL AUTO_INCREMENT COMMENT '唯一标识符',
    `business_key`       varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '业务id',
    `form_key`           varchar(255) CHARACTER SET utf8 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '表单Key',
    `control_id`         varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '表单id',
    `type`               varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '表单类型',
    `control_name`       varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '表单名',
    `control_value`      varchar(2000) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表单值',
    `control_show_value` varchar(2000) CHARACTER SET utf8 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表单显示值',
    `task_node_name`     varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '任务节点名称',
    `flow_instance_id`   varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '流程实例id',
    `create_name`        varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '创建者姓名',
    `create_by`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '创建者',
    `create_time`        datetime(0)                                                 NULL DEFAULT NULL COMMENT '创建时间',
    `update_time`        datetime(0)                                                 NULL DEFAULT NULL COMMENT '更新时间',
    `update_by`          varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '更新人',
    `del_flag`           int(11)                                                     NULL DEFAULT 0 COMMENT '删除标志',
    `batch_no`           varchar(64) CHARACTER SET utf8 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '批次号',
    PRIMARY KEY (`id`) USING BTREE
)
    ENGINE = InnoDB COMMENT = '动态表单数据表';



## 事件信息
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
    id                     bigint(20)   NOT NULL AUTO_INCREMENT COMMENT 'id',
    stats_id               bigint(20)   NULL COMMENT '统计id',
    stats_month            varchar(100) NULL COMMENT '月份',
    sensor_name            varchar(100) NULL COMMENT '传感器名称',
    sensor_code            varchar(100) NULL COMMENT '传感器编码',
    first_month_warn_count int(9)       NULL COMMENT '上月报警数',
    warn_count             int(9)       NULL COMMENT '本月报警数',
    create_time            datetime     NULL DEFAULT NULL COMMENT '创建时间',
    create_by              varchar(64)  NULL DEFAULT NULL COMMENT '创建人',
    update_time            datetime     NULL DEFAULT NULL COMMENT '更新时间',
    update_by              varchar(64)  NULL DEFAULT NULL COMMENT '更新人',
    del_flag               int(2)       NULL DEFAULT 0 COMMENT '删除标志',
    PRIMARY KEY (id) USING BTREE
) ENGINE = InnoDB COMMENT = '传感器报警数据统计表';
