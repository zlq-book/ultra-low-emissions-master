package com.park.biz.third.zdds.req;

import lombok.Data;

/**
 * @Description: 获取单个传感器数据接口入参
 * @Author: wanghailin
 * @Date: 2023/5/29
 */
@Data
public class ZddsGetSingleSensorDatasReq {
    /**
     * 用户 Id 必选参数
     */
    private String userId;

    /**
     * 传感器id
     */
    private String sensorId;
}
