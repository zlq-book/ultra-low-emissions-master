package com.park.biz.third.jiapu.rainWaterPipe;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.jiapu.rainWaterPipe.config.JPRainWaterPipeConfig;
import com.park.biz.third.jiapu.rainWaterPipe.constant.JPRainWaterPipeConstant;
import com.park.biz.third.jiapu.rainWaterPipe.req.JPRainWaterPipeBaseReq;
import com.park.biz.third.jiapu.rainWaterPipe.req.JPRainWaterPipeGetTokenReq;
import com.park.biz.third.jiapu.rainWaterPipe.req.JPRainWaterPipeRefreshTokenReq;
import com.park.biz.third.jiapu.rainWaterPipe.resp.JPRainWaterPipeDeviceResp;
import com.park.biz.third.jiapu.rainWaterPipe.resp.JPRainWaterPipeListResp;
import com.park.biz.third.jiapu.rainWaterPipe.resp.JPRainWaterPipeTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 夹浦雨水管网服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class JPRainWaterPipeApiManager {

    private final JPRainWaterPipeConfig pipeConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        JPRainWaterPipeTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < JPRainWaterPipeConstant.REFRESH_EXPIRES_IN) {
            JPRainWaterPipeTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public JPRainWaterPipeTokenResp api_getToken() {
        try {
            String url = pipeConfig.getServerUrl() + JPRainWaterPipeConstant.API_TOKEN;
            JPRainWaterPipeGetTokenReq req = new JPRainWaterPipeGetTokenReq();
            req.setGrant_type(JPRainWaterPipeConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(pipeConfig.getUsername());
            req.setPassword(pipeConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    JPRainWaterPipeConstant.AUTHORIZATION_PREFIX_TOKEN + pipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<JPRainWaterPipeTokenResp>() {
                });
        } catch (Exception e) {
            log.error("请求接口绍兴雨水管网 -> 获取token,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 请求接口-刷新token
     *
     * @return
     */
    public JPRainWaterPipeTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = pipeConfig.getServerUrl() + JPRainWaterPipeConstant.API_TOKEN;

            JPRainWaterPipeRefreshTokenReq req = new JPRainWaterPipeRefreshTokenReq();
            req.setGrant_type(JPRainWaterPipeConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(pipeConfig.getClientId());
            req.setClient_secret(pipeConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    JPRainWaterPipeConstant.AUTHORIZATION_PREFIX_TOKEN + pipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<JPRainWaterPipeTokenResp>() {
                });
        } catch (Exception e) {
            log.error("请求接口绍兴雨水管网 -> 刷新token,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 请求接口-设备列表
     *
     * @return
     */
    public JPRainWaterPipeListResp<JPRainWaterPipeDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = pipeConfig.getServerUrl() + JPRainWaterPipeConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            JPRainWaterPipeBaseReq req = new JPRainWaterPipeBaseReq();
            req.setUserId(pipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, JPRainWaterPipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(JPRainWaterPipeConstant.HEADER_TLINKAPPID, pipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<JPRainWaterPipeListResp<JPRainWaterPipeDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口绍兴雨水管网 -> 设备列表,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求接口-设备传感器列表（分页获取用户设备传感器(含传感器实时数据)）
     *
     * @return
     */
    public JPRainWaterPipeListResp<JPRainWaterPipeDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = pipeConfig.getServerUrl() + JPRainWaterPipeConstant.API_GETDEVICESENSORDATAS;

            JPRainWaterPipeBaseReq req = new JPRainWaterPipeBaseReq();
            req.setUserId(pipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, JPRainWaterPipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(JPRainWaterPipeConstant.HEADER_TLINKAPPID, pipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<JPRainWaterPipeListResp<JPRainWaterPipeDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口绍兴雨水管网 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }
}
