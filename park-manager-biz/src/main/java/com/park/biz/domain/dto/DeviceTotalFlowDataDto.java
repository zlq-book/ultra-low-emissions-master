package com.park.biz.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.convert.ExcelTimestampConvert;
import com.park.common.enums.device.SensorUnitEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import java.time.Instant;
import java.util.Date;

/**
 * 传感器数据对象
 *
 *
 * 编辑插入influxdb中的数据
 */
@Data
@Measurement(name = "drain_sensor_history_data")
@ApiModel("传感器数据对象")
@ExcelIgnoreUnannotated
public class DeviceTotalFlowDataDto {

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
    @ExcelProperty(value = "时间", converter = ExcelTimestampConvert.class)
    private String timestamp;

    /**
     * 设备id
     *
     * tag = true 设置tag
     */
    @Column(name = "device_id", tag = true)
    @ApiModelProperty("设备id")
    private String deviceId;

    /**
     * 设备名称
     */
    @Column(name = "device_name", tag = true)
    @ApiModelProperty("设备名称")
    @ExcelProperty(value = "设备名称")
    private String deviceName;

    /**
     * 设备编号
     */
    @Column(name = "device_serial", tag = true)
    @ApiModelProperty("设备编号")
    @ExcelProperty(value = "设备编号")
    private String deviceSerial;

    /**
     * 累计流量
     */
    @Column(name = "total_rate")
    @ApiModelProperty("累计流量")
    @ExcelProperty(value = "累计流量")
    private Double total_rate;

    /**
     * 根据传感器编码获取值
     *
     * @param sensorCode
     * @return
     */
    public Double getValue(String sensorCode) {
        if(SensorUnitEnum.TOTAL_RATE.getCode().equals(sensorCode)){
            return getTotal_rate();
        }
        return null;
    }
}
