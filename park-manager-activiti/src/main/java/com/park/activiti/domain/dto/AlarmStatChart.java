package com.park.activiti.domain.dto;

import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/31
 */
@Data
public class AlarmStatChart {


    //报警器名称
    private String name;

    //本月数值
    private Integer value;

    //上月数值
    private Integer lastValue;
}
