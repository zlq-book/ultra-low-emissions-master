package com.park.biz.domain.dto;

import lombok.Data;

/**
 * 传感器和阀门上报数据内容对象
 */
@Data
public class SensorAndValveReportDataContentDto {

    /**
     * 传感器编码
     */
    private String sensorCode;

    /**
     * 传感器名称
     */
    private String sensorName;

    /**
     * 传感器id
     */
    private String sensorId;

    /**
     * 上报数据
     */
    private Double sensorValue;

    public SensorAndValveReportDataContentDto() {
    }

    public SensorAndValveReportDataContentDto(String sensorCode, String sensorName, String sensorId, Double sensorValue) {
        this.sensorCode = sensorCode;
        this.sensorName = sensorName;
        this.sensorValue = sensorValue;
        this.sensorId = sensorId;
    }
}
