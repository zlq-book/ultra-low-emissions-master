package com.park.biz.third.haiNing.buoy;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.haiNing.buoy.config.BuoyConfig;
import com.park.biz.third.haiNing.buoy.constant.BuoyConstant;
import com.park.biz.third.haiNing.buoy.req.BuoyBaseReq;
import com.park.biz.third.haiNing.buoy.req.BuoyGetTokenReq;
import com.park.biz.third.haiNing.buoy.req.BuoyRefreshTokenReq;
import com.park.biz.third.haiNing.buoy.resp.BuoyDeviceResp;
import com.park.biz.third.haiNing.buoy.resp.BuoyListResp;
import com.park.biz.third.haiNing.buoy.resp.BuoyTokenResp;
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
public class BuoyApiManager {

    private final BuoyConfig buoyConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        BuoyTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < BuoyConstant.REFRESH_EXPIRES_IN) {
            BuoyTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public BuoyTokenResp api_getToken() {
        try {
            String url = buoyConfig.getServerUrl() + BuoyConstant.API_TOKEN;
            BuoyGetTokenReq req = new BuoyGetTokenReq();
            req.setGrant_type(BuoyConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(buoyConfig.getUsername());
            req.setPassword(buoyConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    BuoyConstant.AUTHORIZATION_PREFIX_TOKEN + buoyConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<BuoyTokenResp>() {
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
    public BuoyTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = buoyConfig.getServerUrl() + BuoyConstant.API_TOKEN;

            BuoyRefreshTokenReq req = new BuoyRefreshTokenReq();
            req.setGrant_type(BuoyConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(buoyConfig.getClientId());
            req.setClient_secret(buoyConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    BuoyConstant.AUTHORIZATION_PREFIX_TOKEN + buoyConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<BuoyTokenResp>() {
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
    public BuoyListResp<BuoyDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = buoyConfig.getServerUrl() + BuoyConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            BuoyBaseReq req = new BuoyBaseReq();
            req.setUserId(buoyConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, BuoyConstant.AUTHORIZATION_PREFIX_API + token)
                .header(BuoyConstant.HEADER_TLINKAPPID, buoyConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<BuoyListResp<BuoyDeviceResp>>() {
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
    public BuoyListResp<BuoyDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = buoyConfig.getServerUrl() + BuoyConstant.API_GETDEVICESENSORDATAS;

            BuoyBaseReq req = new BuoyBaseReq();
            req.setUserId(buoyConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, BuoyConstant.AUTHORIZATION_PREFIX_API + token)
                .header(BuoyConstant.HEADER_TLINKAPPID, buoyConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<BuoyListResp<BuoyDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }
}
