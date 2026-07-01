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
 * 企业排污许可业务对象 company_sewage_license
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业排污许可业务对象")
public class CompanySewageLicenseBo extends BaseEntity {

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
     * 许可证编号
     */
    @ApiModelProperty(value = "许可证编号")
    private String licenseNo;

    /**
     * 发证时间
     */
    @ApiModelProperty(value = "发证时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date issuanceDate;

    /**
     * 有效期开始时间
     */
    @ApiModelProperty(value = "有效期开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date validStartDate;

    /**
     * 有效期结束时间
     */
    @ApiModelProperty(value = "有效期结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date validEndDate;

    /**
     * 许可证正本
     */
    @ApiModelProperty(value = "许可证正本")
    private String licenseOriginalFile;

    /**
     * 许可证副本
     */
    @ApiModelProperty(value = "许可证副本")
    private String licenseCopyFile;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
