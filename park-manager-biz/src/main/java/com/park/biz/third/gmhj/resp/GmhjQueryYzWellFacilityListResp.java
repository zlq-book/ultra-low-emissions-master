package com.park.biz.third.gmhj.resp;

import java.util.List;

import lombok.Data;

/**
* @Description: 管迈接口返参-井下接口-获取井下设备列表
* @Author: park
* @Date: 2022/1/5
*/
@Data
public class GmhjQueryYzWellFacilityListResp {


    /**
     * 设备数据
     */
	private List<GmhjQueryYzWellFacilityResp> items;
}
