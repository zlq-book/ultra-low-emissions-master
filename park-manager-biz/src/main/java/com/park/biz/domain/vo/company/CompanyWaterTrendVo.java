package com.park.biz.domain.vo.company;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("企业水量趋势返参")
public class CompanyWaterTrendVo {

    @ApiModelProperty(value = "统计月份")
    private String recordMonth;

    @ApiModelProperty(value = "当月水量")
    private BigDecimal monthWaterVolume;

    @ApiModelProperty(value = "去年该月水量")
    private BigDecimal lastYearMonthWaterVolume;

    @ApiModelProperty(value = "历年该月水量均值")
    private BigDecimal monthWaterVolumeAvg;

}
