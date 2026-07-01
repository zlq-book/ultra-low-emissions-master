package com.park.biz.third.shaoxing.rainWaterPipe.resp;

import lombok.Data;

/**
 * @Description: 绍兴黄酒小镇雨水管网-设备下行控制返回
 */
@Data
public class RainWaterPipeSwitcherResp {
    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;
}
