package com.park.biz.domain.vo.drain;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 智慧排水-传感器-排水设施智慧化感知抽象视图对象 drain_sensor
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@ApiModel("智慧排水-传感器-排水设施智慧化感知抽象视图对象")
@ExcelIgnoreUnannotated
public class DrainSensorVo {

	private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
	@ExcelProperty(value = "主建")
	@ApiModelProperty("主建")
	private Long id;

    /**
     * 设备id
     */
    @ExcelProperty(value = "设备id")
    @ApiModelProperty("设备id")
    private Long deviceId;

    /**
     * 传感器id
     */
    @ApiModelProperty("传感器id")
    private String sensorId;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    @ApiModelProperty("设备名称")
    private String deviceName;

    /**
     * 传感器名称
     */
	@ExcelProperty(value = "传感器名称")
	@ApiModelProperty("传感器名称")
	private String sensorName;

    /**
     * 传感器编码
     */
    @ExcelProperty(value = "传感器编码")
    @ApiModelProperty("传感器编码")
    private String sensorCode;

    /**
     * 传感器最新值
     */
	@ExcelProperty(value = "传感器最新值")
	@ApiModelProperty("传感器最新值")
	private BigDecimal sensorLatestValue;

    /**
     * 传感器预警值最小值
     */
    @ExcelProperty(value = "传感器预警值最小值")
    @ApiModelProperty("传感器预警值最小值")
    private BigDecimal sensorWarningMinValue;
    /**
     * 传感器预警值最大值
     */
    @ExcelProperty(value = "传感器预警值最大值")
    @ApiModelProperty("传感器预警值最大值")
    private BigDecimal sensorWarningMaxValue;

    /**
     * 传感器单位
     */
	@ExcelProperty(value = "传感器单位")
	@ApiModelProperty("传感器单位")
	private String sensorUnit;

    /**
     * 预警规则
     */
    @ApiModelProperty("预警规则")
    private Integer ruleType;


    /**
     * 预警内容
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @ApiModelProperty("预警内容")
    private String rule;
}
