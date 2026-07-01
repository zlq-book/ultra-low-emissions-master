package com.park.biz.third.shaoxing.rainWaterPipe.resp;

import lombok.Data;

/**
 * @Description: 绍兴黄酒小镇雨水管网 接口返参-设备单个传感器数据
 */
@Data
public class RainWaterPipeDeviceSensorDataResp {

    /**
     * id
     */
    private Integer id;

    /**
     * 设备id
     */
    private Integer deviceId;

    /**
     * 传感器名称
     */
    private String sensorName;

    /**
     * 传感器名称
     */
    private String sensorId;

    /**
     * 数值
     */
    private String value;

    /**
     * 开关量（状态、操作）
     */
    private String switcher;

    /**
     * 数据最后的上报时间
     */
    private String updateDate;

}
