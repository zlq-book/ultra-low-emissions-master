package com.park.biz.third.zdds.util;


import cn.hutool.core.codec.Base64;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;
import com.park.biz.third.zdds.config.ZddsConfig;
import com.park.biz.third.zdds.constant.ZddsConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 用于获取污水零直排接口 认证token
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SignToken {
    //用于访问接口的token
    public static String accessToken;

    //物联网设备 接口配置信息
    private final ZddsConfig zddsConfig;


    /**
     * 用于获取base64 加密过后的请求头的值
     * @return 加密后的Authorization参数
     */
    private String getBase64Authorization(){
        String Basic = zddsConfig.getClientId() +":"+zddsConfig.getClientSecret();
        String encodeBasic = Base64.encode(Basic);
        return "Basic "+encodeBasic;
    }



    /**
     * 污水零直排 获取token请求
     *
     * @return 污水零直排token
     */
    public String getAccessToken() {
        try {
            String url = zddsConfig.getServerUrl() + ZddsConstant.API_TOKEN;
            String base64Authorization = getBase64Authorization();
            Map<String, Object> map = new HashMap<>();
            map.put("grant_type",ZddsConstant.GRANT_TYPE_PASSWORD);
            map.put("username", zddsConfig.getUsername());
            map.put("password",zddsConfig.getPassword());
            String body = HttpRequest.get(url)
                .header("authorization", base64Authorization)
                .form(map)
                .timeout(20000)
                .execute().body();
            accessToken = JSONObject.parseObject(body).getString("access_token");
            return accessToken;
        } catch (Exception e) {
            log.error("请求河长接口-获取设备实时视频,异常", e);
        }
        return null;
    }

}
