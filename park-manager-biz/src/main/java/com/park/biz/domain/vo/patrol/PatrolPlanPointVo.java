package com.park.biz.domain.vo.patrol;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 巡检计划点位视图对象 patrol_plan_point
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@ApiModel("巡检计划点位视图对象")
@ExcelIgnoreUnannotated
public class PatrolPlanPointVo {

	private static final long serialVersionUID = 1L;

    /**
     * id
     */
	@ExcelProperty(value = "id")
	@ApiModelProperty("id")
	private Long id;

    /**
     * 计划id
     */
	@ExcelProperty(value = "计划id")
	@ApiModelProperty("计划id")
	private Long planId;

    /**
     * 计划名称
     */
	@ExcelProperty(value = "计划名称")
	@ApiModelProperty("计划名称")
	private String planName;

    /**
     * 计划编号
     */
	@ExcelProperty(value = "计划编号")
	@ApiModelProperty("计划编号")
	private String planNo;

    /**
     * 点位id
     */
	@ExcelProperty(value = "点位id")
	@ApiModelProperty("点位id")
	private Long pointId;

    /**
     * 点位类型
     */
	@ExcelProperty(value = "点位类型")
	@ApiModelProperty("点位类型")
	private Integer pointType;


}
