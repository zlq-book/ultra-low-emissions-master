package com.park.biz.domain.dto;

import java.time.Instant;

import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import lombok.Data;

/**
 * 传感器统计对象
 */
@Data
@Measurement(name = "drain_sensor_history_data")
public class SensorMinMeanDto {

    /**
     * 时间
     */
    @TimeColumn
    @Column(name = "time")
    private Instant time;

    /**
     * 最小值
     */
    @Column(name = "min")
    private String min;

    /**
     * 平均值
     */
    @Column(name = "mean")
    private String mean;

}
