package com.park.biz.third.bluetron.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @ClassName BluetronConfig
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/8 14:36
 * @Version 1.0
 */
@Data
@Component
@ConfigurationProperties(prefix = "bluetron")
public class BluetronConfig {
    /**
     * 服务器地址
     */
    private String serverUrl;
    /**
     * sk
     */
    private String sk;
    /**
     * ak
     */
    private String ak;
}
