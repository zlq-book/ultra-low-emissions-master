package com.park.biz.third.daixiRiver.req;

import lombok.Data;

/**
 * @Description: 污水零直排-智慧河道-阀门下发控制
 */
@Data
public class DaixiRiverSwitcherControllerReq {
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
