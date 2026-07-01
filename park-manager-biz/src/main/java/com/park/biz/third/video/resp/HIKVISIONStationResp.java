package com.park.biz.third.video.resp;

import lombok.Data;

/**
 * @ClassName HIKVISIONStationResp
 * @Description 海康站点信息
 * @Author fanxq
 * @Date 2024/12/2 15:23
 * @Version 1.0
 */
@Data
public class HIKVISIONStationResp {

    /**
     * 站点ID
     */
    private String stationId;
    /**
     * 站点名称
     */
    private String stationName;
    /**
     * 水域ID
     */
    private String waterId;
    /**
     * 水域名称
     */
    private String waterName;
    /**
     * 区域ID
     */
    private String regionId;
    /**
     * 区域名称路径
     */
    private String regionNamePath;
    /**
     * 经度
     */
    private String longitude;
    /**
     * 纬度
     */
    private String latitude;
}
