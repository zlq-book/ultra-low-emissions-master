package com.park.biz.third.haiNing.valve.resp;

import lombok.Data;

/**
 * @Description: 海宁-企业雨排口阀门监测-设备下行控制返回
 */
@Data
public class ValveSwitcherResp {
    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;
}
