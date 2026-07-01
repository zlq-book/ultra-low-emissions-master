package com.park.biz.domain.dto;

import java.time.Instant;
import java.util.Date;

import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 传感器报警记录对象
 */
@Data
@Measurement(name = "drain_sensor_warn_record")
@ApiModel("传感器报警记录对象")
public class SensorWarnRecordDto {

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 时间
     */
    @TimeColumn
    @Column(name = "time")
    @ApiModelProperty("时间")
    private Instant time;

    /**
     * 时间戳
     */
    @Column(name = "timestamp")
    @ApiModelProperty("时间戳")
    private String timestamp;

    /**
     * 报警id
     */
    @Column(name = "warn_id", tag = true)
    @ApiModelProperty("报警id")
    private String warnId;

    /**
     * 设备id
     */
    @Column(name = "device_id", tag = true)
    @ApiModelProperty("设备id")
    private String deviceId;

    /**
     * 设备类型
     */
    @Column(name = "device_type", tag = true)
    private String deviceType;

    /**
     * 设备编号
     */
    @Column(name = "device_serial", tag = true)
    @ApiModelProperty("设备编号")
    private String deviceSerial;

    /**
     * 传感器id
     */
    @Column(name = "sensor_id", tag = true)
    @ApiModelProperty("传感器id")
    private String sensorId;

    /**
     * 传感器名称
     */
    @Column(name = "sensor_name", tag = true)
    @ApiModelProperty("传感器名称")
    private String sensorName;

    /**
     * 上报时间(时间戳)
     */
    @Column(name = "report_time")
    @ApiModelProperty("上报时间(时间戳)")
    private String reportTime;

    /**
     * 指标值
     */
    @Column(name = "sensor_value")
    @ApiModelProperty("指标值")
    private Double sensorValue;

}
