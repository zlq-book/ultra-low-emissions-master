package com.park.biz.third.shaoxing.wasteWater.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 绍兴-企业废水监测 配置属性
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "shaoxing-wastewater")
public class SXWasteWaterConfig {

    /**
     * 服务器地址
     */
    private String serverUrl;

    /**
     * 三方接口地址
     */
    private String wasteWaterHourUrl;

    /**
     * 三方接口地址
     */
    private String wasteWaterDayUrl;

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
