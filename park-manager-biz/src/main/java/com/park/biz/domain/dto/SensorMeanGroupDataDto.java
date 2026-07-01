package com.park.biz.domain.dto;

import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.utils.DoubleUtil;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 传感器平均值分组对象
 */
@Data
@Measurement(name = "drain_sensor_history_data")
@ApiModel("传感器平均值分组对象")
public class SensorMeanGroupDataDto {

    /**
     * 时间
     */
    @TimeColumn
    @Column(name = "time")
    @ApiModelProperty("时间")
    private String time;

    /**
     * 化学需氧量
     */
    @Column(name = "avg_cod")
    @ApiModelProperty("化学需氧量")
    private Double cod;

    /**
     * 氨氮
     */
    @Column(name = "avg_nh3n")
    @ApiModelProperty("氨氮")
    private Double nh3n;

    /**
     * 浊度
     */
    @Column(name = "avg_turb")
    @ApiModelProperty("浊度")
    private Double turb;

    /**
     * 电导率
     */
    @Column(name = "avg_ec")
    @ApiModelProperty("电导率")
    private Double ec;

    /**
     * 酸碱度
     */
    @Column(name = "avg_ph")
    @ApiModelProperty("酸碱度")
    private Double ph;

    /**
     * 溶解氧
     */
    @Column(name = "avg_dio")
    @ApiModelProperty("溶解氧")
    private Double dio;

    /**
     * 温度
     */
    @Column(name = "avg_temp")
    @ApiModelProperty("温度")
    private Double temp;

    /**
     * orp
     */
    @Column(name = "avg_orp")
    @ApiModelProperty("avg_orp")
    private Double orp;

    /**
     * 液位
     */
    @Column(name = "avg_wale")
    @ApiModelProperty("液位")
    private Double wale;

    /**
     * 流量
     */
    @Column(name = "avg_flow")
    @ApiModelProperty("流量")
    private Double flow;

    /**
     * 降雨量
     */
    @Column(name = "avg_raga")
    @ApiModelProperty("降雨量")
    private Double raga;

    /**
     * 园区累计降雨量
     */
    @Column(name = "avg_park_rainfall")
    @ApiModelProperty("园区累计降雨量")
    private Double park_rainfall;

    /**
     * 总磷
     */
    @Column(name = "avg_total_phosphor")
    @ApiModelProperty("总磷")
    @ExcelProperty(value = "总磷")
    private Double total_phosphor;

    /**
     * 总氮
     */
    @Column(name = "avg_total_nitrogen")
    @ApiModelProperty("总氮")
    @ExcelProperty(value = "总氮")
    private Double total_nitrogen;

    /**
     * CODmn 高锰酸钾指数
     */
    @Column(name = "avg_codmn")
    @ApiModelProperty("CODmn")
    @ExcelProperty(value = "CODmn")
    private Double codmn;

    /**
     * 水温
     */
    @Column(name = "avg_water_temp")
    @ApiModelProperty("水温")
    @ExcelProperty(value = "水温")
    private Double water_temp;

    /**
     * uv法测的化学需氧量值
     */
    @Column(name = "avg_coduv")
    @ApiModelProperty("CODuv")
    @ExcelProperty(value = "CODuv")
    private Double coduv;


    /**
     * 瞬时降雨量
     */
    @Column(name = "avg_instant_rainfall")
    @ApiModelProperty("瞬时降雨量")
    @ExcelProperty(value = "瞬时降雨量")
    private Double instant_rainfall;



    /**
     * 流速
     */
    @Column(name = "avg_flow_velocity")
    @ApiModelProperty("流速")
    @ExcelProperty(value = "流速")
    private Double flow_velocity;


    /**
     * 瞬时流量
     */
    @Column(name = "avg_flow_rate")
    @ApiModelProperty("瞬时流量")
    @ExcelProperty(value = "瞬时流量")
    private Double flow_rate;



    /**
     * 累计流量
     */
    @Column(name = "avg_total_rate")
    @ApiModelProperty("累计流量")
    @ExcelProperty(value = "累计流量")
    private Double total_rate;


    /**
     * 悬浮物
     */
    @Column(name = "avg_seston")
    @ApiModelProperty("悬浮物")
    @ExcelProperty(value = "悬浮物")
    private Double seston;




    public Double getCod() {
        return DoubleUtil.rounding(cod);
    }

    public Double getCodmn() {
        return DoubleUtil.rounding(codmn);
    }

    public Double getNh3n() {
        return DoubleUtil.rounding(nh3n);
    }

    public Double getInstant_rainfall() {
        return DoubleUtil.rounding(instant_rainfall);
    }

    public Double getTurb() {
        return DoubleUtil.rounding(turb);
    }

    public Double getEc() {
        return DoubleUtil.rounding(ec);
    }

    public Double getPh() {
        return DoubleUtil.rounding(ph);
    }

    public Double getDio() {
        return DoubleUtil.rounding(dio);
    }

    public Double getTemp() {
        return DoubleUtil.rounding(temp);
    }

    public Double getWale() {
        return DoubleUtil.rounding(wale);
    }

    public Double getFlow() {
        return DoubleUtil.rounding(flow);
    }

    public Double getRaga() {
        return DoubleUtil.rounding(raga);
    }

    public Double getTotal_phosphor() {
        return DoubleUtil.rounding(total_phosphor);
    }

    public Double getTotal_nitrogen() {
        return DoubleUtil.rounding(total_nitrogen);
    }

    public Double getOrp() {
        return DoubleUtil.rounding(orp);
    }

    public Double getPark_rainfall() {
        return DoubleUtil.rounding(park_rainfall);
    }

    public Double getWater_temp() {
        return DoubleUtil.rounding(water_temp);
    }

    public Double getCoduv() {
        return DoubleUtil.rounding(coduv);
    }

    public Double getFlow_velocity() {
        return DoubleUtil.rounding(flow_velocity);
    }

    public Double getFlow_rate() {
        return DoubleUtil.rounding(flow_rate);
    }

    public Double getTotal_rate() {
        return DoubleUtil.rounding(total_rate);
    }
    public Double getSeston() {
        return DoubleUtil.rounding(seston);
    }
}
