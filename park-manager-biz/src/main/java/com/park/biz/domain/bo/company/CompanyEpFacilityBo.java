package com.park.biz.domain.bo.company;

import java.math.BigDecimal;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业环保设施业务对象 company_ep_facility
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业环保设施业务对象")
public class CompanyEpFacilityBo extends BaseEntity {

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
     * 设施名称
     */
    @ApiModelProperty(value = "设施名称")
    private String facilityName;

    /**
     * 设施类别:1.废气处理设施,2.废水处理设施
     */
    @ApiModelProperty(value = "设施类别:1.废气处理设施,2.废水处理设施")
    private Integer facilityType;

    /**
     * 安装位置
     */
    @ApiModelProperty(value = "安装位置")
    private String facilityLocation;

    /**
     * 主要处理污染物
     */
    @ApiModelProperty(value = "主要处理污染物")
    private String pollutant;
    /**
     * 经度
     */
    @ApiModelProperty(value = "经度")
    private BigDecimal facilityLongitude;
    /**
     * 纬度
     */
    @ApiModelProperty(value = "纬度")
    private BigDecimal facilityLatitude;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
