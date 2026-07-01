package com.park.biz.third.zdds.req;

import lombok.Data;

/**
 * @Description: 获取单个设备的传感器数据
 * @Author: wanghailin
 * @Date: 2023/5/29
 */
@Data
public class ZddsGetSingleDeviceDatasReq {
    /**
     * 用户 Id 必选参数
     */
    private String userId;

    /**
     * 设备编号
     */
    private String deviceNo;

    /**
     * 当前页码，必选参数，默认 1 即第一页
     */
    private String currPage;

    /**
     * 每页返回的数据条数，可选参数,默认返回 10 条，最大设置不能超过 100 条
     */
    private String pageSize;
}
