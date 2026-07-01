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
 * 企业排污许可视图对象 company_sewage_license
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业排污许可导入对象")
@ExcelIgnoreUnannotated
public class CompanySewageLicenseImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 许可证编号
     */
	@ExcelProperty(value = "许可证编号")
	@ApiModelProperty("许可证编号")
    @NotNull(message = "许可证编号不能为空")
	private String licenseNo;

    /**
     * 发证时间
     */
	@ExcelProperty(value = "发证时间:yyyy-MM-dd")
	@ApiModelProperty("发证时间")
    @DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "发证时间不能为空")
	private Date issuanceDate;

    /**
     * 有效期开始时间
     */
	@ExcelProperty(value = "有效期开始时间:yyyy-MM-dd")
	@ApiModelProperty("有效期开始时间")
    @DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "有效期开始时间不能为空")
	private Date validStartDate;

    /**
     * 有效期结束时间
     */
	@ExcelProperty(value = "有效期结束时间:yyyy-MM-dd")
	@ApiModelProperty("有效期结束时间")
    @DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "有效期结束时间不能为空")
	private Date validEndDate;


}
