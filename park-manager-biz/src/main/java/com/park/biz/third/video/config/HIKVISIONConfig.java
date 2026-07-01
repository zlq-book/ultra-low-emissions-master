package com.park.biz.third.video.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @ClassName HIKVISIONConfig
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/2 11:00
 * @Version 1.0
 */
@Data
@Component
@ConfigurationProperties(prefix = "hikvision")
public class HIKVISIONConfig {
    /**
     * 平台（nginx）IP和端口
     */
    private String host;
    /**
     * 合作方key
     */
    private String appKey;
    /**
     * 合作方Secret
     */
    private String appSecret;
    /**
     * 黄酒小镇区域(在线)id
     */
    private String regionId;
    /**
     * 黄酒小镇父级区域id
     */
    private String parentRegionId;
    /**
     * 黄酒小镇区域(历史)id
     */
    private String historyRegionId;
    /**
     * 夹浦污水管网视频id
     */
    private String wasteWaterRegionId;
}
