package com.park.biz.third.gmhj.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

/**
 * 管迈环境 配置属性
 *
 * @author park
 */
@Data
@Component
@ConfigurationProperties(prefix = "gmhj")
public class GmhjConfig {

	/**
	 * appid
	 */
	private String appId;
    /**
     * secretKey
     */
    private String secretKey;
    /**
     * 服务器地址
     */
    private String serverUrl;

    /**
     * 获取token用户名
     */
    private String user;

    /**
     * 获取token密码
     */
    private String password;

    /**
     * 获取token的url
     */
    private String tokenUrl;

    /**
     * 主页地址
     */
    private String indexUrl;

    /**
     * 监控大屏url
     */
    private String screenUrl;

    /**
     * 设备地图url
     */
    private String mapUrl;

    /**
     * 设备信息url
     */
    private String facilityUrl;

    /**
     * 设备运维url
     */
    private String maintainUrl;

    /**
     * 数据汇总url
     */
    private String collectUrl;

    /**
     * 变更记录url
     */
    private String changeUrl;

    /**
     * 监测曲线url
     */
    private String curveUrl;

    /**
     * 监测数据url
     */
    private String detailUrl;
}
