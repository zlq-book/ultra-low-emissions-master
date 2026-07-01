package com.park.biz.third.zdds.resp;

import lombok.Data;

import java.util.List;

/**
 * @Description: 污水零直排接口 公共返回参数
 * @Author: wanghailin
 * @Date: 2023/5/30
 */
@Data
public class ZddsBaseResp<T> {

    private static final long serialVersionUID = 1L;

    /**
     * 返回码
     */
    private Integer flag;

    /**
     * 描述
     */
    private String msg;

    /**
     * 当前页
     */
    private Integer currPage;

    /**
     * 页数
     */
    private Integer pages;

    /**
     * 页面大小
     */
    private Integer pageSize;

    /**
     * 数据条数
     */
    private Integer rowCount;


    /**
     * 业务数据 获取设备
     */
    private T dataList;


    /**
     * 获取单个设备传感器数据
     */
    private ZddsGetDevicesResp device;
}
