package com.park.biz.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

/**
 * 传感器平均值分组对象(降雨量)
 */
@Data
@Measurement(name = "drain_sensor_history_data")
@ApiModel("传感器平均值分组对象(降雨量)")
public class RainfallMeanGroupDataDto {

    /**
     * 时间
     */
    @TimeColumn
    @Column(name = "time")
    @ApiModelProperty("时间")
    private String time;

    /**
     * 园区累计降雨量
     */
    @Column(name = "avg_park_rainfall")
    @ApiModelProperty("园区累计降雨量")
    private Double park_rainfall;
}
