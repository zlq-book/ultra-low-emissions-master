package com.park.biz.third.shaoxing.wasteWater.resp;

import lombok.Data;

/**
 * @Description: 绍兴-企业废水监测-设备下行控制返回
 */
@Data
public class SXWasteWaterSwitcherResp {
    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;
}
