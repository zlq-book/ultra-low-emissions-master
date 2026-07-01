package com.park.biz.third.shaoxing.river.resp;

import lombok.Data;

/**
 * @Description: 绍兴-河道水质监测-设备下行控制返回
 */
@Data
public class SXRiverSwitcherResp {
    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;
}
