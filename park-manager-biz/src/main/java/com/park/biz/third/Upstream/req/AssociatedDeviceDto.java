package com.park.biz.third.Upstream.req;

import lombok.Data;

@Data
//企业关联设备-同步省数据
public class AssociatedDeviceDto {
    //阀门标识(唯一主键）
    private String fmxh;
    //阀门名称
    private String fmmc;
    //设备（雨水口）标识
    private String sbxh;
    //企业统一社会信用代码
    private String tyshxydm;
    //设备名称
    private String sbmc;
}
