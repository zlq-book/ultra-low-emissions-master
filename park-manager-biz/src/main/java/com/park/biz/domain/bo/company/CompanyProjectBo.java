package com.park.biz.domain.bo.company;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业建设项目业务对象 company_project
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业建设项目业务对象")
public class CompanyProjectBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String companyName;

    /**
     * 项目名称
     */
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    /**
     * 项目类型:1.新建,2.技改,3.扩建,4.改建
     */
    @ApiModelProperty(value = "项目类型:1.新建,2.技改,3.扩建,4.改建")
    private Integer projectType;

    /**
     * 开始时间
     */
    @ApiModelProperty(value = "开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date startDate;

    /**
     * 完成时间
     */
    @ApiModelProperty(value = "完成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    /**
     * 生产区域
     */
    @ApiModelProperty(value = "生产区域")
    private String productionArea;

    /**
     * 审批单位
     */
    @ApiModelProperty(value = "审批单位")
    private String approveUnit;

    /**
     * 环评报告
     */
    @ApiModelProperty(value = "环评报告")
    private String hpReportFile;

    /**
     * 环评批复文件
     */
    @ApiModelProperty(value = "环评批复文件")
    private String hpApprovalFile;

    /**
     * 环保验收结果:1.通过,2.未通过
     */
    @ApiModelProperty(value = "环保验收结果:1.通过,2.未通过")
    private Integer hpAcceptanceResult;

    /**
     * 批复文号
     */
    @ApiModelProperty(value = "批复文号")
    private String approvalNo;

    /**
     * 批复时间
     */
    @ApiModelProperty(value = "批复时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date approvalDate;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
