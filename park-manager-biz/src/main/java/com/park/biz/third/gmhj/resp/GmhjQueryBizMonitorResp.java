package com.park.biz.third.gmhj.resp;

import lombok.Data;

/**
* @Description: 管迈接口返参-河长接口-获取设备历史数据
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class GmhjQueryBizMonitorResp {


    /**
     * 设备序列号
     */
    private String id;

    /**
     * 设备名称
     */
	private String name;


    /**
     * 化学需氧量:mg/l
     */
	private Double cod;


    /**
     * 氨氮:mg/l
     */
	private Double nh3n;


    /**
     * 浊度:ntu
     */
	private Double turb;


    /**
     * 电导率:ms/cm
     */
	private Double ec;


    /**
     * 酸碱度:ph
     */
	private Double ph;


    /**
     * 溶解氧:mg/l
     */
	private Double dio;


    /**
     * 温度:°c
     */
	private Double temp;


    /**
     * gps位置
     */
	private String gps;


    /**
     * 监测时间
     */
	private String monitorDt;

}
