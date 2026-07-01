package com.park.activiti.domain.bo;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 告警信息业务对象 fl_alarm_info
 *
 * @author wenweijing
 * @date 2022-01-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("告警信息业务对象")
public class FlAlarmInfoBo extends BaseEntity {

    /**
     *
     */
    @ApiModelProperty(value = "", required = true)
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 报警内容
     */
    @ApiModelProperty(value = "报警内容", required = true)
    private String alarmContent;

    /**
     * 设备id
     */
    @ApiModelProperty(value = "设备id", required = true)
    private Long deviceId;

    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称", required = true)
    private String deviceName;

    /**
     * 序列号
     */
    @ApiModelProperty(value = "序列号", required = true)
    private String serialNumber;

    /**
     * 设备类型
     */
    @ApiModelProperty(value = "设备类型", required = true)
    private Long deviceType;

    /**
     * 设备位置
     */
    @ApiModelProperty(value = "设备位置", required = true)
    private String devicePlace;

    /**
     * 传感器名称
     */
    @ApiModelProperty(value = "传感器名称", required = true)
    private String sensor;

    /**
     * 报警数值
     */
    @ApiModelProperty(value = "报警数值", required = true)
    private String alarmData;

    /**
     * 报警问题
     */
    @ApiModelProperty("报警问题")
    private String alarmName;

    /**
     * 报警单位
     */
    @ApiModelProperty("报警单位")
    private String unit;

    /**
     * 报警次数
     */
    @ApiModelProperty("报警次数")
    private Long alarmSize;

    /**
     * 上报时间
     */
    @ApiModelProperty(value = "上报时间", required = true)
    private Date reportTime;

    /**
     * 确认时间
     */
    @ApiModelProperty("确认时间")
    private Date affirmTime;

    /**
     * 最后上报时间
     */
    @ApiModelProperty("最后上报时间")
    private Date lastReportTime;

    /**
     * 流程归档时间
     */
    @ApiModelProperty(value = "流程归档时间", required = true)
    private Date filingTime;

    /**
     * 流程实例id
     */
    @ApiModelProperty(value = "流程实例id", required = true)
    private String flowInstanceId;
    /**
     * 流程id
     */
    @ApiModelProperty(value = "流程id ", required = true)
    private String flowId;

    /**
     * 信息状态0:待处置，1：误报，2：处置中：3：已完成
     */
    @ApiModelProperty(value = "信息状态 0:待处置，2：误报，3：处置中：4：已完成 ", required = true)
    private Long state;

    /**
     * 点位编号，展示统计表格字段，
     * 故障上报次数根据此字段统计
     */
    @ApiModelProperty(value = "点位编号，展示统计表格字段， 故障上报次数根据此字段统计", required = true)
    private String pointSerialNumber;

    /**
     * 点位名称，统计点位字段
     */
    @ApiModelProperty(value = "点位名称，统计点位字段", required = true)
    private String pointName;

    /**
     * 点位位置，展示统计表格字段
     */
    @ApiModelProperty(value = "点位位置，展示统计表格字段", required = true)
    private String pointPlace;

    /**
     * 点位标识，展示统计表格字段
     */
    @ApiModelProperty(value = "点位标识，展示统计表格字段", required = true)
    private String pointMark;

    /**
     * 点位类型
     */
    @ApiModelProperty(value = "点位类型", required = true)
    private Integer pointType;


    /**
     * 点位经度
     */
    @ApiModelProperty(value = "点位经度")
    private BigDecimal pointLongitude;

    /**
     * 点位纬度
     */
    @ApiModelProperty(value = "点位纬度")
    private BigDecimal pointLatitude;

    /**
     * 点位末端经度
     */
    @ApiModelProperty(value = "点位末端经度")
    private BigDecimal pointLongitudeEnd;

    /**
     * 点位末端纬度
     */
    @ApiModelProperty(value = "点位末端纬度")
    private BigDecimal pointLatitudeEnd;
}
