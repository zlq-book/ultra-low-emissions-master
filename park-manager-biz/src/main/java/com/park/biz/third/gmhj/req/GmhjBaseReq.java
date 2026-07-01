package com.park.biz.third.gmhj.req;

import lombok.Data;

/**
* @Description: 管迈接口公共入参
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class GmhjBaseReq {

	private static final long serialVersionUID = 1L;

    /**
     * 接入单位
     */
	private String appid;

    /**
     * 秘钥
     */
	private String secretKey;

    /**
     * 当前时间时间戳(毫秒)
     */
	private String timestamp;
}
