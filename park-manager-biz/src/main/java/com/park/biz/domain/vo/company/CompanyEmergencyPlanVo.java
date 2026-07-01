package com.park.biz.domain.vo.company;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业应急预案视图对象 company_emergency_plan
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业应急预案视图对象")
@ExcelIgnoreUnannotated
public class CompanyEmergencyPlanVo {

	private static final long serialVersionUID = 1L;

    /**
     * id
     */
	@ApiModelProperty("id")
	private Long id;

    /**
     * 企业id
     */
	@ApiModelProperty("企业id")
	private Long companyId;

    /**
     * 企业名称
     */
	@ExcelProperty(value = "企业名称")
	@ApiModelProperty("企业名称")
	private String companyName;

    /**
     * 备案时间
     */
	@ExcelProperty(value = "备案时间")
	@ApiModelProperty("备案时间")
    @DateTimeFormat("yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date planDate;

    /**
     * 备案号
     */
	@ExcelProperty(value = "备案号")
	@ApiModelProperty("备案号")
	private String planNo;

    /**
     * 应急预案
     */
	@ApiModelProperty("应急预案")
	private String planFile;


}
