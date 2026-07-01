package com.park.biz.third.gmhj.resp;

import lombok.Data;

/**
* @Description: 管迈接口返参-井下接口-获取井下设备列表
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjQueryYzWellFacilityResp {


    /**
     * 设备序号
     */
	private Integer baseFacilityId;

    /**
     * 设备名称
     */
	private String name;

    /**
     * 序列号
     */
	private String id;

    /**
     * 设备类型(暂定为6种):
     * 1:液位 2:流量 3:液位+电导率
     * 4:液位+ph
     * 5:液位+电导率+雨量计+阀门
     * 6:液位+ph+雨量计+阀门
     */
	private String type;

    /**
     * 管道直径
     */
    private String diameter;

    /**
     * 经纬度
     */
    private String gps;

    /**
     * 连接时间
     */
    private String activeDt;

    /**
     * 设备状态
     */
	private String online;

    /**
     * 备注
     */
	private String remark;
}
