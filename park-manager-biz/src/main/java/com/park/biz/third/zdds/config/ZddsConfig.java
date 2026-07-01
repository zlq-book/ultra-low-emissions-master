package com.park.biz.third.zdds.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 污水零直排环境 配置属性
 *
 * @author wanghailin
 */
@Data
@Component
@ConfigurationProperties(prefix = "zdds")
public class ZddsConfig {

    /**
     * 服务器地址
     */
    private String serverUrl;

    /**
     * clientId
     */
    private String clientId;

    /**
     * clientSecret
     */
    private String clientSecret;

    /**
     * base64Key
     */
    private String base64Key;

    /**
     * userId
     */
    private String userId;

    /**
     * username
     */
    private String username;

    /**
     * password
     */
    private String password;
}
