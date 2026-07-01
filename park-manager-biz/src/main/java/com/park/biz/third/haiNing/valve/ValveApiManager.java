package com.park.biz.third.haiNing.valve;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.dtuip.constant.DtuipConstant;
import com.park.biz.third.dtuip.req.DtuipSwitcherControllerReq;
import com.park.biz.third.dtuip.resp.DtuipSwitcherResp;
import com.park.biz.third.haiNing.valve.config.ValveConfig;
import com.park.biz.third.haiNing.valve.constant.ValveConstant;
import com.park.biz.third.haiNing.valve.req.ValveBaseReq;
import com.park.biz.third.haiNing.valve.req.ValveGetTokenReq;
import com.park.biz.third.haiNing.valve.req.ValveRefreshTokenReq;
import com.park.biz.third.haiNing.valve.req.ValveSwitcherControllerReq;
import com.park.biz.third.haiNing.valve.resp.ValveDeviceResp;
import com.park.biz.third.haiNing.valve.resp.ValveListResp;
import com.park.biz.third.haiNing.valve.resp.ValveSwitcherResp;
import com.park.biz.third.haiNing.valve.resp.ValveTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 海宁-企业雨排口阀门监测
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ValveApiManager {

    private final ValveConfig valveConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        ValveTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < ValveConstant.REFRESH_EXPIRES_IN) {
            ValveTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public ValveTokenResp api_getToken() {
        try {
            String url = valveConfig.getServerUrl() + ValveConstant.API_TOKEN;
            ValveGetTokenReq req = new ValveGetTokenReq();
            req.setGrant_type(ValveConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(valveConfig.getUsername());
            req.setPassword(valveConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    ValveConstant.AUTHORIZATION_PREFIX_TOKEN + valveConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<ValveTokenResp>() {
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
    public ValveTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = valveConfig.getServerUrl() + ValveConstant.API_TOKEN;

            ValveRefreshTokenReq req = new ValveRefreshTokenReq();
            req.setGrant_type(ValveConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(valveConfig.getClientId());
            req.setClient_secret(valveConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    ValveConstant.AUTHORIZATION_PREFIX_TOKEN + valveConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<ValveTokenResp>() {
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
    public ValveListResp<ValveDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = valveConfig.getServerUrl() + ValveConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            ValveBaseReq req = new ValveBaseReq();
            req.setUserId(valveConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, ValveConstant.AUTHORIZATION_PREFIX_API + token)
                .header(ValveConstant.HEADER_TLINKAPPID, valveConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<ValveListResp<ValveDeviceResp>>() {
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
    public ValveListResp<ValveDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = valveConfig.getServerUrl() + ValveConstant.API_GETDEVICESENSORDATAS;

            ValveBaseReq req = new ValveBaseReq();
            req.setUserId(valveConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, ValveConstant.AUTHORIZATION_PREFIX_API + token)
                .header(ValveConstant.HEADER_TLINKAPPID, valveConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<ValveListResp<ValveDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求污水零直排-智慧河道-埭溪接口-设备开关下行控制(雨水阀门反控)
     *
     * @return
     */
    public ValveSwitcherResp api_switcherController(ValveSwitcherControllerReq valveSwitcherControllerReq) {
        try {
            //获取token
            String token = getToken();

            String url = valveConfig.getServerUrl() + ValveConstant.API_SWITCHERCONTROLLER;

            ValveSwitcherControllerReq req = new ValveSwitcherControllerReq();
            req.setSwitcher(valveSwitcherControllerReq.getSwitcher());
            req.setDeviceNo(valveSwitcherControllerReq.getDeviceNo());
            req.setSensorId(valveSwitcherControllerReq.getSensorId());
            req.setUserId(valveConfig.getUserId());


            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, ValveConstant.AUTHORIZATION_PREFIX_API + token)
                .header(ValveConstant.HEADER_TLINKAPPID, valveConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<ValveSwitcherResp>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪雨水反控接口 -> 阀门反控,异常 -> {}", e);
        }
        return null;
    }
}
