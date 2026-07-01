package com.park.biz.third.jiapu.flowmeter.resp;

import lombok.Data;

@Data
public class FlowmeterData {

    /**
     * 设备名称
     */
    private String device_q_type;

    /**
     * 设备编号
     */
    private String device_id;

    /**
     * 流量
     */
    private String q;

    /**
     * 监测时间
     */
    private String time;
}
