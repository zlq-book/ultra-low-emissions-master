package com.park.biz.domain.bo.drain;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("设备阀门开关入参")
public class DeviceSwitchEmValveBo {

    @NotEmpty(message = "设备序列号不能为空")
    @ApiModelProperty(value = "设备序列号", required = true)
    private String deviceSerial;

    @NotEmpty(message = "状态不能为空")
    @ApiModelProperty(value = "状态:0.关,1.开", required = true)
    private String status;

}
