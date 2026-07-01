package com.park.activiti.domain.dto;

import lombok.Data;

/**
 * 问题上报图表信息
 * @Author: WenWeiJing
 * @Date: 2022/1/30
 */
@Data
public class ProblemChart {

    /**
     * 问题总数
     */
    private Integer total=0;

    /**
     * 处置数量
     */
    private Integer finishSize=0;

    /**
     * 忽略数量
     */
    private Integer ignoreSize=0;

    /**
     *未处置数量
     */
    private Integer waitProcessSize=0;
}
