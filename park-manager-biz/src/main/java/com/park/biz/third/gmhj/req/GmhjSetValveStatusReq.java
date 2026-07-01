package com.park.biz.third.gmhj.req;

import lombok.Data;

/**
* @Description: 管迈接口入参-井下接口-电磁阀控制
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjSetValveStatusReq extends GmhjBaseReq{

    /**
     * 设备id
     */
	private String id;

    /**
     * 16: 关  8: 开
     */
	private String status;

}
