package com.park.biz.third.gmhj.resp;

import lombok.Data;

/**
* @Description: 管迈接口返参-河长接口-获取设备列表
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjQueryBaseFacilityResp {


    /**
     * 设备序号
     */
	private Integer baseFacilityId;

    /**
     * 序列号
     */
    private String id;

    /**
     * 摄像头ID
     */
	private String camera;

    /**
     * 设备名称
     */
    private String name;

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
     * 目标水质
     */
	private String levelTarget;

    /**
     * 负责河长
     */
	private String principal;

    /**
     * 河长电话
     */
	private String phone;

    /**
     * 备注
     */
	private String remark;
}
