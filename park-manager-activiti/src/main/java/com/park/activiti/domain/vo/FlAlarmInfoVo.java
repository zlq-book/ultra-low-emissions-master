package com.park.activiti.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 告警信息视图对象 fl_alarm_info
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Data
@ApiModel("告警信息视图对象")
@ExcelIgnoreUnannotated
public class FlAlarmInfoVo {

	private static final long serialVersionUID = 1L;

    /**
     *
     */
	@ExcelProperty(value = "")
	@ApiModelProperty("")
	private Long id;

    /**
     * 报警内容
     */
	@ExcelProperty(value = "报警内容")
	@ApiModelProperty("报警内容")
	private String alarmContent;

    /**
     * 数据类型:1.设备,2.管网档案
     */
    @ApiModelProperty("数据类型:1.设备,2.管网档案")
    private Integer dataType;

    /**
     * 数据id
     */
	@ExcelProperty(value = "数据id")
	@ApiModelProperty("数据id")
	private Long deviceId;

    /**
     * 设备名称（列表展示）
     */
	@ExcelProperty(value = "设备名称")
	@ApiModelProperty("设备名称")
	private String deviceName;

    /**
     * 序列号（列表展示）
     */
	@ExcelProperty(value = "序列号")
	@ApiModelProperty("序列号")
	private String serialNumber;

    /**
     * 设备类型（列表展示）
     */
	@ExcelProperty(value = "设备类型")
	@ApiModelProperty("设备类型")
	private Long deviceType;

    /**
     * 设备类型str
     */
    @ApiModelProperty("设备类型str")
    private String deviceTypeStr;

    /**
     * 设备位置（列表展示）
     */
	@ExcelProperty(value = "设备位置")
	@ApiModelProperty("设备位置")
	private String devicePlace;

    /**
     * 预警单位
     */
	@ExcelProperty(value = "预警单位")
	@ApiModelProperty("预警单位")
	private String sensor;

    /**
     * 报警数值
     */
	@ExcelProperty(value = "报警数值")
	@ApiModelProperty("报警数值")
	private String alarmData;

    /**
     * 报警问题
     */
    @ExcelProperty(value = "报警问题")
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
    @ExcelProperty(value = "报警次数")
    @ApiModelProperty("报警次数")
    private Long alarmSize;

    /**
     * 上报时间
     */
	@ExcelProperty(value = "上报时间")
	@ApiModelProperty("上报时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reportTime;

    /**
     * 确认时间
     */
    @ApiModelProperty("确认时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date affirmTime;

    /**
     * 最后上报时间
     */
    @ExcelProperty(value = "最后上报时间")
    @ApiModelProperty("最后上报时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastReportTime;

    /**
     * 流程归档时间
     */
	@ExcelProperty(value = "流程归档时间")
	@ApiModelProperty("流程归档时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date filingTime;

    /**
     * 流程实例id
     */
	@ExcelProperty(value = "流程实例id")
	@ApiModelProperty("流程实例id")
	private String flowInstanceId;

    /**
     * 流程id

     */
	@ExcelProperty(value = "流程id ")
	@ApiModelProperty("流程id ")
	private String flowId;

    /**
     * 信息状态0:待处置，1：误报，2：处置中：3：已完成
     */
	@ExcelProperty(value = "信息状态0:待处置，1：误报，2：处置中：3：已完成")
	@ApiModelProperty("信息状态0:待处置，1：误报，2：处置中：3：已完成 ")
	private Long state;

    /**
     * 处置状态
     */
    @ApiModelProperty("处置状态")
    private String handleStr;

    /**
     * 点位编号，展示统计表格字段，
故障上报次数根据此字段统计
     */
	@ExcelProperty(value = "点位编号，展示统计表格字段， 故障上报次数根据此字段统计")
	@ApiModelProperty("点位编号，展示统计表格字段， 故障上报次数根据此字段统计")
	private String pointSerialNumber;

    /**
     * 点位名称，统计点位字段
     */
	@ExcelProperty(value = "点位名称，统计点位字段")
	@ApiModelProperty("点位名称，统计点位字段")
	private String pointName;

    /**
     * 点位位置，展示统计表格字段
     */
	@ExcelProperty(value = "点位位置，展示统计表格字段")
	@ApiModelProperty("点位位置，展示统计表格字段")
	private String pointPlace;

    /**
     * 点位标识，展示统计表格字段
     */
    @ExcelProperty(value = "点位类型，展示统计表格字段")
    @ApiModelProperty(value = "点位标识，展示统计表格字段")
    private String pointMark;

    /**
     * 点位类型
     */
    @ExcelProperty(value = "点位类型")
    @ApiModelProperty(value = "点位类型")
    private Integer pointType;

    /**
     * 点位经度
     */
    @ExcelProperty(value = "点位经度")
    @ApiModelProperty(value = "点位经度")
    private BigDecimal pointLongitude;

    /**
     * 点位纬度
     */
    @ExcelProperty(value = "点位纬度")
    @ApiModelProperty(value = "点位纬度")
    private BigDecimal pointLatitude;

    /**
     * 点位末端经度
     */
    @ExcelProperty(value = "点位末端经度")
    @ApiModelProperty(value = "点位末端经度")
    private BigDecimal pointLongitudeEnd;

    /**
     * 点位末端纬度
     */
    @ExcelProperty(value = "点位末端纬度")
    @ApiModelProperty(value = "点位末端纬度")
    private BigDecimal pointLatitudeEnd;

}
