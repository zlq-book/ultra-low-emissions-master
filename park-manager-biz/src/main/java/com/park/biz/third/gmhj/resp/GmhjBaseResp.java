package com.park.biz.third.gmhj.resp;

import lombok.Data;

/**
* @Description: 管迈接口公共返参
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class GmhjBaseResp<T> {

	private static final long serialVersionUID = 1L;

    /**
     * 返回码
     */
	private Integer code;

    /**
     * 描述
     */
	private String msg;

    /**
     * 请求结果
     */
	private Boolean success;

    /**
     * 业务数据
     */
	private T data;
}
