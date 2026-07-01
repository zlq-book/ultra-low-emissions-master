package com.park.biz.third.gmhj.req;

import lombok.Data;

/**
* @Description: 管迈接口入参-井下接口-获取阀门信息
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjGetValveStatusReq extends GmhjBaseReq{

    /**
     * 设备id
     */
	private String id;

}
