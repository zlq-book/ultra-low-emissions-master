package com.park.biz.third.gmhj.resp;

import lombok.Data;

/**
* @Description: 管迈接口返参-井下接口-获取设备历史数据
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class GmhjQueryYzWellDataResp {


    /**
     *  数据id
     */
	private Integer well_data_id;


    /**
     * 液位:mm
     */
	private String wale;


    /**
     * 设备名称
     */
	private String name;


    /**
     * 酸碱度:ph
     */
	private String ph;


    /**
     * 设备序列号
     */
	private String id;


    /**
     * 降雨量:mm
     */
	private String raga;


    /**
     * 监测时间
     */
	private String monitorDt;


    /**
     * 流量: m³/min
     */
	private String flow;


    /**
     * 电导率:ms/cm
     */
	private String ec;

}
