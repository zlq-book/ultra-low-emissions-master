package com.park.biz.domain.vo.event;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 传感器报警数据统计视图对象 event_stats_warn_sensor
 *
 * @author biz
 * @date 2022-03-11
 */
@Data
@ApiModel("传感器报警数据统计视图对象")
@ExcelIgnoreUnannotated
public class EventStatsWarnSensorVo extends BaseVo {

	private static final long serialVersionUID = 1L;

    /**
     * id
     */
	@ExcelProperty(value = "id")
	@ApiModelProperty("id")
	private Long id;

    /**
     * 统计id
     */
	@ExcelProperty(value = "统计id")
	@ApiModelProperty("统计id")
	private Long statsId;

    /**
     * 月份
     */
	@ExcelProperty(value = "月份")
	@ApiModelProperty("月份")
	private String statsMonth;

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
     * 上月报警数
     */
	@ExcelProperty(value = "上月报警数")
	@ApiModelProperty("上月报警数")
	private Integer firstMonthWarnCount;

    /**
     * 本月报警数
     */
	@ExcelProperty(value = "本月报警数")
	@ApiModelProperty("本月报警数")
	private Integer warnCount;


}
