package com.park.biz.third.shaoxing.wasteWater.req;

import lombok.Data;

/**
* @Description: 绍兴-企业废水监测 接口公共入参
*/
@Data
public class SXWasteWaterBaseReq {

	private static final long serialVersionUID = 1L;

    /**
     * 用户 Id 必选参数
     */
	private String userId;

    /**
     * 设备分组条件 可选参数
     */
	private String groupId;

    /**
     * 设备状态 0 未删除 1 已删除 2 已禁用 可选参数，默认查询所有的设备
     */
	private Integer isDelete;

    /**
     * 设备在线状态 0 不在线，1 在线 ，可选参数，默认查询在线和不在线的数据
     */
	private Integer isLine;

    /**
     * 设备是否报警，0 未报警，1 已报警，可选参数，默认查询报警和未报警数据
     */
	private Integer isAlarms;

    /**
     * 当前页码，必选参数，默认 1 即第一页
     */
	private Integer currPage;

    /**
     * 每页返回的数据条数，可选参数,默认返回 10 条，最大设置不能超过 100 条
     */
	private Integer pageSize;


    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 截至时间
     */
    private String endTime;

    /**
     * 站点名称
     */
    private String zdmc;
}
