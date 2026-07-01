package com.park.activiti.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel("设备告警")
@AllArgsConstructor
public class ActivitiNameValue {

    @ApiModelProperty("统计纬度")
    private String name;

    @ApiModelProperty("统计数值")
    private BigDecimal value;
}
