package com.park.activiti.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 告警信息统计数据
 * @Author: WenWeiJing
 * @Date: 2022/1/30
 */
@Data
public class AlarmStat {

    /**
     *发生告警数量
     */
    private Integer total=0;

    /**
     * 频报点位数
     */
    private Integer frequentCount=0;

    /**
     * 确认数量
     */
    private Integer affirmCount=0;


    /**
     * 完成处置数量
     */
    private Integer finishCount=0;


    /**
     * 平均处置时间
     */
    private BigDecimal avgHour=new BigDecimal("0");

    /**
     * 上月平均处置时间
     */
    private BigDecimal lastMonthAvgHour=new BigDecimal("0");


    /**
     * 图表数据
     */
    private List<AlarmStatChart>  alarmStatChart = new ArrayList<>();


    /**
     * 频发点位信息
     */
    private List<PointInfo>  pointInfos = new ArrayList<>();


}
