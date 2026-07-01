package com.park.biz.third.jiapu.henLanYun.req;

import lombok.Data;

/**
 * @Description: 恒蓝云设备 接口入参-获取设备列表
 */
@Data
public class HLYDeviceGetDeviceReq{

    /**
     * userPhone
     */
    private String userPhone;

    /**
     * accessToken
     */
    private String accessToken;
}
