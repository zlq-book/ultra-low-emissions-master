package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/19
 */
@Getter
public enum FlAlarmInfoOrReportInfoState {
    WAIT(0,"待处置"),
    MISINFORMATION(1, "误报"),
    WELL(2, "处置中" ),
    FINISH(3, "已完成");

    private Integer code;

    private String desc;

    FlAlarmInfoOrReportInfoState(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static FlAlarmInfoOrReportInfoState getByCode(Integer code){
        for (FlAlarmInfoOrReportInfoState flAlarmInfoOrReportInfoState: FlAlarmInfoOrReportInfoState.values()) {
            if(flAlarmInfoOrReportInfoState.getCode().equals(code)){
                return flAlarmInfoOrReportInfoState;
            }
        }
        return null;
    }

}
