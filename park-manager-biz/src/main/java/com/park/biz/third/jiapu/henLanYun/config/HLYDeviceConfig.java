package com.park.biz.third.jiapu.henLanYun.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 恒蓝云设备
 *
 * @author 王海林
 */
@Data
@Component
@ConfigurationProperties(prefix = "hly-device")
public class HLYDeviceConfig {

    /**
     * 服务器地址
     */
    private String serverUrl;

	/**
	 * userCode
	 */
	private String userCode;

    /**
     * userPhone
     */
    private String userPhone;
}
