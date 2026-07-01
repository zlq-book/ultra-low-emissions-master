package com.park.biz.domain.dto;

import java.util.Date;
import java.util.List;

import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.DoubleUtil;

import lombok.Data;

/**
 * 传感器上报数据对象
 */
@Data
public class SensorReportDataDto {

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
            if(SensorUnitEnum.TOTAL_PHOSPHOR.getCode().equals(content.getSensorCode())){
                dto.setTotal_phosphor(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.CODMN.getCode().equals(content.getSensorCode())) {
                dto.setCodmn(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.NH3N.getCode().equals(content.getSensorCode())) {
                dto.setNh3n(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.TEMP.getCode().equals(content.getSensorCode())) {
                dto.setTemp(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.River_PH.getCode().equals(content.getSensorCode())) {
                dto.setPh(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.PH.getCode().equals(content.getSensorCode())) {
                dto.setPh(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.DIO.getCode().equals(content.getSensorCode())) {
                dto.setDio(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.EC.getCode().equals(content.getSensorCode())) {
                dto.setEc(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.TURB.getCode().equals(content.getSensorCode())) {
                dto.setTurb(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.TOTAL_CHROMIUM.getCode().equals(content.getSensorCode())) {
                dto.setTotal_chromium(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.WALE.getCode().equals(content.getSensorCode())) {
                dto.setWale(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.ORP.getCode().equals(content.getSensorCode())) {
                dto.setOrp(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.PARK_RAINFALL.getCode().equals(content.getSensorCode())) {
                dto.setPark_rainfall(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.WATER_TEMP.getCode().equals(content.getSensorCode())) {
                dto.setWater_temp(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.INSTANT_RAINFALL.getCode().equals(content.getSensorCode())) {
                dto.setInstant_rainfall(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.CODUV.getCode().equals(content.getSensorCode())) {
                dto.setCoduv(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.VALVE_STATE_OPEN.getCode().equals(content.getSensorCode())) {
                dto.setValve_state_open(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.VALVE_STATE_CLOSED.getCode().equals(content.getSensorCode())) {
                dto.setValve_state_closed(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.VALVE_SWITCH_OPEN.getCode().equals(content.getSensorCode())) {
                dto.setValve_switch_open(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.VALVE_SWITCH_CLOSED.getCode().equals(content.getSensorCode())) {
                dto.setValve_switch_closed(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.TOTAL_NITROGEN.getCode().equals(content.getSensorCode())) {
                dto.setTotal_nitrogen(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.COD.getCode().equals(content.getSensorCode())) {
                dto.setCod(DoubleUtil.rounding(content.getSensorValue()));
            } else if (SensorUnitEnum.FLOW.getCode().equals(content.getSensorCode())) {
                dto.setFlow(DoubleUtil.rounding(content.getSensorValue()));
            } else if(SensorUnitEnum.HJ_RAINWATER_WALE.getCode().equals(content.getSensorCode())){
                dto.setWale(DoubleUtil.rounding(content.getSensorValue()));
            } else if(SensorUnitEnum.HJ_SEWAGEPIPE_WALE.getCode().equals(content.getSensorCode())){
                dto.setWale(DoubleUtil.rounding(content.getSensorValue()));
            } else if(SensorUnitEnum.FLOW_VELOCITY.getCode().equals(content.getSensorCode())){
                dto.setFlow_velocity(DoubleUtil.rounding(content.getSensorValue()));
            } else if(SensorUnitEnum.FLOW_RATE.getCode().equals(content.getSensorCode())){
                dto.setFlow_rate(DoubleUtil.rounding(content.getSensorValue()));
            } else if(SensorUnitEnum.TOTAL_RATE.getCode().equals(content.getSensorCode())){
                dto.setTotal_rate(DoubleUtil.rounding(content.getSensorValue()));
            } else if(SensorUnitEnum.SESTON.getCode().equals(content.getSensorCode())){
                dto.setSeston(DoubleUtil.rounding(content.getSensorValue()));
            }
        });

        return dto;
    }

}
