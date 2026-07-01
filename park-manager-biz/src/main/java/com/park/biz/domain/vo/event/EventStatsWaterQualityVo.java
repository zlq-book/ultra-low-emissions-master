package com.park.biz.domain.vo.event;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 水质类别数据统计视图对象 event_stats_water_quality
 *
 * @author biz
 * @date 2022-03-11
 */
@Data
@ApiModel("水质类别数据统计视图对象")
@ExcelIgnoreUnannotated
public class EventStatsWaterQualityVo extends BaseVo {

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
     * 站点名称
     */
	@ExcelProperty(value = "站点名称")
	@ApiModelProperty("站点名称")
	private String siteName;

    /**
     * 所属河道
     */
	@ExcelProperty(value = "所属河道")
	@ApiModelProperty("所属河道")
	private String riverName;

    /**
     * 水质类别
     */
	@ExcelProperty(value = "水质类别")
	@ApiModelProperty("水质类别")
	private Integer waterQualityLevel;


}
