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
 * 问题上报对象 fl_report_info
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Data
@Accessors(chain = true)
@TableName("fl_report_info")
public class FlReportInfo extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 问题位置
     */
    private String problemPlace;
    /**
     * 问题类型
1:巡检异常
2:监管上报
     */
    private Long problemType;
    /**
     * 问题描述
     */
    private String problemDescribe;
    /**
     * 图片，多张图片逗号分隔
     */
    private String image;
    /**
     * 上报用户
     */
    private Long reportId;
    /**
     * 确认时间
     */
    private Date affirmTime;
    /**
     * 上报时间
     */
    private Date reportTime;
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
     * 数据来源表
     */
    private Long tableType;

    /**
     * 问题来源
     */
    private Long problemSource;

    /**
     * 表数据id
     */
    private Long tableId;


    /**
     * 点位编号，展示统计表格字段，
故障上报次数根据此字段统计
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
     * 流程id
     */
    private String flowId;
    /**
     * 流程实例id
     */
    private String flowInstanceId;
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
