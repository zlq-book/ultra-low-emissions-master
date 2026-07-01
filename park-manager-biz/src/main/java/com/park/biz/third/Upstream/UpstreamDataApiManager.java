package com.park.biz.third.Upstream;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.Upstream.config.UpstreamDataConfig;
import com.park.biz.third.Upstream.req.AssociatedDeviceDto;
import com.park.biz.third.Upstream.req.EnterpriseBasicInfoDto;
import com.park.biz.third.Upstream.req.ValveMonitorInfoDto;
import com.park.biz.third.Upstream.resp.UpstreamDataResp;
import com.park.biz.third.daixiRiver.constant.DaixiRiverConstant;
import com.park.biz.third.daixiRiver.req.DaixiRiverGetTokenReq;
import com.park.biz.third.daixiRiver.resp.DaixiRiverTokenResp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 省数据上游同步（阀门、企业信息同步）
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UpstreamDataApiManager {
    private final UpstreamDataConfig upstreamDataConfig;


    /**
     * 企业基础信息上报
     *
     * @return
     */
    public UpstreamDataResp api_enterinfo(List<EnterpriseBasicInfoDto> enterpriseList) {
        try {
            if(enterpriseList.isEmpty()){
                return null;
            }
            String url = upstreamDataConfig.getEnterinfoUrl();
            String result = HttpRequest.post(url)
                .body(JSON.toJSONString(enterpriseList))
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<UpstreamDataResp>() {
                });
        } catch (Exception e) {
            log.error("请求企业基础信息接口 -> 同步企业基础信息,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 企业关联设备信息上报
     *
     * @return
     */
    public UpstreamDataResp api_valverelation(List<AssociatedDeviceDto> associatedDeviceDtoList) {
        try {
            if(associatedDeviceDtoList.isEmpty()){
                return null;
            }
            String url = upstreamDataConfig.getValverelationUrl();
            String result = HttpRequest.post(url)
                .body(JSON.toJSONString(associatedDeviceDtoList))
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<UpstreamDataResp>() {
                });
        } catch (Exception e) {
            log.error("请求企业关联设备信息接口 -> 同步企业关联设备信息,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 阀门监控信息上报
     *
     * @return
     */
    public UpstreamDataResp api_operationlog(List<ValveMonitorInfoDto> valveMonitorInfoDtoList) {
        try {
            if(valveMonitorInfoDtoList.isEmpty()){
                return null;
            }
            String url = upstreamDataConfig.getOperationlogUrl();
            String result = HttpRequest.post(url)
                .body(JSON.toJSONString(valveMonitorInfoDtoList))
                .timeout(20000)
                .execute().body();
            return JSON.parseObject(result,
                new TypeReference<UpstreamDataResp>() {
                });
        } catch (Exception e) {
            log.error("请求阀门监控信息接口 -> 同步阀门监控信息,异常 -> {}", e);
        }
        return null;
    }

}
