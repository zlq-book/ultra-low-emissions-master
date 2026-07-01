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
 * 企业应急预案业务对象 company_emergency_plan
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业应急预案业务对象")
public class CompanyEmergencyPlanBo extends BaseEntity {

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
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date planDate;

    /**
     * 备案号
     */
    @ApiModelProperty(value = "备案号")
    private String planNo;

    /**
     * 应急预案
     */
    @ApiModelProperty(value = "应急预案")
    private String planFile;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
