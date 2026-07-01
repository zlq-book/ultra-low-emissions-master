package com.park.biz.third.jiapu.henLanYun.req;

import lombok.Data;

/**
 * @Description: 恒蓝云设备 接口入参-获取token
 */
@Data
public class HLYDeviceGetTokenReq {

    /**
     * userCode
     */
    private String userCode;

    /**
     * userPhone
     */
    private String userPhone;

}
