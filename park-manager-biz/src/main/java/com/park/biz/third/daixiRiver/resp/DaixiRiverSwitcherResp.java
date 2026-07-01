package com.park.biz.third.daixiRiver.resp;

import lombok.Data;

/**
 * @Description: 污水零直排-智慧河道-设备下行控制返回
 */
@Data
public class DaixiRiverSwitcherResp {
    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;
}
