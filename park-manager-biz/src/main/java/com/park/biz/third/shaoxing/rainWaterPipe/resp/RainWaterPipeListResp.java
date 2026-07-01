package com.park.biz.third.shaoxing.rainWaterPipe.resp;

import lombok.Data;

import java.util.List;

/**
 * @Description: 绍兴黄酒小镇雨水管网 接口列表返参
 *
 *
 * 该类作为 获取用户设备(不含传感器数据) 与 获取用户设备传感器(含传感器实时数据) 的公共返回类
 *
 * 该返回类 可以作为 含传感器的返回对象
 * 也 可以作为不含传感器的返回对象 ，具体作为哪种返回对象看给的 T 的值
 * 分页获取用户设备(不含传感器数据) 返回的数据信息
 * 分页获取用户设备传感器(含传感器实时数据)
 */
@Data
public class RainWaterPipeListResp<T> {

    /**
     * 返回码：00 表示请求成功 01 表示请求失败
     */
    private String flag;

    /**
     * 消息
     */
    private String msg;

    /**
     * 当前页
     */
    private Integer currPage;

    /**
     * 总页数
     */
    private Integer pages;

    /**
     * 返回的数据条数
     */
    private Integer pageSize;

    /**
     * 总记录数
     */
    private Integer rowCount;

    /**
     * 数据列表
     */
    private List<T> dataList;

}
