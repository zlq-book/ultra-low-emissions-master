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
 * 企业环保验收视图对象 company_ep_acceptance
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业环保验收视图对象")
@ExcelIgnoreUnannotated
public class CompanyEpAcceptanceVo {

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
     * 项目id
     */
	@ApiModelProperty("项目id")
	private Long projectId;

    /**
     * 项目名称
     */
	@ExcelProperty(value = "项目名称")
	@ApiModelProperty("项目名称")
	private String projectName;

    /**
     * 验收时间
     */
	@ExcelProperty(value = "验收时间")
	@ApiModelProperty("验收时间")
    @DateTimeFormat("yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date acceptanceDate;

    /**
     * 验收报告
     */
	@ApiModelProperty("验收报告")
	private String acceptanceReportFile;

    /**
     * 项目类型:1.新建,2.技改,3.扩建,4.改建
     */
    @ExcelProperty(value = "项目类型:新建,技改,扩建,改建", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_project_type")
    @ApiModelProperty("项目类型:1.新建,2.技改,3.扩建,4.改建")
    private Integer projectType;


}
