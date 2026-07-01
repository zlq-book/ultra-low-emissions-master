package com.park.biz.third.jiapu.flowmeter.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 夹浦流量计第三方数据
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "jiapu-flowmeter")
public class FlowmeterConfig {
    /**
     * Mac加密方式
     */
    private String algorithmForMac;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * appId
     */
    private String appId;

    /**
     * appAecret
     */
    private String appAecret;

    /**
     * method
     */
    private String method;

    /**
     * url
     */
    private String url;

    /**
     * host
     */
    private String host;

    /**
     * interfaceUrl 实际地址需要interfaceUrl+url
     */
    private String interfaceUrl;
}
