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
 * 问题上报视图对象 fl_report_info
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Data
@ApiModel("问题上报视图对象")
@ExcelIgnoreUnannotated
public class FlReportInfoVo {

	private static final long serialVersionUID = 1L;

    /**
     *
     */
	@ExcelProperty(value = "")
	@ApiModelProperty("")
	private Long id;

    /**
     * 问题位置
     */
	@ExcelProperty(value = "问题位置")
	@ApiModelProperty("问题位置")
	private String problemPlace;

    /**
     * 问题类型
    1:巡检异常
    2:监管上报
     */
	@ExcelProperty(value = "问题类型 1:巡检异常 2:监管上报")
	@ApiModelProperty("问题类型 1:巡检异常 2:监管上报")
	private Long problemType;

    /**
     * 问题描述
     */
	@ExcelProperty(value = "问题描述")
	@ApiModelProperty("问题描述")
	private String problemDescribe;

    /**
     * 图片，多张图片逗号分隔
     */
	@ExcelProperty(value = "图片，多张图片逗号分隔 ")
	@ApiModelProperty("图片，多张图片逗号分隔 ")
	private String image;

    /**
     * 上报用户
     */
	@ExcelProperty(value = "上报用户")
	@ApiModelProperty("上报用户")
	private Long reportId;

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
     * 流程归档时间
     */
	@ExcelProperty(value = "流程归档时间")
	@ApiModelProperty("流程归档时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date filingTime;

    /**
     * 信息状态
0:待处置，1：误报，2：处置中：3：已完成
     */
	@ExcelProperty(value = "信息状态 0:待处置，2：误报，3：处置中：4：已完成 ")
	@ApiModelProperty("信息状态 0:待处置，2：误报，3：处置中：4：已完成 ")
	private Long state;

    /**
     * 数据来源表
     */
    @ExcelProperty(value = "数据来源表 ")
    @ApiModelProperty("数据来源表")
    private Long tableType;

    /**
     * 问题来源
     */
    @ExcelProperty(value = "问题来源 ")
    @ApiModelProperty("问题来源")
    private Long problemSource;

    /**
     * 表数据id
     */
    @ExcelProperty(value = "表数据id ")
    @ApiModelProperty("表数据id")
    private Long tableId;

    /**
     * 点位来源表
     */
    @ExcelProperty(value = "点位来源表 ")
    @ApiModelProperty("点位来源表")
    private Long type;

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
     * 流程id
     */
	@ExcelProperty(value = "流程id")
	@ApiModelProperty("流程id")
	private String flowId;

    /**
     * 流程实例id
     */
	@ExcelProperty(value = "流程实例id")
	@ApiModelProperty("流程实例id")
	private String flowInstanceId;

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
