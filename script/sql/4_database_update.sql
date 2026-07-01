alter table fl_alarm_info
    add point_longitude double null comment '点位经度';

alter table fl_alarm_info
    add point_latitude double null comment '点位纬度';

alter table fl_alarm_info
    add point_longitude_end double null comment '点位末端经度';

alter table fl_alarm_info
    add point_latitude_end double null comment '点位末端纬度';
alter table fl_report_info
    add point_longitude double null comment '点位经度';

alter table fl_report_info
    add point_latitude double null comment '点位纬度';

alter table fl_report_info
    add point_longitude_end double null comment '点位末端经度';

alter table fl_report_info
    add point_latitude_end double null comment '点位末端纬度';

alter table fl_alarm_info
    add alarm_name varchar(256) null comment '报警问题' after alarm_data;
