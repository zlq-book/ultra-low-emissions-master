package com.park.biz.domain.bo.company;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("企业水平衡测算入参")
public class CompanyWaterBalanceCalculateBo {

    @ApiModelProperty(value = "企业id")
    private Long companyId;

    @ApiModelProperty(value = "统计月份")
    private String recordMonth;

    @ApiModelProperty(value = "是否触发报警")
    private Boolean isAlarm = false;

}
