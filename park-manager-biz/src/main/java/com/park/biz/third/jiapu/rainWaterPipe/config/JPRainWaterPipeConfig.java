package com.park.biz.third.jiapu.rainWaterPipe.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 夹浦雨水管网
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "jiapu-rainwaterpipe")
public class JPRainWaterPipeConfig {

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
