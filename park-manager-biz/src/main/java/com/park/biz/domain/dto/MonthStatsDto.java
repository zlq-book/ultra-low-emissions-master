package com.park.biz.domain.dto;

import lombok.Data;

/**
 * 月份数据统计
 * @Author: WenWeiJing
 * @Date: 2022/2/8
 */
@Data
public class MonthStatsDto {

    private String month;

    private Integer size;
}
