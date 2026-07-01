package com.park.biz.domain.vo.drain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.enums.device.SensorUnitEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
@ApiModel("传感器降雨量数据返参")
public class RainfallDataVo {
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
     * 设备id
     */
    @ApiModelProperty("设备id")
    private String deviceId;

    /**
     * 设备名称
     */
    @ApiModelProperty("设备名称")
    private String deviceName;

    /**
     * 设备编号
     */
    @ApiModelProperty("设备编号")
    private String deviceSerial;

    /**
     * 园区累计降雨量
     */
    @ApiModelProperty("园区累计降雨量")
    private Double park_rainfall;


    /**
     * 根据传感器编码获取值
     *
     * @param sensorCode
     * @return
     */
    public Double getValue(String sensorCode) {
        if (SensorUnitEnum.PARK_RAINFALL.getCode().equals(sensorCode)){
            return getPark_rainfall();
        }
        return null;
    }

    public String getTime() {
        Date date = new Date(Long.valueOf(timestamp));
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        String format = dateFormat.format(date);
        return format;
    }
}
