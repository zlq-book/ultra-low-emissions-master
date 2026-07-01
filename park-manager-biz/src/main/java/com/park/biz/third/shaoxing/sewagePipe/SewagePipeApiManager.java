package com.park.biz.third.shaoxing.sewagePipe;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.shaoxing.sewagePipe.config.SewagePipeConfig;
import com.park.biz.third.shaoxing.sewagePipe.constant.SewagePipeConstant;
import com.park.biz.third.shaoxing.sewagePipe.req.SewagePipeBaseReq;
import com.park.biz.third.shaoxing.sewagePipe.req.SewagePipeGetTokenReq;
import com.park.biz.third.shaoxing.sewagePipe.req.SewagePipeRefreshTokenReq;
import com.park.biz.third.shaoxing.sewagePipe.resp.SewagePipeDeviceResp;
import com.park.biz.third.shaoxing.sewagePipe.resp.SewagePipeListResp;
import com.park.biz.third.shaoxing.sewagePipe.resp.SewagePipeTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 绍兴黄酒小镇污水管网服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SewagePipeApiManager {

    private final SewagePipeConfig sewagePipeConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        SewagePipeTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < SewagePipeConstant.REFRESH_EXPIRES_IN) {
            SewagePipeTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public SewagePipeTokenResp api_getToken() {
        try {
            String url = sewagePipeConfig.getServerUrl() + SewagePipeConstant.API_TOKEN;
            SewagePipeGetTokenReq req = new SewagePipeGetTokenReq();
            req.setGrant_type(SewagePipeConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(sewagePipeConfig.getUsername());
            req.setPassword(sewagePipeConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    SewagePipeConstant.AUTHORIZATION_PREFIX_TOKEN + sewagePipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<SewagePipeTokenResp>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 获取token,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 请求接口-刷新token
     *
     * @return
     */
    public SewagePipeTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = sewagePipeConfig.getServerUrl() + SewagePipeConstant.API_TOKEN;

            SewagePipeRefreshTokenReq req = new SewagePipeRefreshTokenReq();
            req.setGrant_type(SewagePipeConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(sewagePipeConfig.getClientId());
            req.setClient_secret(sewagePipeConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    SewagePipeConstant.AUTHORIZATION_PREFIX_TOKEN + sewagePipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<SewagePipeTokenResp>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 刷新token,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 请求接口-设备列表
     *
     * @return
     */
    public SewagePipeListResp<SewagePipeDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = sewagePipeConfig.getServerUrl() + SewagePipeConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            SewagePipeBaseReq req = new SewagePipeBaseReq();
            req.setUserId(sewagePipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, SewagePipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(SewagePipeConstant.HEADER_TLINKAPPID, sewagePipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<SewagePipeListResp<SewagePipeDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备列表,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求接口-设备传感器列表（分页获取用户设备传感器(含传感器实时数据)）
     *
     * @return
     */
    public SewagePipeListResp<SewagePipeDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = sewagePipeConfig.getServerUrl() + SewagePipeConstant.API_GETDEVICESENSORDATAS;

            SewagePipeBaseReq req = new SewagePipeBaseReq();
            req.setUserId(sewagePipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, SewagePipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(SewagePipeConstant.HEADER_TLINKAPPID, sewagePipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<SewagePipeListResp<SewagePipeDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }
}
