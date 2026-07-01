package com.park.biz.third.gmhj.resp;

import java.util.List;

import lombok.Data;

/**
* @Description: 管迈接口返参-河长接口-获取设备历史数据
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class GmhjQueryBizMonitorListResp {

    /**
     * 总数
     */
	private Integer total;

    /**
     * 设备数据
     */
	private List<GmhjQueryBizMonitorResp> items;
}
