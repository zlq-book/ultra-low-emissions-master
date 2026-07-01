package com.park.biz.domain.dto;

import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.DoubleUtil;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 传感器和阀门上报数据对象
 */
@Data
public class SensorAndValveReportDataDto {

    /**
     * 设备编号
     */
    private String deviceSerial;

    /**
     * 上报时间
     */
    private Date reportTime;

    public Date getReportTime() {
        if (reportTime != null) {
            return reportTime;
        }
        return DateUtils.getNowDate();
    }

    /**
     * 上报内容
     */
    private List<SensorAndValveReportDataContentDto> contentList;

    public static SensorDataDto convertToSensorDataDto(SensorReportDataDto data) {
        if (data == null) {
            return null;
        }
        SensorDataDto dto = new SensorDataDto();
        dto.setCreateTime(data.getReportTime());
        dto.setTimestamp(String.valueOf(data.getReportTime().getTime()));
        dto.setDeviceSerial(data.getDeviceSerial());
        data.getContentList().forEach(content -> {
            if(SensorUnitEnum.PH.getCode().equals(content.getSensorCode())){
                dto.setPh(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.EC.getCode().equals(content.getSensorCode())) {
                dto.setEc(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.TOTAL_PHOSPHOR.getCode().equals(content.getSensorCode())) {
                dto.setTotal_phosphor(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.TOTAL_CHROMIUM.getCode().equals(content.getSensorCode())) {
                dto.setTotal_chromium(DoubleUtil.rounding(content.getSensorValue()));
            }
        });

        return dto;
    }

}
