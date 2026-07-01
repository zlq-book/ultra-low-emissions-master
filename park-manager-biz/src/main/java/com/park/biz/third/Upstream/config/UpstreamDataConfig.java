package com.park.biz.third.Upstream.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 省阀门数据同步
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "up-stream-data")
public class UpstreamDataConfig {
    /**
     * 企业基础信息地址
     */
    private String enterinfoUrl;

    /**
     * 企业关联设备地址
     */
    private String valverelationUrl;

    /**
     * 阀门监控信息地址
     */
    private String operationlogUrl;

    /**
     * clientId
     */
    private String token;
}
