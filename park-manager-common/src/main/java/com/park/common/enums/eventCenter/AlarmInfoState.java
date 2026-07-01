package com.park.common.enums.eventCenter;

import lombok.Getter;

/**
 * 告警信息状态
 *
 * @author bigtrack
 * @date 2023-12-11
 */
@Getter
public enum AlarmInfoState {
    WAIT(1L,"待处置"),
    MISINFORMATION(2L, "误报"),
    WELL(3L, "处置中" ),
    FINISH(4L, "已完成");

    private Long code;

    private String desc;

    AlarmInfoState(Long code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static AlarmInfoState getByCode(Integer code){
        for (AlarmInfoState flAlarmInfoOrReportInfoState: AlarmInfoState.values()) {
            if(flAlarmInfoOrReportInfoState.getCode().equals(code)){
                return flAlarmInfoOrReportInfoState;
            }
        }
        return null;
    }

}
