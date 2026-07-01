package com.park.biz.domain.bo.drain;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("智慧排水-传感器-查询最新值入参")
public class SensorDataLatestBo extends BaseEntity {

    @ApiModelProperty(value = "设备id")
    private Long deviceId;
}
