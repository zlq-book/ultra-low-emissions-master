package com.park.biz.third.gmhj.req;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class RainOutletDataReportReq {

    /*
     * 终端编号
     * */
    private String deviceId;

    /*
     * 测点编号
     * */
    private Long monitoringId;

    /*
     * 测点名称
     * */
    private String monitoringName;

    /*
     * 监测值
     * */
    private BigDecimal value;

    /*
     * 采样时间 (格式:`yyyy-MM-dd HH:mm:ss`)
     * */
    private String dataTime;

    /*
     * 检测指标ID
     * */
    private Long monitoringIndexId;


    public static SensorReportDataDto convertToSensorReportDataDto(RainOutletDataReportReq req) {
        if (req == null) {
            return null;
        }
        SensorReportDataDto dto = new SensorReportDataDto();
        String deviceSerial = req.getDeviceId();
        Date reportTime = DateUtils.parseDate(req.getDataTime());
        dto.setDeviceSerial(deviceSerial);
        dto.setReportTime(reportTime);
        List<SensorAndValveReportDataContentDto> contentList = new ArrayList<>();
        String v = req.getValue().toString();
        String name = req.getMonitoringName();

        if (SensorUnitEnum.EC.getName().equals(name)) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.EC.getCode(), SensorUnitEnum.EC.getName(),null, Double.valueOf(v)));
        }
        if (SensorUnitEnum.WALE.getName().equals(name)) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.WALE.getCode(), SensorUnitEnum.WALE.getName(), null, Double.valueOf(v)));
        }
        if (SensorUnitEnum.PH.getName().equals(name)) {
            contentList.add(new SensorAndValveReportDataContentDto(
                SensorUnitEnum.PH.getCode(), SensorUnitEnum.PH.getName(), null, Double.valueOf(v)));
        }

        dto.setContentList(contentList);
        return dto;
    }
}
