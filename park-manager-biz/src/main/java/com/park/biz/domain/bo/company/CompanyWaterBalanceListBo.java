package com.park.biz.domain.bo.company;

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
@ApiModel("企业水平衡列表查询入参")
public class CompanyWaterBalanceListBo {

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

    @ApiModelProperty(value = "统计月份")
    private String recordMonth;

}
