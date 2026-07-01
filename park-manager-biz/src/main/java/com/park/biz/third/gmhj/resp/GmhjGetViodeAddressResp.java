package com.park.biz.third.gmhj.resp;

import lombok.Data;

/**
* @Description: 管迈接口返参-河长接口-获取设备实时视频
* @Author: park
* @Date: 2022/1/10
*/
@Data
public class GmhjGetViodeAddressResp {

    /**
     * 设备播放token
     */
	private String accessToken;

    /**
     * 设备播放地址
     */
	private String url;
}
