package com.park.biz.third.gmhj.resp;

import lombok.Data;

/**
* @Description: 管迈接口返参-河长接口-获取阀门信息
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjGetValveStatusResp {

    /**
     * 更新时间（2022-04-07 16:34:59）
     */
	private String monitorDt;

    /**
     * 状态:0.关闭,1.打开
     */
	private String valveStatus;
}
