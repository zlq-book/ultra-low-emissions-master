package com.park.biz.third.gmhj;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.gmhj.config.GmhjConfig;
import com.park.biz.third.gmhj.constant.GmhjConstant;
import com.park.biz.third.gmhj.req.GmhjBaseReq;
import com.park.biz.third.gmhj.req.GmhjGetValveStatusReq;
import com.park.biz.third.gmhj.req.GmhjGetViodeAddressReq;
import com.park.biz.third.gmhj.req.GmhjQueryBizMonitorListReq;
import com.park.biz.third.gmhj.req.GmhjQueryYzWellDataListReq;
import com.park.biz.third.gmhj.req.GmhjSetValveStatusReq;
import com.park.biz.third.gmhj.resp.GmhjBaseResp;
import com.park.biz.third.gmhj.resp.GmhjGetValveStatusResp;
import com.park.biz.third.gmhj.resp.GmhjGetViodeAddressResp;
import com.park.biz.third.gmhj.resp.GmhjQueryBaseFacilityListResp;
import com.park.biz.third.gmhj.resp.GmhjQueryBizMonitorListResp;
import com.park.biz.third.gmhj.resp.GmhjQueryYzWellDataListResp;
import com.park.biz.third.gmhj.resp.GmhjQueryYzWellFacilityListResp;
import com.park.biz.third.gmhj.util.SignClient;

import org.springframework.stereotype.Service;

import java.util.Map;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.HttpUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class GmhjApiManager {

    private final GmhjConfig gmhjConfig;

    private GmhjBaseReq initGmhjReq() {
        GmhjBaseReq baseReq = new GmhjBaseReq();
        baseReq.setAppid(gmhjConfig.getAppId());
        baseReq.setSecretKey(gmhjConfig.getSecretKey());
        baseReq.setTimestamp(String.valueOf(System.currentTimeMillis()));
        return baseReq;
    }

    private GmhjBaseReq initGmhjReq(GmhjBaseReq baseReq) {
        baseReq.setAppid(gmhjConfig.getAppId());
        baseReq.setSecretKey(gmhjConfig.getSecretKey());
        baseReq.setTimestamp(String.valueOf(System.currentTimeMillis()));
        return baseReq;
    }

    /**
     * 请求河长接口-获取设备列表
     *
     * @return
     */
    public GmhjBaseResp<GmhjQueryBaseFacilityListResp> sendApi_queryBaseFacilityList() {
        try {
            String url = gmhjConfig.getServerUrl() + GmhjConstant.API_QUERY_BASE_FACILITY_LIST;
            GmhjBaseReq req = initGmhjReq();
            Map reqParam = BeanUtil.beanToMap(req);
            Map signParam = SignClient.sign(reqParam);
            String jsonObject = HttpUtil.get(url, signParam);
            GmhjBaseResp<GmhjQueryBaseFacilityListResp> gmhjBaseResp = JSON.parseObject(jsonObject,
                new TypeReference<GmhjBaseResp<GmhjQueryBaseFacilityListResp>>() {
                });
            return gmhjBaseResp;
        } catch (Exception e) {
            log.error("请求河长接口-获取设备列表,异常", e);
        }
        return null;
    }

    /**
     * 请求河长接口-获取设备历史数据
     *
     * @return
     */
    public GmhjBaseResp<GmhjQueryBizMonitorListResp> sendApi_queryBizMonitorList(GmhjQueryBizMonitorListReq req) {
        try {
            String url = gmhjConfig.getServerUrl() + GmhjConstant.API_QUERY_BIZ_MONITOR_LIST;
            initGmhjReq(req);
            Map reqParam = BeanUtil.beanToMap(req);
            Map signParam = SignClient.sign(reqParam);
            String jsonObject = HttpUtil.get(url, signParam);
            return JSON.parseObject(jsonObject,
                new TypeReference<GmhjBaseResp<GmhjQueryBizMonitorListResp>>() {
                });
        } catch (Exception e) {
            log.error("请求河长接口-获取设备历史数据,异常", e);
        }
        return null;
    }

    /**
     * 请求河长接口-获取设备实时视频
     *
     * @return
     */
    public GmhjBaseResp<GmhjGetViodeAddressResp> sendApi_getViodeAddress(GmhjGetViodeAddressReq req) {
        try {
            String url = gmhjConfig.getServerUrl() + GmhjConstant.API_GET_VIODE_ADDRESS;
            initGmhjReq(req);
            Map reqParam = BeanUtil.beanToMap(req);
            Map signParam = SignClient.sign(reqParam);
            String jsonObject = HttpUtil.get(url, signParam);
            return JSON.parseObject(jsonObject,
                new TypeReference<GmhjBaseResp<GmhjGetViodeAddressResp>>() {
                });
        } catch (Exception e) {
            log.error("请求河长接口-获取设备实时视频,异常", e);
        }
        return null;
    }

    /**
     * 请求井下接口-获取井下设备列表
     *
     * @return
     */
    public GmhjBaseResp<GmhjQueryYzWellFacilityListResp> sendApi_queryYzWellFacilityList() {
        try {
            String url = gmhjConfig.getServerUrl() + GmhjConstant.API_QUERY_YZ_WELL_FACILITY_LIST;
            GmhjBaseReq req = initGmhjReq();
            Map reqParam = BeanUtil.beanToMap(req);
            Map signParam = SignClient.sign(reqParam);
            String jsonObject = HttpUtil.get(url, signParam);
            return JSON.parseObject(jsonObject,
                new TypeReference<GmhjBaseResp<GmhjQueryYzWellFacilityListResp>>() {
                });
        } catch (Exception e) {
            log.error("请求井下接口-获取井下设备列表,异常", e);
        }
        return null;
    }

    /**
     * 请求井下接口-获取设备历史数据
     *
     * @return
     */
    public GmhjBaseResp<GmhjQueryYzWellDataListResp> sendApi_queryYzWellDataList(GmhjQueryYzWellDataListReq req) {
        try {
            String url = gmhjConfig.getServerUrl() + GmhjConstant.API_QUERY_YZ_WELL_DATA_LIST;
            initGmhjReq(req);
            Map reqParam = BeanUtil.beanToMap(req);
            Map signParam = SignClient.sign(reqParam);
            String jsonObject = HttpUtil.get(url, signParam);
            return JSON.parseObject(jsonObject,
                new TypeReference<GmhjBaseResp<GmhjQueryYzWellDataListResp>>() {
                });
        } catch (Exception e) {
            log.error("请求井下接口-获取设备历史数据,异常", e);
        }
        return null;
    }

    /**
     * 请求井下接口-电磁阀控制
     *
     * @return
     */
    public GmhjBaseResp sendApi_setValveStatus(GmhjSetValveStatusReq req) {
        try {
            String url = gmhjConfig.getServerUrl() + GmhjConstant.API_SET_VALVE_STATUS;
            initGmhjReq(req);
            Map reqParam = BeanUtil.beanToMap(req);
            Map signParam = SignClient.sign(reqParam);
            String jsonObject = HttpUtil.get(url, signParam);
            return JSON.parseObject(jsonObject,
                new TypeReference<GmhjBaseResp>() {
                });
        } catch (Exception e) {
            log.error("请求井下接口-电磁阀控制,异常", e);
        }
        return null;
    }

    /**
     * 请求井下接口-获取阀门信息
     *
     * @return
     */
    public GmhjBaseResp<GmhjGetValveStatusResp> sendApi_getValveStatus(GmhjGetValveStatusReq req) {
        try {
            String url = gmhjConfig.getServerUrl() + GmhjConstant.API_GET_VALVE_STATUS;
            initGmhjReq(req);
            Map reqParam = BeanUtil.beanToMap(req);
            Map signParam = SignClient.sign(reqParam);
            String jsonObject = HttpUtil.get(url, signParam, 5 * 1000);
            return JSON.parseObject(jsonObject,
                new TypeReference<GmhjBaseResp<GmhjGetValveStatusResp>>() {
                });
        } catch (Exception e) {
            log.error("请求井下接口-获取阀门信息,异常", e);
        }
        return null;
    }

}
