package com.park.biz.domain.entity.alarm;

import com.baomidou.mybatisplus.annotation.*;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 告警信息对象 alarm_info
 *
 * @author bigtrack
 * @date 2023-12-11
 */
@Data
@Accessors(chain = true)
@TableName("alarm_info")
public class AlarmInfo extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 预警名称
     */
    private String alarmName;
    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
    private Integer deviceType;
    /**
     * 设备id
     */
    private Long deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 序列号
     */
    private String serialNumber;
    /**
     * 设备位置
     */
    private String devicePlace;
    /**
     * 传感器名称
     */
    private String sensorName;
    /**
     * 报警数值
     */
    private String alarmData;
    /**
     * 报警照片
     */
    private String alarmPhoto;
    /**
     * 报警单位
     */
    private String unit;
    /**
     * 报警内容
     */
    private String alarmContent;
    /**
     * 设备告警次数
     */
    private Long alarmSize;
    /**
     * 确认时间
     */
    private Date affirmTime;
    /**
     * 最后上报时间
     */
    private Date lastReportTime;
    /**
     * 流程归档时间
     */
    private Date filingTime;
    /**
     * 信息状态
0:待处置，1：误报，2：处置中：3：已完成
     */
    private Long state;
    /**
     * 点位类型
     */
    private Integer pointType;

    /**
     * 关联巡检任务点位id
     */
    private Integer taskPointId;

    /**
     * 上报时间
     */
    private Date reportTime;
    /**
     * 点位经度
     */
    private BigDecimal deviceLongitude;
    /**
     * 点位纬度
     */
    private BigDecimal deviceLatitude;
    /**
     * 企业id
     */
    private Long companyId;
    /**
     * 水平衡统计月份
     */
    private String recordMonth;
    /**
     * 是否被排口分级管理拉取数据(0否；1是)
     */
    private Integer isObtain;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
