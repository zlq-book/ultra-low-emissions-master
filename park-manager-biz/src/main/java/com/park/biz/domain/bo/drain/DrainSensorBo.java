package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智慧排水-传感器-排水设施智慧化感知抽象业务对象 drain_sensor
 *
 * @author yz
 * @date 2022-01-05
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-传感器-排水设施智慧化感知抽象业务对象")
public class DrainSensorBo extends BaseEntity {

    /**
     * 主建
     */
    @ApiModelProperty(value = "主建", required = true)
    @NotNull(message = "主建不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 传感器名称-
     */
    @ApiModelProperty(value = "传感器名称-", required = true)
    @NotBlank(message = "传感器名称-不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sensorName;

    /**
     * 传感器最新值
     */
    @ApiModelProperty(value = "传感器最新值", required = true)
    @NotNull(message = "传感器最新值不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal sensorLatestValue;

    /**
     * 传感器预警值
     */
    @ApiModelProperty(value = "传感器预警值", required = true)
    @NotNull(message = "传感器预警值不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal sensorWarningValue;

    /**
     * 传感器单位
     */
    @ApiModelProperty(value = "传感器单位", required = true)
    @NotBlank(message = "传感器单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sensorUnit;


}
