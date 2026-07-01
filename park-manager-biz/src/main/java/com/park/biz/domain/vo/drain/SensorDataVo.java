package com.park.biz.domain.vo.drain;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DoubleUtil;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.influxdb.annotation.Column;

@Data
@ApiModel("传感器数据返参")
public class SensorDataVo {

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
     * 化学需氧量
     */
    @ApiModelProperty("化学需氧量")
    private Double cod;

    /**
     * 氨氮
     */
    @ApiModelProperty("氨氮")
    private Double nh3n;

    /**
     * 浊度
     */
    @ApiModelProperty("浊度")
    private Double turb;

    /**
     * 电导率
     */
    @ApiModelProperty("电导率")
    private Double ec;

    /**
     * 酸碱度
     */
    @ApiModelProperty("酸碱度")
    private Double ph;

    /**
     * 溶解氧
     */
    @ApiModelProperty("溶解氧")
    private Double dio;

    /**
     * 温度
     */
    @ApiModelProperty("温度")
    private Double temp;

    /**
     * orp
     */
    @ApiModelProperty("orp")
    private Double orp;

    /**
     * 液位
     */
    @ApiModelProperty("液位")
    private Double wale;

    /**
     * 流量
     */
    @ApiModelProperty("流量")
    private Double flow;

    /**
     * 降雨量
     */
    @ApiModelProperty("降雨量")
    private Double raga;

    /**
     * 园区累计降雨量
     */
    @ApiModelProperty("园区累计降雨量")
    private Double park_rainfall;

    /**
     * 总磷
     */
    @ApiModelProperty("总磷")
    private Double total_phosphor;

    /**
     * 总氮
     */
    @ApiModelProperty("总氮")
    private Double total_nitrogen;

    /**
     * CODmn 高锰酸钾指数
     */
    @ApiModelProperty("CODmn")
    private Double codmn;


    /**
     * 水温
     */
    @ApiModelProperty("水温")
    private Double water_temp;

    /**
     * uv法测的化学需氧量值
     */
    @ApiModelProperty("CODuv")
    private Double coduv;

    /**
     * 瞬时降雨量
     */
    @ApiModelProperty("瞬时降雨量")
    private Double instant_rainfall;


    /**
     * 流速
     */
    @ApiModelProperty("流速")
    private Double flow_velocity;

    /**
     * 累计流量
     */
    @ApiModelProperty("累计流量")
    private Double total_rate;


    /**
     * 瞬时流量
     */
    @ApiModelProperty("瞬时流量")
    private Double flow_rate;

    /**
     * 悬浮物
     */
    @ApiModelProperty("悬浮物")
    private Double seston;




    public String getTime() {
        Date date = new Date(Long.valueOf(timestamp));
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        String format = dateFormat.format(date);
        return format;
    }

    public Double getCod() {
        return DoubleUtil.rounding(cod);
    }

    public Double getOrp() {
        return orp;
    }

    public Double getNh3n() {
        return DoubleUtil.rounding(nh3n);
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

    public Double getPark_rainfall() {
        return DoubleUtil.rounding(park_rainfall);
    }

    public Double getCodmn() {
        return DoubleUtil.rounding(codmn);
    }

    public Double getWater_temp() {
        return DoubleUtil.rounding(water_temp);
    }

    public Double getCoduv() {
        return DoubleUtil.rounding(coduv);
    }

    public Double getSeston() {
        return DoubleUtil.rounding(seston);
    }

    /**
     * 根据传感器编码获取值
     *
     * @param sensorCode
     * @return
     */
    public Double getValue(String sensorCode) {
        if (SensorUnitEnum.COD.getCode().equals(sensorCode)) {
            return getCod();
        } else if (SensorUnitEnum.NH3N.getCode().equals(sensorCode)) {
            return getNh3n();
        } else if (SensorUnitEnum.TURB.getCode().equals(sensorCode)) {
            return getTurb();
        } else if (SensorUnitEnum.EC.getCode().equals(sensorCode)) {
            return getEc();
        } else if (SensorUnitEnum.PH.getCode().equals(sensorCode)) {
            return getPh();
        } else if (SensorUnitEnum.DIO.getCode().equals(sensorCode)) {
            return getDio();
        } else if (SensorUnitEnum.TEMP.getCode().equals(sensorCode)) {
            return getTemp();
        } else if (SensorUnitEnum.WALE.getCode().equals(sensorCode)) {
            return getWale();
        } else if (SensorUnitEnum.ORP.getCode().equals(sensorCode)) {
            return getOrp();
        } else if (SensorUnitEnum.FLOW.getCode().equals(sensorCode)) {
            return getFlow();
        } else if (SensorUnitEnum.RAGA.getCode().equals(sensorCode)) {
            return getRaga();
        } else if (SensorUnitEnum.TOTAL_PHOSPHOR.getCode().equals(sensorCode)) {
            return getTotal_phosphor();
        } else if (SensorUnitEnum.TOTAL_NITROGEN.getCode().equals(sensorCode)) {
            return getTotal_nitrogen();
        } else if (SensorUnitEnum.PARK_RAINFALL.getCode().equals(sensorCode)) {
            return getPark_rainfall();
        } else if (SensorUnitEnum.CODMN.getCode().equals(sensorCode)) {
            return getCodmn();
        } else if (SensorUnitEnum.CODUV.getCode().equals(sensorCode)) {
            return getCoduv();
        } else if (SensorUnitEnum.WATER_TEMP.getCode().equals(sensorCode)) {
            return getWater_temp();
        } else if (SensorUnitEnum.SESTON.getCode().equals(sensorCode)) {
            return getSeston();
        }
        return null;
    }
}
