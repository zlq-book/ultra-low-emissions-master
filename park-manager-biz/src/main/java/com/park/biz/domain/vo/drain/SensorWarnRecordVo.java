package com.park.biz.domain.vo.drain;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 传感器报警记录对象
 */
@Data
@ApiModel("传感器报警记录返参")
public class SensorWarnRecordVo {

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 时间
     */
    @ApiModelProperty("时间")
    private String time;

    /**
     * 时间戳
     */
    @ApiModelProperty("时间戳")
    private String timestamp;

    /**
     * 报警id
     */
    @ApiModelProperty("报警id")
    private String warnId;

    /**
     * 设备id
     */
    @ApiModelProperty("设备id")
    private String deviceId;

    /**
     * 设备类型
     */
    private String deviceType;

    /**
     * 设备编号
     */
    @ApiModelProperty("设备编号")
    private String deviceSerial;

    /**
     * 传感器id
     */
    @ApiModelProperty("传感器id")
    private String sensorId;

    /**
     * 传感器名称
     */
    @ApiModelProperty("传感器名称")
    private String sensorName;

    /**
     * 上报时间(时间戳)
     */
    @ApiModelProperty("上报时间(时间戳)")
    private String reportTime;

    /**
     * 指标值
     */
    @ApiModelProperty("指标值")
    private Double sensorValue;

    public String getTime() {
        Date date = new Date(Long.valueOf(timestamp));
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        String format = dateFormat.format(date);
        return format;
    }

}
