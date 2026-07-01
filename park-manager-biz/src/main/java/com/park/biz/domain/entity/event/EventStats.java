package com.park.biz.domain.entity.event;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 数据统计对象 event_stats
 *
 * @author ruoyi
 * @date 2022-02-05
 */
@Data
@Accessors(chain = true)
@TableName("event_stats")
public class EventStats extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 月份
     */
    private String statsMonth;
    /**
     * 企业绿码数
     */
    private Integer companyGreenCode;
    /**
     * 企业黄码数
     */
    private Integer companyYellowCode;
    /**
     * 企业红码数
     */
    private Integer companyRedCode;
    /**
     * 问题上报-问题数
     */
    private Integer questionCount;
    /**
     * 问题上报-上月问题数
     */
    private Integer questionFirstMonthCount;
    /**
     * 问题上报-处置问题数
     */
    private Integer questionHandleCount;
    /**
     * 问题上报-上月处置问题数
     */
    private Integer questionFirstMonthHandleCount;
    /**
     * 问题上报-确认问题数
     */
    private Integer questionConfirmCount;
    /**
     * 问题上报-上月确认问题数
     */
    private Integer questionFirstMonthConfirmCount;
    /**
     * 问题上报-忽略问题数
     */
    private Integer questionIgnoreCount;
    /**
     * 问题上报-上月忽略问题数
     */
    private Integer questionFirstMonthIgnoreCount;
    /**
     * 问题上报-未处置问题数
     */
    private Integer questionNoHandleCount;
    /**
     * 问题上报-上月未处置问题数
     */
    private Integer questionFirstMonthNoHandleCount;
    /**
     * 问题上报-异常频发点位数
     */
    private Integer questionUsuallyPointCount;
    /**
     * 问题上报-异常频发点位编号(多个,隔开)
     */
    private String questionUsuallyPointNo;
    /**
     * 问题上报-异常频发点位位置(多个,隔开)
     */
    private String questionUsuallyPointPlace;
    /**
     * 问题上报-异常频发点位标识(多个,隔开)
     */
    private String questionUsuallyPointMark;
    /**
     * 问题上报-异常频发点位故障上报次数(多个,隔开)
     */
    private String questionUsuallyPointReportCount;
    /**
     * 问题上报-平均处置时间(小时)
     */
    private BigDecimal questionAvgHandleTime;
    /**
     * 问题上报-上月平均处置时间(小时)
     */
    private BigDecimal questionFirstMonthAvgHandleTime;
    /**
     * 设备告警-告警数
     */
    private Integer warnCount;
    /**
     * 设备告警-指派数
     */
    private Integer warnAssignCount;
    /**
     * 设备告警-人工处理数
     */
    private Integer warnHandleCount;
    /**
     * 设备告警-报警频报点位数
     */
    private Integer warnUsuallyPointCount;
    /**
     * 设备告警-报警频报点位编号(多个,隔开)
     */
    private String warnUsuallyPointNo;
    /**
     * 设备告警-报警频报点位位置(多个,隔开)
     */
    private String warnUsuallyPointPlace;
    /**
     * 设备告警-报警频报点位标识(多个,隔开)
     */
    private String warnUsuallyPointMark;
    /**
     * 设备告警-报警频报点位报警上报次数(多个,隔开)
     */
    private String warnUsuallyPointReportCount;
    /**
     * 设备告警-平均处置时间
     */
    private BigDecimal warnAvgHandleTime;
    /**
     * 设备告警-上月平均处置时间
     */
    private BigDecimal warnFirstMonthAvgHandleTime;
    /**
     * 人员工作统计-参与人员数
     */
    private Integer personCount;
    /**
     * 人员工作统计-处理告警数
     */
    private Integer personHandleWarnCount;
    /**
     * 人员工作统计-处理问题数
     */
    private Integer personHandleQuestionCount;
    /**
     * 人员工作统计-人员id(多个,隔开)
     */
    private String personUserId;
    /**
     * 人员工作统计-人员名称(多个,隔开)
     */
    private String personUserName;
    /**
     * 人员工作统计-人员处理告警数(多个,隔开)
     */
    private String personUserHandleWarnCount;
    /**
     * 人员工作统计-人员处理问题数(多个,隔开)
     */
    private String personUserHandleQuestionCount;
    /**
     * 服务统计-短信条数
     */
    private Integer serveSmsCount;
    /**
     * 服务统计-语音电话时长(分钟)
     */
    private Integer serveCallDuration;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
