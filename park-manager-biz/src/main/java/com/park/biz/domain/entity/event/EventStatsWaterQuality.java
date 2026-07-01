package com.park.biz.domain.entity.event;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 水质类别数据统计对象 event_stats_water_quality
 *
 * @author biz
 * @date 2022-03-11
 */
@Data
@Accessors(chain = true)
@TableName("event_stats_water_quality")
public class EventStatsWaterQuality extends BaseEntity {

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
     * 站点名称
     */
    private String siteName;
    /**
     * 所属河道
     */
    private String riverName;
    /**
     * 水质类别
     */
    private Integer waterQualityLevel;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
