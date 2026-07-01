package com.park.biz.third.video.req;

import lombok.Data;

/**
 * @ClassName HIKVISIONQueryDeviceReq
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/3 15:15
 * @Version 1.0
 */
@Data
public class HIKVISIONQueryDeviceReq extends HIKVISIONBaseReq{

    /**
     * 区域id
     */
    private String regionIndexCode;
}
