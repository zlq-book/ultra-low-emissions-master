package com.park.biz.domain.dto;

import java.time.Instant;

import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import lombok.Data;

/**
 * 传感器计数对象
 */
@Data
@Measurement(name = "drain_sensor_history_data")
public class SensorCountDto {

    /**
     * 时间
     */
    @TimeColumn
    @Column(name = "time")
    private Instant time;

    /**
     * 数量
     */
    @Column(name = "count")
    private String count;

}
