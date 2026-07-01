package com.park.biz.domain.vo.event;

import java.math.BigDecimal;
import java.util.List;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.biz.domain.entity.event.EventStatsWarnSensor;
import com.park.biz.domain.entity.event.EventStatsWaterQuality;
import com.park.common.core.domain.BaseVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 数据统计视图对象 event_stats
 *
 * @author ruoyi
 * @date 2022-02-05
 */
@Data
@ApiModel("数据统计视图对象")
@ExcelIgnoreUnannotated
public class EventStatsVo extends BaseVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    /**
     * 月份
     */
    @ExcelProperty(value = "月份")
    @ApiModelProperty("月份")
    private String statsMonth;

    /**
     * 企业绿码数
     */
    @ExcelProperty(value = "企业绿码数")
    @ApiModelProperty("企业绿码数")
    private Integer companyGreenCode;

    /**
     * 企业黄码数
     */
    @ExcelProperty(value = "企业黄码数")
    @ApiModelProperty("企业黄码数")
    private Integer companyYellowCode;

    /**
     * 企业红码数
     */
    @ExcelProperty(value = "企业红码数")
    @ApiModelProperty("企业红码数")
    private Integer companyRedCode;

    /**
     * 问题上报-问题数
     */
    @ExcelProperty(value = "问题上报-问题数")
    @ApiModelProperty("问题上报-问题数")
    private Integer questionCount;

    /**
     * 问题上报-上月问题数
     */
    @ExcelProperty(value = "问题上报-上月问题数")
    @ApiModelProperty("问题上报-上月问题数")
    private Integer questionFirstMonthCount;

    /**
     * 问题上报-处置问题数
     */
    @ExcelProperty(value = "问题上报-处置问题数")
    @ApiModelProperty("问题上报-处置问题数")
    private Integer questionHandleCount;

    /**
     * 问题上报-上月处置问题数
     */
    @ExcelProperty(value = "问题上报-上月处置问题数")
    @ApiModelProperty("问题上报-上月处置问题数")
    private Integer questionFirstMonthHandleCount;

    /**
     * 问题上报-确认问题数
     */
    @ExcelProperty(value = "问题上报-确认问题数")
    @ApiModelProperty("问题上报-确认问题数")
    private Integer questionConfirmCount;

    /**
     * 问题上报-上月确认问题数
     */
    @ExcelProperty(value = "问题上报-上月确认问题数")
    @ApiModelProperty("问题上报-上月确认问题数")
    private Integer questionFirstMonthConfirmCount;

    /**
     * 问题上报-忽略问题数
     */
    @ExcelProperty(value = "问题上报-忽略问题数")
    @ApiModelProperty("问题上报-忽略问题数")
    private Integer questionIgnoreCount;

    /**
     * 问题上报-上月忽略问题数
     */
    @ExcelProperty(value = "问题上报-上月忽略问题数")
    @ApiModelProperty("问题上报-上月忽略问题数")
    private Integer questionFirstMonthIgnoreCount;

    /**
     * 问题上报-未处置问题数
     */
    @ExcelProperty(value = "问题上报-未处置问题数")
    @ApiModelProperty("问题上报-未处置问题数")
    private Integer questionNoHandleCount;

    /**
     * 问题上报-上月未处置问题数
     */
    @ExcelProperty(value = "问题上报-上月未处置问题数")
    @ApiModelProperty("问题上报-上月未处置问题数")
    private Integer questionFirstMonthNoHandleCount;

    /**
     * 问题上报-异常频发点位数
     */
    @ExcelProperty(value = "问题上报-异常频发点位数")
    @ApiModelProperty("问题上报-异常频发点位数")
    private Integer questionUsuallyPointCount;

    /**
     * 问题上报-异常频发点位编号(多个,隔开)
     */
    @ExcelProperty(value = "问题上报-异常频发点位编号(多个,隔开)")
    @ApiModelProperty("问题上报-异常频发点位编号(多个,隔开)")
    private String questionUsuallyPointNo;

    /**
     * 问题上报-异常频发点位位置(多个,隔开)
     */
    @ExcelProperty(value = "问题上报-异常频发点位位置(多个,隔开)")
    @ApiModelProperty("问题上报-异常频发点位位置(多个,隔开)")
    private String questionUsuallyPointPlace;

    /**
     * 问题上报-异常频发点位标识(多个,隔开)
     */
    @ExcelProperty(value = "问题上报-异常频发点位标识(多个,隔开)")
    @ApiModelProperty("问题上报-异常频发点位标识(多个,隔开)")
    private String questionUsuallyPointMark;

    /**
     * 问题上报-异常频发点位故障上报次数(多个,隔开)
     */
    @ExcelProperty(value = "问题上报-异常频发点位故障上报次数(多个,隔开)")
    @ApiModelProperty("问题上报-异常频发点位故障上报次数(多个,隔开)")
    private String questionUsuallyPointReportCount;

    /**
     * 问题上报-平均处置时间(小时)
     */
    @ExcelProperty(value = "问题上报-平均处置时间(小时)")
    @ApiModelProperty("问题上报-平均处置时间(小时)")
    private BigDecimal questionAvgHandleTime;

    /**
     * 问题上报-上月平均处置时间(小时)
     */
    @ExcelProperty(value = "问题上报-上月平均处置时间(小时)")
    @ApiModelProperty("问题上报-上月平均处置时间(小时)")
    private BigDecimal questionFirstMonthAvgHandleTime;

    /**
     * 设备告警-告警数
     */
    @ExcelProperty(value = "设备告警-告警数")
    @ApiModelProperty("设备告警-告警数")
    private Integer warnCount;

    /**
     * 设备告警-指派数
     */
    @ExcelProperty(value = "设备告警-指派数")
    @ApiModelProperty("设备告警-指派数")
    private Integer warnAssignCount;

    /**
     * 设备告警-人工处理数
     */
    @ExcelProperty(value = "设备告警-人工处理数")
    @ApiModelProperty("设备告警-人工处理数")
    private Integer warnHandleCount;

    /**
     * 设备告警-报警频报点位数
     */
    @ExcelProperty(value = "设备告警-报警频报点位数")
    @ApiModelProperty("设备告警-报警频报点位数")
    private Integer warnUsuallyPointCount;

    /**
     * 设备告警-报警频报点位编号(多个,隔开)
     */
    @ExcelProperty(value = "设备告警-报警频报点位编号(多个,隔开)")
    @ApiModelProperty("设备告警-报警频报点位编号(多个,隔开)")
    private String warnUsuallyPointNo;

    /**
     * 设备告警-报警频报点位位置(多个,隔开)
     */
    @ExcelProperty(value = "设备告警-报警频报点位位置(多个,隔开)")
    @ApiModelProperty("设备告警-报警频报点位位置(多个,隔开)")
    private String warnUsuallyPointPlace;

    /**
     * 设备告警-报警频报点位标识(多个,隔开)
     */
    @ExcelProperty(value = "设备告警-报警频报点位标识(多个,隔开)")
    @ApiModelProperty("设备告警-报警频报点位标识(多个,隔开)")
    private String warnUsuallyPointMark;

    /**
     * 设备告警-报警频报点位报警上报次数(多个,隔开)
     */
    @ExcelProperty(value = "设备告警-报警频报点位报警上报次数(多个,隔开)")
    @ApiModelProperty("设备告警-报警频报点位报警上报次数(多个,隔开)")
    private String warnUsuallyPointReportCount;

    /**
     * 设备告警-平均处置时间
     */
    @ExcelProperty(value = "设备告警-平均处置时间")
    @ApiModelProperty("设备告警-平均处置时间")
    private BigDecimal warnAvgHandleTime;

    /**
     * 设备告警-上月平均处置时间
     */
    @ExcelProperty(value = "设备告警-上月平均处置时间")
    @ApiModelProperty("设备告警-上月平均处置时间")
    private BigDecimal warnFirstMonthAvgHandleTime;

    /**
     * 人员工作统计-参与人员数
     */
    @ExcelProperty(value = "人员工作统计-参与人员数")
    @ApiModelProperty("人员工作统计-参与人员数")
    private Integer personCount;

    /**
     * 人员工作统计-处理告警数
     */
    @ExcelProperty(value = "人员工作统计-处理告警数")
    @ApiModelProperty("人员工作统计-处理告警数")
    private Integer personHandleWarnCount;

    /**
     * 人员工作统计-处理问题数
     */
    @ExcelProperty(value = "人员工作统计-处理问题数")
    @ApiModelProperty("人员工作统计-处理问题数")
    private Integer personHandleQuestionCount;

    /**
     * 人员工作统计-人员id(多个,隔开)
     */
    @ExcelProperty(value = "人员工作统计-人员id(多个,隔开)")
    @ApiModelProperty("人员工作统计-人员id(多个,隔开)")
    private String personUserId;

    /**
     * 人员工作统计-人员名称(多个,隔开)
     */
    @ApiModelProperty("人员工作统计-人员名称(多个,隔开)")
    private String personUserName;

    /**
     * 人员工作统计-人员处理告警数(多个,隔开)
     */
    @ExcelProperty(value = "人员工作统计-人员处理告警数(多个,隔开)")
    @ApiModelProperty("人员工作统计-人员处理告警数(多个,隔开)")
    private String personUserHandleWarnCount;

    /**
     * 人员工作统计-人员处理问题数(多个,隔开)
     */
    @ExcelProperty(value = "人员工作统计-人员处理问题数(多个,隔开)")
    @ApiModelProperty("人员工作统计-人员处理问题数(多个,隔开)")
    private String personUserHandleQuestionCount;

    /**
     * 服务统计-短信条数
     */
    @ExcelProperty(value = "服务统计-短信条数")
    @ApiModelProperty("服务统计-短信条数")
    private Integer serveSmsCount;

    /**
     * 服务统计-语音电话时长(分钟)
     */
    @ExcelProperty(value = "服务统计-语音电话时长(分钟)")
    @ApiModelProperty("服务统计-语音电话时长(分钟)")
    private Integer serveCallDuration;

    /**
     * 水质类别数据统计
     */
    @ApiModelProperty("水质类别数据统计")
    private List<EventStatsWaterQuality> waterQualityList;

    /**
     * 传感器报警数据统计
     */
    @ApiModelProperty("传感器报警数据统计")
    private List<EventStatsWarnSensor> warnSensorList;

}
