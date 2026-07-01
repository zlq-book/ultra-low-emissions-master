package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("智慧设备-传感器单位返参")
@ExcelIgnoreUnannotated
public class SensorUnitVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @ApiModelProperty("主建")
    private Long id;

    @ApiModelProperty(value = "传感器编码")
    private String sensorCode;

    @ApiModelProperty(value = "传感器名称")
    private String sensorName;

    @ApiModelProperty(value = "传感器单位")
    private String sensorUnit;

}
