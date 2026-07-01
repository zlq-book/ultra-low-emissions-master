package com.park.activiti.domain.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;

/**
 * 设备告警模块流程参数
 * @Author: WenWeiJing
 * @Date: 2022/1/18
 */
@Data
public class ReportModuleFlowParam {

    //问题位置
    private String  problemPlace;

    //问题类型
    private Integer problemType;

    //问题描述
    private String problemDescribe;

    //图片，多张图片逗号分隔
    private String  image;

    //上报用户
    private Long reportId;

    //上报时间
    private Date reportTime;

    //问题来源
    private Integer problemSource;

    //数据来源
    private Integer tableType;

    //表数据id
    private Long tableId;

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
