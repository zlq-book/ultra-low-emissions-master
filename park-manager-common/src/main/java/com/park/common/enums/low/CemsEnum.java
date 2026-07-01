package com.park.common.enums.low;

import lombok.Getter;

/**
 * @ClassName CemsEnum
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/29 10:23
 * @Version 1.0
 */
@Getter
public enum CemsEnum {
    SO2("SO2","SO2","mg/m³"),
    PARTICLES("particles","颗粒物","mg/m³"),
    NOX("NOx","NOx","mg/m³"),
    HCL("HCL","HCL","mg/m³"),
    CO("CO","CO","mg/m³"),
    NH3("NH3","NH3","mg/m³"),
    O2("O2","O2","%"),
    TEMPERATURE("temperature","温度","℃"),
    PRESSURE("pressure","压力","Pa"),
    FLOW("flow","流量","m³/h")
    ;

    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 单位
     */
    private final String unit;

    CemsEnum(String code, String name, String unit) {
        this.code = code;
        this.name = name;
        this.unit = unit;
    }
}
