package com.park.biz.third.gmhj.req;

import lombok.Data;

/**
* @Description: 管迈接口入参-河长接口-获取设备实时视频
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjGetViodeAddressReq extends GmhjBaseReq{

    /**
     * 摄像头ID
     */
	private String camera;

}
