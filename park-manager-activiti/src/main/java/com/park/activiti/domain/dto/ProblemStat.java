package com.park.activiti.domain.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;

/**
 * 问题上报信息统计数据
 *
 * @Author: WenWeiJing
 * @Date: 2022/1/30
 */
@Data
public class ProblemStat {

    /**
     * 总数
     */
    private Integer total = 0;

    /**
     * 频报点位数
     */
    private Integer frequentCount = 0;

    /**
     * 确认数量
     */
    private Integer affirmCount = 0;

    /**
     * 待处置数量
     */
    private Integer waitProcessSize = 0;

    /**
     * 忽略数量
     */
    private Integer ignoreSize = 0;


    /**
     * 处置问题数量
     */
    private Integer processCount=0;

    /**
     * 完成处置数量
     */
    private Integer finishCount = 0;

    /**
     * 上月总数
     */
    private Integer lastTotal = 0;

    /**
     * 上月确认数量
     */
    private Integer lastAffirmCount = 0;

    /**
     * 上月处置问题数量
     */
    private Integer LastProcessCount=0;

    /**
     * 上月待处置数量
     */
    private Integer lastWaitProcessSize = 0;

    /**
     * 上月忽略数量
     */
    private Integer lastIgnoreSize = 0;

    /**
     * 上月完成处置数量
     */
    private Integer lastFinishCount = 0;

    /**
     * 平均处置时间
     */
    private BigDecimal avgHour = new BigDecimal("0");

    /**
     * 上月平均处置时间
     */
    private BigDecimal lastMonthAvgHour = new BigDecimal("0");

    /**
     * 频发点位信息
     */
    private List<PointInfo> pointInfos = new ArrayList<>();

}
