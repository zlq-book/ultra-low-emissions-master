package com.park.biz.third.shaoxing.sewagePipe.req;

import lombok.Data;

/**
 * @Description: 绍兴黄酒小镇污水管网-阀门下发控制
 */
@Data
public class SewagePipeSwitcherControllerReq {
    /**
     * 用户id
     */
    private String userId;

    /**
     * 设备序列号
     */
    private String deviceNo;

    /**
     * 发送的开关值
     */
    private String switcher;

    /**
     * 对应的传感器 Id
     */
    private String sensorId;
}
