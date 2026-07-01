package com.park.activiti.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/31
 */
@Data
public class ProblemStatBasic {

    /**
     * 频报点位数
     */
    private Integer frequentCount;


    /**
     * 发生问题数量
     */
    private Integer happenCount;

    /**
     * 确认数量
     */
    private Integer affirmCount;

    /**
     * 待处置数量
     */
    private Integer waitProcessSize;

    /**
     * 忽略数量
     */
    private Integer ignoreSize;

    /**
     * 完成处置数量
     */
    private Integer finishCount;


    /**
     * 频报点位详细数据
     */
    private  List<PointInfo> pointInfos;


    /**
     * 平均处置时间
     */
    private BigDecimal avgHour;

}
