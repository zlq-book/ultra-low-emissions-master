package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("智慧排水-传感器报警设置入参")
public class DrainSensorAlarmSetBo {

    @ApiModelProperty(value = "传感器名称")
    private String sensorName;

    @ApiModelProperty("传感器预警值最小值")
    private BigDecimal sensorWarningMinValue;

    @ApiModelProperty("传感器预警值最大值")
    private BigDecimal sensorWarningMaxValue;

    /**
     * 预警规则
     */
    @ApiModelProperty("预警规则")
    private Integer ruleType;

    /**
     * 预警内容
     */
    @ApiModelProperty("预警内容")
    private String rule;
}
