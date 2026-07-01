package com.park.biz.domain.bo.drain;

import java.util.List;

import javax.validation.constraints.NotEmpty;

import com.park.common.core.domain.BasePostBo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-设备报警设置入参")
public class DrainDeviceAlarmSetBo extends BasePostBo {

    @NotEmpty(message = "传感器报警设置不能为空")
    @ApiModelProperty(value = "传感器报警设置",required = true)
    private List<DrainSensorAlarmSetBo> sensorAlarmSetBoList;

}
