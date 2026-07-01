package com.park.biz.domain.vo.cockpit;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@ApiModel("统计数据返参")
@AllArgsConstructor
public class NameValue {

    @ApiModelProperty("统计纬度")
    private String name;

    @ApiModelProperty("统计数值")
    private BigDecimal value;
}
