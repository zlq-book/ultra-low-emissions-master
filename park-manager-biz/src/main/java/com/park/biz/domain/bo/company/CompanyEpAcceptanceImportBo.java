package com.park.biz.domain.bo.company;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业环保验收视图对象 company_ep_acceptance
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业环保验收导入对象")
@ExcelIgnoreUnannotated
public class CompanyEpAcceptanceImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 项目名称
     */
	@ExcelProperty(value = "项目名称")
	@ApiModelProperty("项目名称")
    @NotNull(message = "项目名称不能为空")
	private String projectName;

    /**
     * 验收时间
     */
	@ExcelProperty(value = "验收时间:yyyy-MM-dd")
	@ApiModelProperty("验收时间")
    @DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "验收时间不能为空")
	private Date acceptanceDate;

}
