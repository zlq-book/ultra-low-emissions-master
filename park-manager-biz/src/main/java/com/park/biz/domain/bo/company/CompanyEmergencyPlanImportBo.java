package com.park.biz.domain.bo.company;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("企业应急预案导入对象")
@ExcelIgnoreUnannotated
public class CompanyEmergencyPlanImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 备案时间
     */
	@ExcelProperty(value = "备案时间:yyyy-MM-dd")
	@ApiModelProperty("备案时间")
    @DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "备案时间不能为空")
	private Date planDate;

    /**
     * 备案号
     */
	@ExcelProperty(value = "备案号")
	@ApiModelProperty("备案号")
    @NotNull(message = "备案号不能为空")
	private String planNo;


}
