package com.park.biz.third.haiNing.rain;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.haiNing.rain.config.RainConfig;
import com.park.biz.third.haiNing.rain.constant.RainConstant;
import com.park.biz.third.haiNing.rain.req.RainBaseReq;
import com.park.biz.third.haiNing.rain.req.RainGetTokenReq;
import com.park.biz.third.haiNing.rain.req.RainRefreshTokenReq;
import com.park.biz.third.haiNing.rain.resp.RainDeviceResp;
import com.park.biz.third.haiNing.rain.resp.RainListResp;
import com.park.biz.third.haiNing.rain.resp.RainTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 海宁-浮标站
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RainApiManager {

    private final RainConfig rainConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        RainTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < RainConstant.REFRESH_EXPIRES_IN) {
            RainTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public RainTokenResp api_getToken() {
        try {
            String url = rainConfig.getServerUrl() + RainConstant.API_TOKEN;
            RainGetTokenReq req = new RainGetTokenReq();
            req.setGrant_type(RainConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(rainConfig.getUsername());
            req.setPassword(rainConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    RainConstant.AUTHORIZATION_PREFIX_TOKEN + rainConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<RainTokenResp>() {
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
    public RainTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = rainConfig.getServerUrl() + RainConstant.API_TOKEN;

            RainRefreshTokenReq req = new RainRefreshTokenReq();
            req.setGrant_type(RainConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(rainConfig.getClientId());
            req.setClient_secret(rainConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    RainConstant.AUTHORIZATION_PREFIX_TOKEN + rainConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<RainTokenResp>() {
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
    public RainListResp<RainDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = rainConfig.getServerUrl() + RainConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            RainBaseReq req = new RainBaseReq();
            req.setUserId(rainConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, RainConstant.AUTHORIZATION_PREFIX_API + token)
                .header(RainConstant.HEADER_TLINKAPPID, rainConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<RainListResp<RainDeviceResp>>() {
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
    public RainListResp<RainDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = rainConfig.getServerUrl() + RainConstant.API_GETDEVICESENSORDATAS;

            RainBaseReq req = new RainBaseReq();
            req.setUserId(rainConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, RainConstant.AUTHORIZATION_PREFIX_API + token)
                .header(RainConstant.HEADER_TLINKAPPID, rainConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<RainListResp<RainDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }
}
