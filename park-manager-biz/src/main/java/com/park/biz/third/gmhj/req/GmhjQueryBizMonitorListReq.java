package com.park.biz.third.gmhj.req;

import lombok.Data;

/**
* @Description: 管迈接口入参-河长接口-获取设备历史数据
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjQueryBizMonitorListReq extends GmhjBaseReq{

    /**
     * 设备序列号
     */
    private String id;

    /**
     * 页码
     */
    private String pageNumber;

    /**
     * 页数
     */
    private String pageSize;

    /**
     * 开始时间（yyyy-MM-dd HH:mm:ss）
     */
    private String startDt;

    /**
     * 结束时间（yyyy-MM-dd HH:mm:ss）
     */
    private String endDt;

}
