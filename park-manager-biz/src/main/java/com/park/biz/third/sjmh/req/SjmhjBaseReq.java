package com.park.biz.third.sjmh.req;

import lombok.Data;

/**
* @Description: 生态环境厅公共入参
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class SjmhjBaseReq {

	private static final long serialVersionUID = 1L;

    /**
     * 服务序号
     */
	private String fwxh;

    /**
     * 用户密钥
     */
	private String key;

    /**
     * 分页起始页
     */
	private Integer pagenum = 1;

    /**
     * 分页大小
     */
	private Integer pageSize = 100000;

    /**
     * 开始时间
     */
	private String KSSJ;

    /**
     * 结束时间
     */
	private String JSSJ;
}
