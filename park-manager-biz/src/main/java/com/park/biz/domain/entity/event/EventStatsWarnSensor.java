package com.park.biz.domain.entity.event;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 传感器报警数据统计对象 event_stats_warn_sensor
 *
 * @author biz
 * @date 2022-03-11
 */
@Data
@Accessors(chain = true)
@TableName("event_stats_warn_sensor")
public class EventStatsWarnSensor extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 统计id
     */
    private Long statsId;
    /**
     * 月份
     */
    private String statsMonth;
    /**
     * 传感器名称
     */
    private String sensorName;
    /**
     * 传感器编码
     */
    private String sensorCode;
    /**
     * 上月报警数
     */
    private Integer firstMonthWarnCount;
    /**
     * 本月报警数
     */
    private Integer warnCount;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
