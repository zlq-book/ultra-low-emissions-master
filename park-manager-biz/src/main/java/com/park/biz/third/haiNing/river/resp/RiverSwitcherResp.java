package com.park.biz.third.haiNing.river.resp;

import lombok.Data;

/**
 * @Description: 海宁-浮标站-设备下行控制返回
 */
@Data
public class RiverSwitcherResp {
    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;
}
