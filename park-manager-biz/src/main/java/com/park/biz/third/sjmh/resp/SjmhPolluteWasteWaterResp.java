package com.park.biz.third.sjmh.resp;

import java.util.List;

import lombok.Data;

/**
 * @Description: 生态环境厅返参-污染源在线监测废水小时数据
 * @Author: park
 * @Date: 2022/1/5
 */
@Data
public class SjmhPolluteWasteWaterResp {

    /**
     * 数据列表
     */
    private List<SjmhPolluteWasteWaterDataResp> WRYZXJCFSXSSJ;



}
