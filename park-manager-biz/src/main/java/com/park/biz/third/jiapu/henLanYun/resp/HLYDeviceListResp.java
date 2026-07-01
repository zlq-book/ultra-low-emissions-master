package com.park.biz.third.jiapu.henLanYun.resp;

import lombok.Data;

import java.util.List;

/**
 * @Description: 综合
 */
@Data
public class HLYDeviceListResp<T> {

    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String status;

    /**
     *  返回码：success 表示请求成功
     */
    private String result;

    /**
     * 消息
     */
    private String msg;

    /**
     * 数据列表
     */
    private List<T> data;

}
