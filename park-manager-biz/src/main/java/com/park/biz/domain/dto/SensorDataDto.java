package com.park.biz.domain.dto;

import java.time.Instant;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.convert.ExcelTimestampConvert;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DoubleUtil;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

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
public class SensorDataDto {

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
     * 酸碱度
     */
    @Column(name = "ph")
    @ApiModelProperty("酸碱度")
    @ExcelProperty(value = "PH")
    private Double ph;

    /**
     * 电导率
     */
    @Column(name = "ec")
    @ApiModelProperty("电导率")
    @ExcelProperty(value = "电导率")
    private Double ec;

    /**
     * 总磷
     */
    @Column(name = "total_phosphor")
    @ApiModelProperty("总磷")
    @ExcelProperty(value = "总磷")
    private Double total_phosphor;


    /**
     * 总氮
     */
    @Column(name = "total_nitrogen")
    @ApiModelProperty("总氮")
    @ExcelProperty(value = "总氮")
    private Double total_nitrogen;

    /**
     * 总铬
     */
    @Column(name = "total_chromium")
    @ApiModelProperty("总铬")
    @ExcelProperty(value = "总铬")
    private Double total_chromium;


    /**
     * CODmn 高锰酸钾指数
     */
    @Column(name = "codmn")
    @ApiModelProperty("CODmn")
    @ExcelProperty(value = "CODmn")
    private Double codmn;

    /**
     * uv法测的化学需氧量值
     */
    @Column(name = "coduv")
    @ApiModelProperty("CODuv")
    @ExcelProperty(value = "CODuv")
    private Double coduv;

    /**
     * COD
     */
    @Column(name = "cod")
    @ApiModelProperty("cod")
    @ExcelProperty(value = "cod")
    private Double cod;

    /**
     * 氨氮
     */
    @Column(name = "nh3n")
    @ApiModelProperty("氨氮")
    @ExcelProperty(value = "氨氮")
    private Double nh3n;

    /**
     * 温度
     */
    @Column(name = "temp")
    @ApiModelProperty("温度")
    @ExcelProperty(value = "温度")
    private Double temp;

    /**
     * 水温
     */
    @Column(name = "water_temp")
    @ApiModelProperty("水温")
    @ExcelProperty(value = "水温")
    private Double water_temp;

    /**
     * 浊度
     */
    @Column(name = "turb")
    @ApiModelProperty("浊度")
    @ExcelProperty(value = "浊度")
    private Double turb;

    /**
     * 溶解氧
     */
    @Column(name = "dio")
    @ApiModelProperty("溶解氧")
    @ExcelProperty(value = "溶解氧")
    private Double dio;


    /**
     * 液位
     */
    @Column(name = "wale")
    @ApiModelProperty("液位")
    @ExcelProperty(value = "液位")
    private Double wale;

    /**
     * ORP
     */
    @Column(name = "orp")
    @ApiModelProperty("ORP")
    @ExcelProperty(value = "ORP")
    private Double orp;

    /**
     * 流量
     */
    @Column(name = "flow")
    @ApiModelProperty("流量")
    @ExcelProperty(value = "流量")
    private Double flow;

    /**
     * 园区累计降雨量
     */
    @Column(name = "park_rainfall")
    @ApiModelProperty("园区累计降雨量")
    @ExcelProperty(value = "园区累计降雨量")
    private Double park_rainfall;

    /**
     * 瞬时降雨量
     */
    @Column(name = "instant_rainfall")
    @ApiModelProperty("瞬时降雨量")
    @ExcelProperty(value = "瞬时降雨量")
    private Double instant_rainfall;


    /**
     * 阀门开到位
     */
    @Column(name = "valve_state_open")
    @ApiModelProperty("阀门开到位")
    @ExcelProperty(value = "阀门开到位")
    private Double valve_state_open;

    /**
     * 阀门关到位
     */
    @Column(name = "valve_state_closed")
    @ApiModelProperty("阀门关到位")
    @ExcelProperty(value = "阀门关到位")
    private Double valve_state_closed;

    /**
     * 阀门开
     */
    @Column(name = "valve_switch_open")
    @ApiModelProperty("阀门开")
    @ExcelProperty(value = "阀门开")
    private Double valve_switch_open;

    /**
     * 阀门关
     */
    @Column(name = "valve_switch_closed")
    @ApiModelProperty("阀门关")
    @ExcelProperty(value = "阀门关")
    private Double valve_switch_closed;


    /**
     * 流速
     */
    @Column(name = "flow_velocity")
    @ApiModelProperty("流速")
    @ExcelProperty(value = "流速")
    private Double flow_velocity;

    /**
     * 瞬时流量
     */
    @Column(name = "flow_rate")
    @ApiModelProperty("瞬时流量")
    @ExcelProperty(value = "瞬时流量")
    private Double flow_rate;

    /**
     * 累计流量
     */
    @Column(name = "total_rate")
    @ApiModelProperty("累计流量")
    @ExcelProperty(value = "累计流量")
    private Double total_rate;

    /**
     * 悬浮物
     */
    @Column(name = "seston")
    @ApiModelProperty("悬浮物")
    @ExcelProperty(value = "悬浮物")
    private Double seston;

    /**
     * 根据传感器编码获取值
     *
     * @param sensorCode
     * @return
     */
    public Double getValue(String sensorCode) {
        if (SensorUnitEnum.River_PH.getCode().equals(sensorCode)) {
            return getPh();
        } else if (SensorUnitEnum.EC.getCode().equals(sensorCode)) {
            return getEc();
        } else if (SensorUnitEnum.PH.getCode().equals(sensorCode)) {
            return getPh();
        } else if (SensorUnitEnum.TOTAL_PHOSPHOR.getCode().equals(sensorCode)) {
            return getTotal_phosphor();
        } else if (SensorUnitEnum.TOTAL_CHROMIUM.getCode().equals(sensorCode)){
            return getTotal_chromium();
        } else if (SensorUnitEnum.CODMN.getCode().equals(sensorCode)){
            return getCodmn();
        } else if (SensorUnitEnum.NH3N.getCode().equals(sensorCode)){
            return getNh3n();
        } else if (SensorUnitEnum.TEMP.getCode().equals(sensorCode)){
            return getTemp();
        } else if (SensorUnitEnum.TURB.getCode().equals(sensorCode)){
            return getTurb();
        } else if (SensorUnitEnum.DIO.getCode().equals(sensorCode)){
            return getDio();
        } else if (SensorUnitEnum.ORP.getCode().equals(sensorCode)){
            return getOrp();
        } else if (SensorUnitEnum.WALE.getCode().equals(sensorCode)){
            return getWale();
        } else if (SensorUnitEnum.PARK_RAINFALL.getCode().equals(sensorCode)){
            return getPark_rainfall();
        } else if (SensorUnitEnum.WATER_TEMP.getCode().equals(sensorCode)){
            return getWater_temp();
        } else if (SensorUnitEnum.CODUV.getCode().equals(sensorCode)){
            return getCoduv();
        } else if (SensorUnitEnum.INSTANT_RAINFALL.getCode().equals(sensorCode)){
            return getInstant_rainfall();
        } else if (SensorUnitEnum.VALVE_STATE_OPEN.getCode().equals(sensorCode)) {
            return getValve_state_open();
        } else if (SensorUnitEnum.VALVE_STATE_CLOSED.getCode().equals(sensorCode)) {
            return getValve_state_closed();
        } else if (SensorUnitEnum.VALVE_SWITCH_OPEN.getCode().equals(sensorCode)) {
            return getValve_switch_open();
        } else if (SensorUnitEnum.VALVE_SWITCH_CLOSED.getCode().equals(sensorCode)) {
            return getValve_switch_closed();
        } else if (SensorUnitEnum.TOTAL_NITROGEN.getCode().equals(sensorCode)) {
            return getTotal_nitrogen();
        } else if (SensorUnitEnum.COD.getCode().equals(sensorCode)) {
            return getCod();
        } else if (SensorUnitEnum.FLOW.getCode().equals(sensorCode)) {
            return getFlow();
        } else if(SensorUnitEnum.HJ_RAINWATER_WALE.getCode().equals(sensorCode)){
            return getWale();
        } else if(SensorUnitEnum.HJ_SEWAGEPIPE_WALE.getCode().equals(sensorCode)){
            return getWale();
        } else if(SensorUnitEnum.FLOW_VELOCITY.getCode().equals(sensorCode)){
            return getFlow_velocity();
        } else if(SensorUnitEnum.FLOW_RATE.getCode().equals(sensorCode)){
            return getFlow_rate();
        } else if(SensorUnitEnum.TOTAL_RATE.getCode().equals(sensorCode)){
            return getTotal_rate();
        } else if(SensorUnitEnum.SESTON.getCode().equals(sensorCode)){
            return getSeston();
        }
        return null;
    }
}
