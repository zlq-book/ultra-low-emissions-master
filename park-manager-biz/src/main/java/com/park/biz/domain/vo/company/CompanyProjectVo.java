package com.park.biz.domain.vo.company;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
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
@ApiModel("企业建设项目视图对象")
@ExcelIgnoreUnannotated
public class CompanyProjectVo {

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
     * 项目名称
     */
	@ExcelProperty(value = "项目名称")
	@ApiModelProperty("项目名称")
	private String projectName;

    /**
     * 项目类型:1.新建,2.技改,3.扩建,4.改建
     */
    @ExcelProperty(value = "项目类型:新建,技改,扩建,改建", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_project_type")
    @ApiModelProperty("项目类型:1.新建,2.技改,3.扩建,4.改建")
	private Integer projectType;

    /**
     * 开始时间
     */
	@ApiModelProperty("开始时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startDate;

    /**
     * 完成时间
     */
	@ApiModelProperty("完成时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endDate;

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
	private String approveUnit;

    /**
     * 环评报告
     */
	@ApiModelProperty("环评报告")
	private String hpReportFile;

    /**
     * 环评批复文件
     */
	@ApiModelProperty("环评批复文件")
	private String hpApprovalFile;

    /**
     * 环保验收结果:1.通过,2.未通过
     */
	@ApiModelProperty("环保验收结果:1.通过,2.未通过")
	private Integer hpAcceptanceResult;

    /**
     * 批复文号
     */
	@ExcelProperty(value = "批复文号")
	@ApiModelProperty("批复文号")
	private String approvalNo;

    /**
     * 批复时间
     */
	@ExcelProperty(value = "批复时间")
	@ApiModelProperty("批复时间")
    @DateTimeFormat("yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date approvalDate;


}
