package com.park.biz.third.bzy.req;

import lombok.Data;

/**
* @Description: 博之越接口-大气接口-数据上报
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class BzyAtmosphereReportDataReq {


    /**
     * 对接因子名称(一般用因子编码)
     */
    private String Name;

    /**
     * 检测值
     */
	private String Val;


    /**
     * 数据标识(无效数据标识接收后会自动剔除)(B：无效，N：有效)
     */
	private String Flag;

}
