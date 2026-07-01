package com.park.biz.third.haiNing.pipe.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 海宁-管网水质监测 配置属性
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "haining-pipe")
public class PipeConfig {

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
