package com.park.biz.domain.vo.cockpit;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * 设备概况统计
 */
@Accessors(chain = true)
@Getter
@Setter
public class DeviceNumResponse {
    @ApiModelProperty("雨水管网长度")
    private BigDecimal rainPipe;
    @ApiModelProperty("污水管网长度")
    private BigDecimal wastePipe;
    @ApiModelProperty("雨水排口")
    private Integer rainOutlet;
    @ApiModelProperty("污水排口")
    private Integer wasteOutlet;
    @ApiModelProperty("雨水井")
    private Integer waterWellCount;
    @ApiModelProperty("污水井")
    private Integer sewageWellCount;
}
