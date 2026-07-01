package com.park.common.enums.device;

import java.util.ArrayList;
import java.util.List;

import com.park.common.utils.StringUtils;

import lombok.Getter;

/**
 * 传感器单位枚举
 */
@Getter
public enum SensorUnitEnum {
    //COD
    COD("cod", "化学需氧量", "mg/L", "011"),
    //uv法测的化学需氧量值
    CODUV("coduv", "CODuv", "mg/L", null),
    //高锰酸盐指数
    CODMN("codmn", "高锰酸盐指数", "mg/L", null),
    //COD("cod", "COD", "mg/L", "011"),
    NH3N("nh3n", "氨氮", "mg/L", "060"),
    TURB("turb", "浊度", "ntu", null),

    DIO("dio", "溶解氧", "mg/L", null),
    TEMP("temp", "温度", "°c", null),
    FLOW("flow", "流量", "m³/min", "B01"),
    SX_FLOW("flow", "流量", "L/s", null),
    RAGA("raga", "降雨量", "mm", null),
    INSTANT_RAINFALL("instant_rainfall","瞬时降雨量","mm",null),
    HUMIDITY("humidity", "湿度", "%", null),
    AIR_PRESSURE("air_pressure", "气压", "kpa", null),
    WIND_SPEED("wind_speed", "风速", "m/s", null),
    WIND_DIRECTION("wind_direction", "风向", "°", null),
    CH4("ch4", "CH4", "ppm", null),
    O3("o3", "臭氧", "ug/m³", null),
    NOX("nox", "氮氧化物", "ug/m³", null),
    NOX_M("nox", "氮氧化物", "mg/m³", "03"),
    NO("no", "一氧化氮", "ug/m³", null),
    NO2("no2", "二氧化氮", "ug/m³", null),
    CO("co", "一氧化碳", "mg/m³", "04"),
    SO2("so2", "二氧化硫", "ug/m³", null),
    SO2_M("so2", "二氧化硫", "mg/m³", "02"),
    NMHC("nmhc", "NMHC", "ppm", null),
    PM10("pm10", "PM10", "ug/m³", null),
    PM2_5("pm2_5", "PM2.5", "ug/m³", null),
    TOTAL_HYDROCARBON("total_hydrocarbon", "总烃", "ppm", null),

    SS("ss", "SS", "", null),
    WATER_TEMP("water_temp", "水温", "°C", null),
    TOTAL_FLOW("total_flow", "累积流量", "m³/min", null),
    TOTAL_PHOSPHOR("total_phosphor", "总磷", "mg/L", "101"),
    SESTON("seston", "悬浮物", "mg/L", null),
    TOTAL_NITROGEN("total_nitrogen", "总氮", "mg/L", "065"),

    OXYGEN_CONTENT("oxygen_content", "氧气含量", "%", "S01"),
    SMOKE_TEMPERATURE("smoke_temperature", "烟气温度", "°c", "S03"),
    SMOKE_PRESSURE("smoke_pressure", "烟气压力", "KPa", "S08"),
    SMOKE_FLOW_RATE("smoke_flow_rate", "烟气流速", "m/s", "S02"),
    SOOT("soot", "烟尘", "mg/m³", "01"),
    SOOT_CONVERT_DENSITY("soot_convert_density", "烟尘折算浓度", "mg/m³", "01ZS"),
    HCl("hcl", "氯化氢", "mg/m³", "08"),
    FJWZT("fjwzt", "非甲烷总烃", "mg/m³", "113"),
    TVOC("tvoc", "TVOC", "mg/m³", null),
    TEMPERATURE("temperature", "温度", "°C", null),

    TVOC_HUMIDITY("tvoc_humidity", "相对湿度", "%", null),

    //    YIWEI("yiwei", "异味指数", "mg/m³", null),
    TVOC_AIR_PRESSURE("tvoc_air_pressure", "大气压", "kpa", null),

//    H2S("h2s", "硫化氢", "ppm", null),
//
//    NH3("nh3", "氨气", "ppm", null),
//
//    VOCS("vocs", "VOCs", "ppm", null),

    CL2("cl2", "Cl2", "ppm", null),

    CONCENTRATION("C", "浓度", "ppm", null),
    DY_COD("COD", "COD", "mg/L", null),
    DY_TURB("turbidity", "浊度", "ntu", null),
    DY_EC("conductivity", "电导率", "us/cm", null),
    DY_PH("pH", "PH", "ph", null),


    YW_VOC("voc", "Voc", "ppb", null),
    YW_NH3("nh3", "NH3", "ppb", null),
    YW_H2S("h2s", "H2S", "ppb", null),
    YW_OU("ou", "OU", null, null),

    //埭溪测试设备类型
    TOTAL_CHROMIUM("total_chromium","总铬","mg/L",null),


    //海宁设备类型
    PH("ph", "pH", "ph", "001"),
    River_PH("ph", "PH", "ph", null),
    EC("ec", "电导率", "us/cm", null),
    ORP("orp", "ORP", "mv", null),
    WALE("wale", "液位", "mm", null),
    FLOW_RATE("flow_rate","瞬时流量","m³/h",null),
    TOTAL_RATE("total_rate","累计流量","m³",null),
    FLOW_VELOCITY("flow_velocity","流速","m/s",null),
    HJ_RAINWATER_WALE("wale", "液位", "m", null),
    HJ_SEWAGEPIPE_WALE("wale", "液位", "cm", null),
//    VALVE_OPENING("valve_opening", "阀门开度", "%", null),
//    VALVE_WIDE_OPEN("valve_wide_open", "阀门全开", "", null),
//    VALVE_FULLY_CLOSED("valve_fully_closed", "阀门全关", "", null),
//    OPEN_VALVE("open_valve", "开阀", "", null),
//    CLOSE_VALVE("close_valve", "关阀", "", null),
//    STOP_VALVE("stop_valve", "停阀", "", null),
    VALVE_STATE("valve_state", "阀门状态", "", null),
    VALVE_SWITCH("valve_switch", "阀门操作", "", null),
    PARK_RAINFALL("park_rainfall", "园区累计降雨量", "mm", null),

    VALVE_STATE_OPEN("valve_state_open","阀门开到位","",null),
    VALVE_STATE_CLOSED("valve_state_closed","阀门关到位","",null),
    VALVE_SWITCH_OPEN("valve_switch_open","阀门开","",null),
    VALVE_SWITCH_CLOSED("valve_switch_closed","阀门关","",null),
    ;



    /**
     * 编码（主要标识，与influxDb字段和默认预警字典统一）
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 单位
     */
    private final String unit;

    /**
     * 生态环境厅编号
     */
    private final String sjmhNo;

    SensorUnitEnum(String code, String name, String unit, String sjmhNo) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.sjmhNo = sjmhNo;
    }

    public static List<SensorUnitEnum> listAdd(List<SensorUnitEnum>... lists) {
        List<SensorUnitEnum> voList = new ArrayList<>();
        List<SensorUnitEnum> dataList = new ArrayList<>();
        for (List<SensorUnitEnum> list : lists) {
            dataList.addAll(list);
        }
        dataList.forEach(data -> {
            if (!voList.stream().anyMatch(vo -> vo.getCode().equals(data.getCode()))) {
                voList.add(data);
            }
        });
        return voList;
    }

    public static SensorUnitEnum getByName(String name) {
        for (SensorUnitEnum codeEnum : SensorUnitEnum.values()) {
            if (codeEnum.getName().equals(name)) {
                return codeEnum;
            }
        }
        return null;
    }

    public static SensorUnitEnum getByCode(String code) {
        for (SensorUnitEnum codeEnum : SensorUnitEnum.values()) {
            if (codeEnum.getCode().equals(code)) {
                return codeEnum;
            }
        }
        return null;
    }

    public static SensorUnitEnum getBySjmhNo(String sjmhNo) {
        for (SensorUnitEnum codeEnum : SensorUnitEnum.values()) {
            if (StringUtils.isBlank(codeEnum.getSjmhNo())) {
                continue;
            }
            if (codeEnum.getSjmhNo().equals(sjmhNo)) {
                return codeEnum;
            }
        }
        return null;
    }
}
