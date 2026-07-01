package com.park.biz.domain.vo.company;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("企业水平衡测算返参")
public class CompanyWaterBalanceCalculateVo {

    @ApiModelProperty(value = "企业id")
    private Long companyId;

    @ApiModelProperty("企业名称")
    private String companyName;

    @ApiModelProperty(value = "统计月份")
    private String recordMonth;

    @ApiModelProperty(value = "水平衡比")
    private BigDecimal waterBalance;

    @ApiModelProperty(value = "是否异常:0.否,1.是")
    private Integer isAbnormal;

}
