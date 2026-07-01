package com.park.biz.third.shaoxing.river.req;

import lombok.Data;

/**
 * @Description: 绍兴-河道水质监测-阀门下发控制
 */
@Data
public class SXRiverSwitcherControllerReq {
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
