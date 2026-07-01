package com.park.biz.domain.bo.company;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业建设项目视图对象 company_project
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业建设项目导入对象")
@ExcelIgnoreUnannotated
public class CompanyProjectImportBo {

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
     * 项目类型:1.新建,2.技改,3.扩建,4.改建
     */
	@ExcelProperty(value = "项目类型:新建,技改,扩建,改建", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_project_type")
	@ApiModelProperty("项目类型:1.新建,2.技改,3.扩建,4.改建")
    @NotNull(message = "项目类型不能为空")
	private Integer projectType;


    /**
     * 生产区域
     */
	@ExcelProperty(value = "生产区域")
	@ApiModelProperty("生产区域")
	private String productionArea;

    /**
     * 审批单位
     */
	@ExcelProperty(value = "审批单位")
	@ApiModelProperty("审批单位")
    @NotNull(message = "审批单位不能为空")
	private String approveUnit;

    /**
     * 批复文号
     */
	@ExcelProperty(value = "批复文号")
	@ApiModelProperty("批复文号")
    @NotNull(message = "批复文号不能为空")
	private String approvalNo;

    /**
     * 批复时间
     */
	@ExcelProperty(value = "批复时间:yyyy-MM-dd")
	@ApiModelProperty("批复时间")
    @DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "批复时间不能为空")
	private Date approvalDate;


}
