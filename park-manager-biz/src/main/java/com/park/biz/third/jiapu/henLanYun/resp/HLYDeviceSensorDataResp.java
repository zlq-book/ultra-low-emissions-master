package com.park.biz.third.jiapu.henLanYun.resp;

import lombok.Data;

/**
 * @Description: 夹浦 接口返参-设备单个传感器数据
 */
@Data
public class HLYDeviceSensorDataResp {

    /**
     * id
     */
    private Integer checkDataId;

    /**
     * 检测参数名称
     */
    private String checkDataName;

    /**
     * 检测参数值
     */
    private String checkDataValue;

    /**
     * 检测时间
     */
    private String checkTime;

}
