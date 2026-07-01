package com.park.biz.third.daixiRiver;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.daixiRiver.config.DaixiRiverConfig;
import com.park.biz.third.daixiRiver.config.DaixiRiverConfig;
import com.park.biz.third.daixiRiver.constant.DaixiRiverConstant;
import com.park.biz.third.daixiRiver.req.DaixiRiverBaseReq;
import com.park.biz.third.daixiRiver.req.DaixiRiverGetTokenReq;
import com.park.biz.third.daixiRiver.req.DaixiRiverRefreshTokenReq;
import com.park.biz.third.daixiRiver.req.DaixiRiverSwitcherControllerReq;
import com.park.biz.third.daixiRiver.resp.DaixiRiverDeviceResp;
import com.park.biz.third.daixiRiver.resp.DaixiRiverListResp;
import com.park.biz.third.daixiRiver.resp.DaixiRiverSwitcherResp;
import com.park.biz.third.daixiRiver.resp.DaixiRiverTokenResp;
import com.park.biz.third.dtuip.constant.DtuipConstant;
import com.park.biz.third.dtuip.req.DtuipSwitcherControllerReq;
import com.park.biz.third.dtuip.resp.DtuipSwitcherResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 污水零直排-智慧河道-埭溪服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DaixiRiverApiManager {

    private final DaixiRiverConfig daixiRiverConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        DaixiRiverTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < DaixiRiverConstant.REFRESH_EXPIRES_IN) {
            DaixiRiverTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求污水零直排-智慧河道-埭溪接口-获取token
     *
     * @return
     */
    public DaixiRiverTokenResp api_getToken() {
        try {
            String url = daixiRiverConfig.getServerUrl() + DaixiRiverConstant.API_TOKEN;
            DaixiRiverGetTokenReq req = new DaixiRiverGetTokenReq();
            req.setGrant_type(DaixiRiverConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(daixiRiverConfig.getUsername());
            req.setPassword(daixiRiverConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    DaixiRiverConstant.AUTHORIZATION_PREFIX_TOKEN + daixiRiverConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<DaixiRiverTokenResp>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪河道接口 -> 获取token,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 请求谱污水零直排-智慧河道-埭溪接口-刷新token
     *
     * @return
     */
    public DaixiRiverTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = daixiRiverConfig.getServerUrl() + DaixiRiverConstant.API_TOKEN;

            DaixiRiverRefreshTokenReq req = new DaixiRiverRefreshTokenReq();
            req.setGrant_type(DaixiRiverConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(daixiRiverConfig.getClientId());
            req.setClient_secret(daixiRiverConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    DaixiRiverConstant.AUTHORIZATION_PREFIX_TOKEN + daixiRiverConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<DaixiRiverTokenResp>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪河道接口 -> 刷新token,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 请求污水零直排-智慧河道-埭溪接口-设备列表
     *
     * @return
     */
    public DaixiRiverListResp<DaixiRiverDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = daixiRiverConfig.getServerUrl() + DaixiRiverConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            DaixiRiverBaseReq req = new DaixiRiverBaseReq();
            req.setUserId(daixiRiverConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, DaixiRiverConstant.AUTHORIZATION_PREFIX_API + token)
                .header(DaixiRiverConstant.HEADER_TLINKAPPID, daixiRiverConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<DaixiRiverListResp<DaixiRiverDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪河道接口 -> 设备列表,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求埭溪河道接口-设备传感器列表（分页获取用户设备传感器(含传感器实时数据)）
     *
     * @return
     */
    public DaixiRiverListResp<DaixiRiverDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = daixiRiverConfig.getServerUrl() + DaixiRiverConstant.API_GETDEVICESENSORDATAS;

            DaixiRiverBaseReq req = new DaixiRiverBaseReq();
            req.setUserId(daixiRiverConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, DaixiRiverConstant.AUTHORIZATION_PREFIX_API + token)
                .header(DaixiRiverConstant.HEADER_TLINKAPPID, daixiRiverConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<DaixiRiverListResp<DaixiRiverDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪河道接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }
}
