package com.park.biz.third.jiapu.henLanYun.req;

import lombok.Data;

/**
 * @Description: 夹浦雨水管网 接口入参-获取设备传感器数据列表
 */
@Data
public class HLYDeviceSensorDataReq{
    /**
     * userCode
     */
    private String userPhone;

    /**
     * userPhone
     */
    private String devGId;

    /**
     * userPhone
     */
    private String accessToken;
}
