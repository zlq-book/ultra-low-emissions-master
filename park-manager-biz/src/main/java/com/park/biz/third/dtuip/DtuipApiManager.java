package com.park.biz.third.dtuip;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.dtuip.config.DtuipConfig;
import com.park.biz.third.dtuip.constant.DtuipConstant;
import com.park.biz.third.dtuip.req.DtuipBaseReq;
import com.park.biz.third.dtuip.req.DtuipGetTokenReq;
import com.park.biz.third.dtuip.req.DtuipRefreshTokenReq;
import com.park.biz.third.dtuip.req.DtuipSwitcherControllerReq;
import com.park.biz.third.dtuip.resp.DtuipDeviceResp;
import com.park.biz.third.dtuip.resp.DtuipListResp;
import com.park.biz.third.dtuip.resp.DtuipSwitcherResp;
import com.park.biz.third.dtuip.resp.DtuipTokenResp;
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
public class DtuipApiManager {

    private final DtuipConfig dtuipConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        DtuipTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        if (tokenResp.getExpires_in() < DtuipConstant.REFRESH_EXPIRES_IN) {
            DtuipTokenResp refreshTokenResp = api_refreshToken(tokenResp.getRefresh_token());
            return refreshTokenResp.getAccess_token();
        }
        return tokenResp.getAccess_token();
    }


    /**
     * 请求污水零直排-智慧河道-埭溪接口-获取token
     *
     * @return
     */
    public DtuipTokenResp api_getToken() {
        try {
            String url = dtuipConfig.getServerUrl() + DtuipConstant.API_TOKEN;
            DtuipGetTokenReq req = new DtuipGetTokenReq();
            req.setGrant_type(DtuipConstant.GRANT_TYPE_PASSWORD);
            req.setUsername(dtuipConfig.getUsername());
            req.setPassword(dtuipConfig.getPassword());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    DtuipConstant.AUTHORIZATION_PREFIX_TOKEN + dtuipConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<DtuipTokenResp>() {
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
    public DtuipTokenResp api_refreshToken(String refreshToken) {
        try {
            String url = dtuipConfig.getServerUrl() + DtuipConstant.API_TOKEN;

            DtuipRefreshTokenReq req = new DtuipRefreshTokenReq();
            req.setGrant_type(DtuipConstant.GRANT_TYPE_REFRESH_TOKEN);
            req.setClient_id(dtuipConfig.getClientId());
            req.setClient_secret(dtuipConfig.getClientSecret());
            req.setRefresh_token(refreshToken);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION,
                    DtuipConstant.AUTHORIZATION_PREFIX_TOKEN + dtuipConfig.getBase64Key())
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<DtuipTokenResp>() {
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
    public DtuipListResp<DtuipDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();

            String url = dtuipConfig.getServerUrl() + DtuipConstant.API_GETDEVICE;

            //每次最多获取100台设备数据
            //如果某河道的设备超过100台，这需要进行多次分页请求（目前河道设备都在100台以内）
            DtuipBaseReq req = new DtuipBaseReq();
            req.setUserId(dtuipConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, DtuipConstant.AUTHORIZATION_PREFIX_API + token)
                .header(DtuipConstant.HEADER_TLINKAPPID, dtuipConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<DtuipListResp<DtuipDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪雨水接口 -> 设备列表,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 请求埭溪河道接口-设备传感器列表（分页获取用户设备传感器(含传感器实时数据)）
     *
     * @return
     */
    public DtuipListResp<DtuipDeviceResp> api_getDeviceSensorDataList() {
        try {
            //获取token
            String token = getToken();

            String url = dtuipConfig.getServerUrl() + DtuipConstant.API_GETDEVICESENSORDATAS;

            DtuipBaseReq req = new DtuipBaseReq();
            req.setUserId(dtuipConfig.getUserId());
            req.setIsDelete(0);
            req.setCurrPage(1);
            req.setPageSize(100);

            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, DtuipConstant.AUTHORIZATION_PREFIX_API + token)
                .header(DtuipConstant.HEADER_TLINKAPPID, dtuipConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<DtuipListResp<DtuipDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪河道接口 -> 设备传感器列表,异常 -> {}", e);
        }
        return null;
    }




    /**
     * 请求污水零直排-智慧河道-埭溪接口-设备开关下行控制(雨水阀门反控)
     *
     * @return
     */
    public DtuipSwitcherResp api_switcherController(DtuipSwitcherControllerReq dtuipSwitcherControllerReq) {
        try {
            //获取token
            String token = getToken();

            String url = dtuipConfig.getServerUrl() + DtuipConstant.API_SWITCHERCONTROLLER;

            DtuipSwitcherControllerReq req = new DtuipSwitcherControllerReq();
            req.setSwitcher(dtuipSwitcherControllerReq.getSwitcher());
            req.setDeviceNo(dtuipSwitcherControllerReq.getDeviceNo());
            req.setSensorId(dtuipSwitcherControllerReq.getSensorId());
            req.setUserId(dtuipConfig.getUserId());


            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, DtuipConstant.AUTHORIZATION_PREFIX_API + token)
                .header(DtuipConstant.HEADER_TLINKAPPID, dtuipConfig.getClientId())
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<DtuipSwitcherResp>() {
                });
        } catch (Exception e) {
            log.error("请求埭溪雨水反控接口 -> 阀门反控,异常 -> {}", e);
        }
        return null;
    }
}
