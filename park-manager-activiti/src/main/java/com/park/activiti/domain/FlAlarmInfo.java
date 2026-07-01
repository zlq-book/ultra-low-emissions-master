package com.park.activiti.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 告警信息对象 fl_alarm_info
 *
 * @author ruoyi
 * @date 2022-01-18
 */
@Data
@Accessors(chain = true)
@TableName("fl_alarm_info")
public class FlAlarmInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 报警内容
     */
    private String alarmContent;
    /**
     * 数据类型:1.设备,2.管网档案
     */
    private Integer dataType;
    /**
     * 数据id
     */
    private Long deviceId;
    /**
     * 设备名称（列表展示）
     */
    private String deviceName;
    /**
     * 序列号（列表展示）
     */
    private String serialNumber;
    /**
     * 设备类型（列表展示）
     */
    private Long deviceType;
    /**
     * 目标位置（列表展示）
     */
    private String devicePlace;
    /**
     * 预警单位（树状图统计）
     */
    private String sensor;
    /**
     * 报警数值
     */
    private String alarmData;
    /**
     * 报警问题
     */
    private String alarmName;
    /**
     * 报警单位
     */
    private String unit;
    /**
     * 报警次数
     */
    private Long alarmSize;
    /**
     * 上报时间
     */
    private Date reportTime;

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
     * 流程实例id
     */
    private String flowInstanceId;
    /**
     * 流程id
     */
    private String flowId;
    /**
     * 信息状态
     * 0:待处置，1：误报，2：处置中：3：已完成
     */
    private Long state;

    /**
     * 点位编号，展示统计表格字段，
     * 故障上报次数根据此字段统计
     */
    private String pointSerialNumber;
    /**
     * 点位名称，统计点位字段
     */
    private String pointName;
    /**
     * 点位位置，展示统计表格字段
     */
    private String pointPlace;

    /**
     * 点位标识，展示统计表格字段
     */
    private String pointMark;

    /**
     * 点位类型
     */
    private Integer pointType;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


    /**
     * 点位经度
     */
    private BigDecimal pointLongitude;

    /**
     * 点位纬度
     */
    private BigDecimal pointLatitude;

    /**
     * 点位末端经度
     */
    private BigDecimal pointLongitudeEnd;

    /**
     * 点位末端纬度
     */
    private BigDecimal pointLatitudeEnd;
}
