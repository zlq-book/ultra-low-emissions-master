package com.park.biz.third.jiapu.sewagePipe;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.jiapu.sewagePipe.config.JPSewagePipeConfig;
import com.park.biz.third.jiapu.sewagePipe.constant.JPSewagePipeConstant;
import com.park.biz.third.jiapu.sewagePipe.req.JPSewagePipeBaseReq;
import com.park.biz.third.jiapu.sewagePipe.req.JPSewagePipeGetTokenReq;
import com.park.biz.third.jiapu.sewagePipe.req.JPSewagePipeRefreshTokenReq;
import com.park.biz.third.jiapu.sewagePipe.resp.JPSewagePipeDeviceResp;
import com.park.biz.third.jiapu.sewagePipe.resp.JPSewagePipeListResp;
import com.park.biz.third.jiapu.sewagePipe.resp.JPSewagePipeTokenResp;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 夹浦污水管网服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class JPSewagePipeApiManager {

    private final JPSewagePipeConfig JPSewagePipeConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        JPSewagePipeTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < JPSewagePipeConstant.REFRESH_EXPIRES_IN) {
            JPSewagePipeTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public JPSewagePipeTokenResp api_getToken() {
        try {
            String url = JPSewagePipeConfig.getServerUrl() + JPSewagePipeConstant.API_TOKEN;
            JPSewagePipeGetTokenReq req = new JPSewagePipeGetTokenReq();
            req.setGrant_type(JPSewagePipeConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(JPSewagePipeConfig.getUsername());
            req.setPassword(JPSewagePipeConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    JPSewagePipeConstant.AUTHORIZATION_PREFIX_TOKEN + JPSewagePipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<JPSewagePipeTokenResp>() {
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
    public JPSewagePipeTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = JPSewagePipeConfig.getServerUrl() + JPSewagePipeConstant.API_TOKEN;

            JPSewagePipeRefreshTokenReq req = new JPSewagePipeRefreshTokenReq();
            req.setGrant_type(JPSewagePipeConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(JPSewagePipeConfig.getClientId());
            req.setClient_secret(JPSewagePipeConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    JPSewagePipeConstant.AUTHORIZATION_PREFIX_TOKEN + JPSewagePipeConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<JPSewagePipeTokenResp>() {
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
    public JPSewagePipeListResp<JPSewagePipeDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = JPSewagePipeConfig.getServerUrl() + JPSewagePipeConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            JPSewagePipeBaseReq req = new JPSewagePipeBaseReq();
            req.setUserId(JPSewagePipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, JPSewagePipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(JPSewagePipeConstant.HEADER_TLINKAPPID, JPSewagePipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<JPSewagePipeListResp<JPSewagePipeDeviceResp>>() {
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
    public JPSewagePipeListResp<JPSewagePipeDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = JPSewagePipeConfig.getServerUrl() + JPSewagePipeConstant.API_GETDEVICESENSORDATAS;

            JPSewagePipeBaseReq req = new JPSewagePipeBaseReq();
            req.setUserId(JPSewagePipeConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, JPSewagePipeConstant.AUTHORIZATION_PREFIX_API + token)
                .header(JPSewagePipeConstant.HEADER_TLINKAPPID, JPSewagePipeConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<JPSewagePipeListResp<JPSewagePipeDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }
}
