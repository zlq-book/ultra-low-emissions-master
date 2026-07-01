package com.park.biz.third.bzy.req;

import java.util.List;

import lombok.Data;

/**
* @Description: 博之越接口-大气接口-数据上报
* @Author: park
* @Date: 2022/2/15
*/
@Data
public class BzyAtmosphereReportReq {


    /**
     * 点位Id
     */
    private String stationID;

    /**
     * 数据监测时间(2022/2/21 17:11:00)
     */
	private String time;


    /**
     * 时间类型(1:分钟,2:小时,3:天)
     */
	private Double dtype;


    /**
     * 数据
     */
	private List<BzyAtmosphereReportDataReq> items;

}
