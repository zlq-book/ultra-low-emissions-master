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
 * 企业环保验收业务对象 company_ep_acceptance
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业环保验收业务对象")
public class CompanyEpAcceptanceBo extends BaseEntity {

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
     * 项目id
     */
    @ApiModelProperty(value = "项目id")
    private Long projectId;

    /**
     * 项目名称
     */
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    /**
     * 验收时间
     */
    @ApiModelProperty(value = "验收时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date acceptanceDate;

    /**
     * 验收报告
     */
    @ApiModelProperty(value = "验收报告")
    private String acceptanceReportFile;


    /**
     * 企业信用代码
     */
    private String companyCreditCode;

}
