package com.park.biz.third.shaoxing.river;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.shaoxing.river.config.SXRiverConfig;
import com.park.biz.third.shaoxing.river.constant.SXRiverConstant;
import com.park.biz.third.shaoxing.river.req.SXRiverBaseReq;
import com.park.biz.third.shaoxing.river.req.SXRiverGetTokenReq;
import com.park.biz.third.shaoxing.river.req.SXRiverRefreshTokenReq;
import com.park.biz.third.shaoxing.river.resp.SXRiverDataDeviceSensorResp;
import com.park.biz.third.shaoxing.river.resp.SXRiverDeviceResp;
import com.park.biz.third.shaoxing.river.resp.SXRiverListResp;
import com.park.biz.third.shaoxing.river.resp.SXRiverTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 绍兴-河道水质监测
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SXRiverApiManager {

    private final SXRiverConfig riverConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        SXRiverTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < SXRiverConstant.REFRESH_EXPIRES_IN) {
            SXRiverTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public SXRiverTokenResp api_getToken() {
        try {
            String url = riverConfig.getServerUrl() + SXRiverConstant.API_TOKEN;
            SXRiverGetTokenReq req = new SXRiverGetTokenReq();
            req.setGrant_type(SXRiverConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(riverConfig.getUsername());
            req.setPassword(riverConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    SXRiverConstant.AUTHORIZATION_PREFIX_TOKEN + riverConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<SXRiverTokenResp>() {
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
    public SXRiverTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = riverConfig.getServerUrl() + SXRiverConstant.API_TOKEN;

            SXRiverRefreshTokenReq req = new SXRiverRefreshTokenReq();
            req.setGrant_type(SXRiverConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(riverConfig.getClientId());
            req.setClient_secret(riverConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    SXRiverConstant.AUTHORIZATION_PREFIX_TOKEN + riverConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<SXRiverTokenResp>() {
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
    public SXRiverListResp<SXRiverDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = riverConfig.getServerUrl() + SXRiverConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            SXRiverBaseReq req = new SXRiverBaseReq();
            req.setUserId(riverConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, SXRiverConstant.AUTHORIZATION_PREFIX_API + token)
                .header(SXRiverConstant.HEADER_TLINKAPPID, riverConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<SXRiverListResp<SXRiverDeviceResp>>() {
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
    public SXRiverListResp<SXRiverDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();
            String url = riverConfig.getServerUrl() + SXRiverConstant.API_GETDEVICESENSORDATAS;

            SXRiverBaseReq req = new SXRiverBaseReq();
            req.setUserId(riverConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, SXRiverConstant.AUTHORIZATION_PREFIX_API + token)
                .header(SXRiverConstant.HEADER_TLINKAPPID, riverConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<SXRiverListResp<SXRiverDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }



    /**
     * 请求接口-水质自动站日数据接口
     *
     * @return
     */
    public List<SXRiverDataDeviceSensorResp> api_getZdjcDayData() {
        try {

            String url = riverConfig.getRiverDayUrl();
            DateTime startOfDay = DateUtil.beginOfDay(DateUtil.date());
            DateTime now = DateUtil.date();
            String beginOfDay = startOfDay.toString(DatePattern.NORM_DATETIME_PATTERN);
            String endOfDay = now.toString(DatePattern.NORM_DATETIME_PATTERN);
            String result = HttpRequest.get(url)
                .form("startTime",beginOfDay)
                .form("endTime",endOfDay)
                .timeout(20000)
                .execute().body();
            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<List<SXRiverDataDeviceSensorResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备列表,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求接口-水质自动站小时数据接口
     *
     * @return
     */
    public List<SXRiverDataDeviceSensorResp> api_getZdjcHourData() {
        try {

            String url = riverConfig.getRiverHourUrl();
            DateTime currentTime = DateUtil.date();
            // 获取前一个小时的结束时间
            DateTime time = DateUtil.offsetHour(currentTime, -1);
            String startTime = DateUtil.offsetHour(DateUtil.beginOfHour(time), 0).toString(DatePattern.NORM_DATETIME_PATTERN);
            String endTime = DateUtil.offsetHour(DateUtil.beginOfHour(time), 1).toString(DatePattern.NORM_DATETIME_PATTERN);
            String result = HttpRequest.get(url)
                .form("startTime", startTime)
                .form("endTime", endTime)
                .form("zdmc", "")
                .timeout(20000)  // 设置超时时间为 20 秒
                .execute()
                .body();
            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<List<SXRiverDataDeviceSensorResp>>() {
                });
        } catch (Exception e) {
            log.error("请求黄酒小镇水质接口 -> 获取水质自动站小时数据,异常 -> {}", e);
        }
        return null;
    }
}
