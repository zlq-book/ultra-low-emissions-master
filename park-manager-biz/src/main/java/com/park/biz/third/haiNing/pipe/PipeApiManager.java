package com.park.biz.third.haiNing.pipe;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.haiNing.pipe.config.PipeConfig;
import com.park.biz.third.haiNing.pipe.constant.PipeConstant;
import com.park.biz.third.haiNing.pipe.req.PipeBaseReq;
import com.park.biz.third.haiNing.pipe.req.PipeGetTokenReq;
import com.park.biz.third.haiNing.pipe.req.PipeRefreshTokenReq;
import com.park.biz.third.haiNing.pipe.resp.PipeDeviceResp;
import com.park.biz.third.haiNing.pipe.resp.PipeListResp;
import com.park.biz.third.haiNing.pipe.resp.PipeTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 海宁-管网水质监测服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PipeApiManager {

    private final PipeConfig pipeConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        PipeTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < PipeConstant.REFRESH_EXPIRES_IN) {
            PipeTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public PipeTokenResp api_getToken() {
        try {
            String url = pipeConfig.getServerUrl() + PipeConstant.API_TOKEN;
            PipeGetTokenReq req = new PipeGetTokenReq();
            req.setGrant_type(PipeConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(pipeConfig.getUsername());
            req.setPassword(pipeConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    PipeConstant.AUTHORIZATION_PREFIX_TOKEN + pipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<PipeTokenResp>() {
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
    public PipeTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = pipeConfig.getServerUrl() + PipeConstant.API_TOKEN;

            PipeRefreshTokenReq req = new PipeRefreshTokenReq();
            req.setGrant_type(PipeConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(pipeConfig.getClientId());
            req.setClient_secret(pipeConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    PipeConstant.AUTHORIZATION_PREFIX_TOKEN + pipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<PipeTokenResp>() {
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
    public PipeListResp<PipeDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = pipeConfig.getServerUrl() + PipeConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            PipeBaseReq req = new PipeBaseReq();
            req.setUserId(pipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, PipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(PipeConstant.HEADER_TLINKAPPID, pipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<PipeListResp<PipeDeviceResp>>() {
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
    public PipeListResp<PipeDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = pipeConfig.getServerUrl() + PipeConstant.API_GETDEVICESENSORDATAS;

            PipeBaseReq req = new PipeBaseReq();
            req.setUserId(pipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, PipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(PipeConstant.HEADER_TLINKAPPID, pipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<PipeListResp<PipeDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }
}
