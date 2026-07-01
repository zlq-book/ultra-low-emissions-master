package com.park.biz.third.shaoxing.wasteWater;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.shaoxing.wasteWater.config.SXWasteWaterConfig;
import com.park.biz.third.shaoxing.wasteWater.constant.SXWasteWaterConstant;
import com.park.biz.third.shaoxing.wasteWater.req.SXWasteWaterBaseReq;
import com.park.biz.third.shaoxing.wasteWater.req.SXWasteWaterGetTokenReq;
import com.park.biz.third.shaoxing.wasteWater.req.SXWasteWaterRefreshTokenReq;
import com.park.biz.third.shaoxing.wasteWater.resp.SXWasteWaterDataDeviceSensorResp;
import com.park.biz.third.shaoxing.wasteWater.resp.SXWasteWaterDeviceResp;
import com.park.biz.third.shaoxing.wasteWater.resp.SXWasteWaterListResp;
import com.park.biz.third.shaoxing.wasteWater.resp.SXWasteWaterTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 绍兴-企业废水监测
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SXWasteWaterApiManager {

    private final SXWasteWaterConfig riverConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        SXWasteWaterTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < SXWasteWaterConstant.REFRESH_EXPIRES_IN) {
            SXWasteWaterTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public SXWasteWaterTokenResp api_getToken() {
        try {
            String url = riverConfig.getServerUrl() + SXWasteWaterConstant.API_TOKEN;
            SXWasteWaterGetTokenReq req = new SXWasteWaterGetTokenReq();
            req.setGrant_type(SXWasteWaterConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(riverConfig.getUsername());
            req.setPassword(riverConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    SXWasteWaterConstant.AUTHORIZATION_PREFIX_TOKEN + riverConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<SXWasteWaterTokenResp>() {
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
    public SXWasteWaterTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = riverConfig.getServerUrl() + SXWasteWaterConstant.API_TOKEN;

            SXWasteWaterRefreshTokenReq req = new SXWasteWaterRefreshTokenReq();
            req.setGrant_type(SXWasteWaterConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(riverConfig.getClientId());
            req.setClient_secret(riverConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    SXWasteWaterConstant.AUTHORIZATION_PREFIX_TOKEN + riverConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<SXWasteWaterTokenResp>() {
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
    public SXWasteWaterListResp<SXWasteWaterDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();
            String url = riverConfig.getServerUrl() + SXWasteWaterConstant.API_GETDEVICE;
            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            SXWasteWaterBaseReq req = new SXWasteWaterBaseReq();
            req.setUserId(riverConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, SXWasteWaterConstant.AUTHORIZATION_PREFIX_API + token)
                .header(SXWasteWaterConstant.HEADER_TLINKAPPID, riverConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<SXWasteWaterListResp<SXWasteWaterDeviceResp>>() {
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
    public SXWasteWaterListResp<SXWasteWaterDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();
            String url = riverConfig.getServerUrl() + SXWasteWaterConstant.API_GETDEVICESENSORDATAS;

            SXWasteWaterBaseReq req = new SXWasteWaterBaseReq();
            req.setUserId(riverConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, SXWasteWaterConstant.AUTHORIZATION_PREFIX_API + token)
                .header(SXWasteWaterConstant.HEADER_TLINKAPPID, riverConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<SXWasteWaterListResp<SXWasteWaterDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }



    /**
     * 请求接口-水质自动站小时数据接口(会稽山绍兴酒股份有限公司)
     *
     * @return
     */
    public List<SXWasteWaterDataDeviceSensorResp> api_getZxjkHourDataWithParameter() {
        try {

            String url = riverConfig.getWasteWaterHourUrl();
            DateTime currentTime = DateUtil.date();
            // 获取前一个小时的结束时间
            DateTime time = DateUtil.offsetHour(currentTime, -1);
            String startTime = DateUtil.offsetHour(DateUtil.beginOfHour(time), 0).toString(DatePattern.NORM_DATETIME_PATTERN);
            String endTime = DateUtil.offsetHour(DateUtil.beginOfHour(time), 1).toString(DatePattern.NORM_DATETIME_PATTERN);
            String result = HttpRequest.get(url)
                .form("startTime", startTime)
                .form("endTime", endTime)
                .form("qymc", "会稽山绍兴酒股份有限公司")
                .timeout(20000)  // 设置超时时间为 20 秒
                .execute()
                .body();
            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<List<SXWasteWaterDataDeviceSensorResp>>() {
                });
        } catch (Exception e) {
            log.error("请求企业污水接口 -> 获取小时数据,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求接口-水质自动站小时数据接口(通用接口)
     *
     * @return
     */
    public List<SXWasteWaterDataDeviceSensorResp> api_getZxjkHourData() {
        try {
            String url = riverConfig.getWasteWaterHourUrl();
            DateTime currentTime = DateUtil.date();
            // 获取前一个小时的结束时间
            DateTime time = DateUtil.offsetHour(currentTime, -1);
            String startTime = DateUtil.offsetHour(DateUtil.beginOfHour(time), 0).toString(DatePattern.NORM_DATETIME_PATTERN);
            String endTime = DateUtil.offsetHour(DateUtil.beginOfHour(time), 1).toString(DatePattern.NORM_DATETIME_PATTERN);
            String result = HttpRequest.get(url)
                .form("startTime", startTime)
                .form("endTime", endTime)
                .form("qymc", "")
                .timeout(20000)  // 设置超时时间为 20 秒
                .execute()
                .body();
            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<List<SXWasteWaterDataDeviceSensorResp>>() {
                });
        } catch (Exception e) {
            log.error("请求企业污水接口 -> 获取小时数据,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求接口-水质自动站日监测数据接口(通用接口)
     *
     * @return
     */
    public List<SXWasteWaterDataDeviceSensorResp> api_getZxjkDayData() {
        try {
            String url = riverConfig.getWasteWaterDayUrl();
            DateTime currentTime = DateUtil.date();
            // 获取当天0点时间
            String startTime = DateUtil.beginOfDay(currentTime).toString(DatePattern.NORM_DATETIME_PATTERN);
            // 获取次天0点时间
            String endTime = DateUtil.endOfDay(currentTime).toString(DatePattern.NORM_DATETIME_PATTERN);
            String result = HttpRequest.get(url)
                .form("startTime", startTime)
                .form("endTime", endTime)
                .form("qymc", "")
                .timeout(20000)
                .execute()
                .body();
            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<List<SXWasteWaterDataDeviceSensorResp>>() {
                });
        } catch (Exception e) {
            log.error("请求企业污水接口 -> 获取日数据,异常 -> {}", e);
        }
        return null;
    }
}
