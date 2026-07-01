package com.park.biz.third.haiNing.rain.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 海宁-雨量计 配置属性
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "haining-rain")
public class RainConfig {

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
