package com.park.biz.third.jiapu.flowmeter.req;

import lombok.Data;

@Data
//请求参数
public class FlowmeterDataDeviceDto {
    //租户id
    private String tenantId;

    //开始时间 例如 2021-01-01 08:00:00
    private String startTime;

    //截止时间，最多1小时间隔的数据 例如 2021-01-01 09:00:00
    private String endTime;
}
