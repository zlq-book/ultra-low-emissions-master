package com.park.biz.domain.bo.company;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业水平衡业务对象 company_water_balance
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@ApiModel("企业水平衡编辑对象")
public class CompanyWaterBalanceEditBo {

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
     * 水平衡最小值
     */
    @ApiModelProperty(value = "水平衡最小值")
    private BigDecimal waterBalanceMin;

    /**
     * 水平衡最大值
     */
    @ApiModelProperty(value = "水平衡最大值")
    private BigDecimal waterBalanceMax;


}
