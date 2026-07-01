package com.park.biz.third.epc.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/25
 */


@Data
@Component
@ConfigurationProperties(prefix = "epc")
public class EpcConfig {

    /**
     * 接口密钥
     */
    private String dsKeys;

    /**
     * 服务器地址
     */
    private String serverUrl;

    /**
     * 查询环保码地址url
     */
    private String epcUrl;

    /**
     * 校验登录地址url
     */
    private String checkLoginUrl;

    /**
     * 登录地址url
     */
    private String loginUrl;

    /**
     * H5登陆地址
     */
    private String h5loginUrl;

    /**
     * 环保局登录code
     */
    private String hbjCode;
}
