package com.park.biz.domain.bo.company;

import java.math.BigDecimal;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业排水许可业务对象 company_drain_license
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业排水许可业务对象")
public class CompanyDrainLicenseBo extends BaseEntity {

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
    private String issuanceDate;

    /**
     * 有效期开始时间
     */
    @ApiModelProperty(value = "有效期开始时间")
    private String validStartDate;

    /**
     * 有效期结束时间
     */
    @ApiModelProperty(value = "有效期结束时间")
    private String validEndDate;

    /**
     * 排水去向
     */
    @ApiModelProperty(value = "排水去向")
    private String drainWhere;

    /**
     * 排水量（m³/日）
     */
    @ApiModelProperty(value = "排水量（m³/日）")
    private BigDecimal drainSize;

    /**
     * 排水许可证
     */
    @ApiModelProperty(value = "排水许可证")
    private String licenseFile;

    /**
     * 管网平面图
     */
    @ApiModelProperty(value = "管网平面图")
    private String pipeNetworkImg;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
