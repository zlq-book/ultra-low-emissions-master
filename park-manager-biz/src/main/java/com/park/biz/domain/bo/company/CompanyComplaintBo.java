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
 * 企业信访投诉业务对象 company_complaint
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业信访投诉业务对象")
public class CompanyComplaintBo extends BaseEntity {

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
     * 污染类型
     */
    @ApiModelProperty(value = "污染类型")
    private String pollutionType;

    /**
     * 反映内容
     */
    @ApiModelProperty(value = "反映内容")
    private String complaintContent;

    /**
     * 信访日期
     */
    @ApiModelProperty(value = "信访日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date petitionDate;

    /**
     * 是否回复:0.否,1.是
     */
    @ApiModelProperty(value = "是否回复:0.否,1.是")
    private Integer isReply;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;

}
