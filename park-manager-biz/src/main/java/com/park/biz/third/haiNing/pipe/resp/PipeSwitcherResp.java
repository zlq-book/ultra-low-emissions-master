package com.park.biz.third.haiNing.pipe.resp;

import lombok.Data;

/**
 * @Description: 海宁-管网水质监测-设备下行控制返回
 */
@Data
public class PipeSwitcherResp {
    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;
}
