package com.park.biz.domain.vo.patrol;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 巡检公司人员视图对象 patrol_staff
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@ApiModel("巡检公司人员视图对象")
@ExcelIgnoreUnannotated
public class PatrolStaffVo {

	private static final long serialVersionUID = 1L;

    /**
     * id
     */
	@ExcelProperty(value = "id")
	@ApiModelProperty("id")
	private Long id;

    /**
     * 关联企业id
     */
	@ExcelProperty(value = "关联企业id")
	@ApiModelProperty("关联企业id")
	private Long companyId;

    /**
     * 巡检公司id
     */
	@ExcelProperty(value = "巡检公司id")
	@ApiModelProperty("巡检公司id")
	private Long patrolCompanyId;

    /**
     * 巡检公司名称
     */
	@ExcelProperty(value = "巡检公司名称")
	@ApiModelProperty("巡检公司名称")
	private String patrolCompanyName;

    /**
     * 人员类型:1.管理员,2.巡检人员
     */
	@ExcelProperty(value = "人员类型:1.管理员,2.巡检人员")
	@ApiModelProperty("人员类型:1.管理员,2.巡检人员")
	private Integer staffType;

    /**
     * 系统用户id
     */
	@ExcelProperty(value = "系统用户id")
	@ApiModelProperty("系统用户id")
	private Long sysUserId;


}
