package com.park.biz.third.jiapu.henLanYun;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.jiapu.henLanYun.config.HLYDeviceConfig;
import com.park.biz.third.jiapu.henLanYun.constant.HLYDeviceConstant;
import com.park.biz.third.jiapu.henLanYun.req.HLYDeviceGetDeviceReq;
import com.park.biz.third.jiapu.henLanYun.req.HLYDeviceGetTokenReq;
import com.park.biz.third.jiapu.henLanYun.req.HLYDeviceSensorDataReq;
import com.park.biz.third.jiapu.henLanYun.resp.HLYDeviceListResp;
import com.park.biz.third.jiapu.henLanYun.resp.HLYDeviceResp;
import com.park.biz.third.jiapu.henLanYun.resp.HLYDeviceSensorDataResp;
import com.park.biz.third.jiapu.henLanYun.resp.HLYDeviceTokenResp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 恒蓝云第三方接口
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HLYDeviceApiManager {

    private final HLYDeviceConfig hlyDeviceConfig;
    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        HLYDeviceTokenResp tokenResp = api_getToken();
        if (tokenResp == null) {
            return null;
        }
        return tokenResp.getData();
    }


    /**
     * 请求接口-获取token
     *
     * @return
     */
    public HLYDeviceTokenResp api_getToken() {
        try {
            String url = hlyDeviceConfig.getServerUrl() + HLYDeviceConstant.API_TOKEN;
            HLYDeviceGetTokenReq req = new HLYDeviceGetTokenReq();
            req.setUserPhone(hlyDeviceConfig.getUserPhone());
            req.setUserCode(hlyDeviceConfig.getUserCode());
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.get(url)
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            System.out.println(result+"==========result===========");

            return JSON.parseObject(result,
                new TypeReference<HLYDeviceTokenResp>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 01-获取accessToken(授权码),异常 -> {}", e);
        }
        return null;
    }

    /**
     * 请求接口-设备列表
     *
     * @return
     */
    public HLYDeviceListResp<HLYDeviceResp> api_getDeviceList() {
        try {
            //获取token
            String token = getToken();
            System.out.println("token="+token);

            String url = hlyDeviceConfig.getServerUrl() + HLYDeviceConstant.API_GETDEVICE;

            HLYDeviceGetDeviceReq req = new HLYDeviceGetDeviceReq();
            req.setUserPhone(hlyDeviceConfig.getUserPhone());
            req.setAccessToken(token);

            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.get(url)
                .form(reqMap)
                .timeout(20000)
                .execute().body();


            System.out.println(result+"==========result===========");

            //json数据转化为 设备数据
            return JSON.parseObject(result,
                new TypeReference<HLYDeviceListResp<HLYDeviceResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口绍兴雨水管网 -> 设备列表,异常 -> {}", e);
        }
        return null;
    }


    /**
     * 03-获取设备数据
     * @return
     */
    public HLYDeviceListResp<HLYDeviceSensorDataResp> api_getDeviceSensorDataList(String devId) {
        try {
            //获取token
            String token = getToken();
            System.out.println("token="+token);
            String url = hlyDeviceConfig.getServerUrl() + HLYDeviceConstant.API_GETDEVICESENSORDATAS;
            HLYDeviceSensorDataReq req = new HLYDeviceSensorDataReq();
            req.setDevGId(devId);
            req.setUserPhone(hlyDeviceConfig.getUserPhone());
            req.setAccessToken(token);
            Map<String, Object> reqMap = BeanUtil.beanToMap(req);
            String result = HttpRequest.get(url)
                .form(reqMap)
                .timeout(20000)
                .execute().body();
            System.out.println(result+"==========result===========");


            //数据信息按照接口返回格式 转化 RainListResp
            return JSON.parseObject(result,
                new TypeReference<HLYDeviceListResp<HLYDeviceSensorDataResp>>() {
                });
        } catch (Exception e) {
            log.error("请求接口 -> 03-获取设备数据,异常 -> {}", e);
        }
        return null;
    }
}
