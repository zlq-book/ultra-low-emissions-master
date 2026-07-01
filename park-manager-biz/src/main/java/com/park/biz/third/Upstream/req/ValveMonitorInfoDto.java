package com.park.biz.third.Upstream.req;

import lombok.Data;

@Data
//阀门监控信息-同步省数据
public class ValveMonitorInfoDto {
    //监控主键(唯一主键）
    private String jkxh;
    //阀门标识
    private String fmxh;
    //设备（雨水口）标识
    private String sbxh;
    //监控时间
    private String jcsj;
    //阀门状态（1：阀门全开，0：阀门关闭）
    private String fmzt;
}
