package com.park.biz.third.shaoxing.river.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 绍兴-河道水质监测 配置属性
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "shaoxing-river")
public class SXRiverConfig {

    /**
     * 服务器地址
     */
    private String serverUrl;

    /**
     * 三方接口地址
     */
    private String riverHourUrl;

    /**
     * 三方接口地址
     */
    private String riverDayUrl;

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
