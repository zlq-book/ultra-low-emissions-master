package com.park.biz.third.video.req;

import lombok.Data;

import java.util.List;

/**
 * @ClassName HIKVISIONQueryEventReq
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/2 15:19
 * @Version 1.0
 */
@Data
public class HIKVISIONQueryEventReq extends HIKVISIONBaseReq {
    /**
     * 开始时间
     */
    private String startTime;
    /**
     * 截止时间
     */
    private String endTime;
    /**
     * 站点ID列表
     */
    private List<String> stationIdList;
}
