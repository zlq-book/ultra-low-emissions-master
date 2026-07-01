package com.park.biz.third.haiNing.valve.req;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Description: 海宁-企业雨排口阀门监测-阀门下发控制
 */
@Data
public class ValveSwitcherControllerReq {
    /**
     * 用户id
     */
    private String userId;

    /**
     * 设备序列号
     */
    @NotNull
    private String deviceNo;

    /**
     * 发送的开关值
     */
    @NotNull
    private String switcher;

    /**
     * 对应的传感器 Id
     */
    @NotNull
    private String sensorId;
}
