package com.park.activiti.domain.dto;

import java.math.BigDecimal;
import java.util.Date;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 设备告警模块流程参数
 * @Author: WenWeiJing
 * @Date: 2022/1/18
 */
@Data
public class AlarmModuleFlowParam {

    //报警内容 255个字符以内
    private String  alarmContent;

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

    //报警数值
    private String alarmData;

    /**
     * 报警问题
     */
    private String alarmName;

    /**
     * 报警单位
     */
    private String unit;

    //上报时间
    private Date reportTime;

    /**
     * 最后上报时间
     */
    private Date lastReportTime;


    //点位编号，展示统计表格字段，
    //故障上报次数根据此字段统计
    private String pointSerialNumber;

    //点位名称，统计点位字段
    private String pointName;

    //点位位置，展示统计表格字段
    private String  pointPlace;

    /**
     * 点位标识，展示统计表格字段
     */
    private String pointMark;

    /**
     * 点位类型
     */
    private Integer pointType;

    //触发流程id 详情在FlowConstants
    private String flowId;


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
