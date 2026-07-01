package com.park.biz.domain.dto;

import lombok.Data;

/**
 * 传感器上报数据内容对象
 */
@Data
public class SensorReportDataContentDto {

    /**
     * 传感器编码
     */
    private String sensorCode;

    /**
     * 传感器名称
     */
    private String sensorName;

    /**
     * 上报数据
     */
    private Double sensorValue;

    public SensorReportDataContentDto() {
    }

    public SensorReportDataContentDto(String sensorCode, String sensorName, Double sensorValue) {
        this.sensorCode = sensorCode;
        this.sensorName = sensorName;
        this.sensorValue = sensorValue;
    }
}
