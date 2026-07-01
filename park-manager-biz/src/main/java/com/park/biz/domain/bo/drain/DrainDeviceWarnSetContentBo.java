package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BasePostBo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-设备预警设置内容入参")
public class DrainDeviceWarnSetContentBo extends BasePostBo {

    /**
     * 传感器编码
     */
    @NotNull
    @ApiModelProperty(value = "预警设置内容", required = true)
    private String sensorCode;

    /**
     * 传感器预警规则
     */
    @ApiModelProperty(value = "传感器预警规则")
    private Integer ruleType;

    /**
     * 传感器预警值最小值
     */
    @ApiModelProperty(value = "传感器预警值最小值")
    private BigDecimal sensorWarningMinValue;

    /**
     * 传感器预警值最大值
     */
    @ApiModelProperty(value = "传感器预警值最大值")
    private BigDecimal sensorWarningMaxValue;

}
