package com.park.biz.third.video.req;

import lombok.Data;

/**
 * @ClassName HIKVISIONQueryStationReq
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/2 15:13
 * @Version 1.0
 */
@Data
public class HIKVISIONQueryStationReq extends HIKVISIONBaseReq {

    /**
     * 区域id
     */
    private String regionId;
}
