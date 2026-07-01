package com.park.biz.domain.dto;

import lombok.Data;
import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import java.time.Instant;

/**
 * @ClassName CemsDto
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/30 15:30
 * @Version 1.0
 */
@Data
@Measurement(name = "dcs_history_data")
public class CemsDto {
    /**
     * 时间
     */
    @TimeColumn
    @Column(name = "time")
    private Instant time;

    @Column(name = "sensor_value")
    private String sensor_value;

    @Column(name = "create_time")
    private String create_time;

    @Column(name = "alias")
    private String alias;
}
