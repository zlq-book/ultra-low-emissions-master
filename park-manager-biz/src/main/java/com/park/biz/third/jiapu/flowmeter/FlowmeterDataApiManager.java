package com.park.biz.third.jiapu.flowmeter;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.park.biz.third.jiapu.flowmeter.config.FlowmeterConfig;
import com.park.biz.third.jiapu.flowmeter.req.FlowmeterDataDeviceDto;
import com.park.biz.third.jiapu.flowmeter.resp.FlowmeterDataOneListResp;
import com.park.biz.third.jiapu.flowmeter.resp.FlowmeterDataTwoListResp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;

/**
 * THK接口数据获取
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FlowmeterDataApiManager {
    private final FlowmeterConfig flowmeterConfig;
    /**
     * 获取污染源在线监控最新实时数据-设备1接口
     * @return
     */
    public FlowmeterDataOneListResp getFlowmeterDataOne() {
        try {
            long epochMilli = LocalDateTime.now().toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            String ymDate = "" + epochMilli;
            String source = new StringBuilder()
                .append(flowmeterConfig.getMethod()).append('\n')
                .append(flowmeterConfig.getUrl()).append('\n')
                .append(ymDate).append('\n')
                .append(flowmeterConfig.getHost()).append('\n').toString();
            Mac mac = Mac.getInstance(flowmeterConfig.getAlgorithmForMac());
            SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decodeBase64(flowmeterConfig.getAppAecret()), flowmeterConfig.getAlgorithmForMac());
            mac.init(secretKeySpec);
            String signature = Hex.encodeHexString(mac.doFinal(source.getBytes("utf-8")));
            // 获取当前时间
            LocalDateTime now = LocalDateTime.now().withMinute(0).withSecond(0);
            // 获取当前时间减去一小时
            LocalDateTime oneHourBefore = LocalDateTimeUtil.offset(now, -1, ChronoUnit.HOURS);
            // 格式化时间为 yyyy-MM-dd HH:00:00
            String endTime = LocalDateTimeUtil.format(now, DatePattern.NORM_DATETIME_PATTERN);
            String startTime = LocalDateTimeUtil.format(oneHourBefore, DatePattern.NORM_DATETIME_PATTERN);
            FlowmeterDataDeviceDto flowmeterDataDeviceDto = new FlowmeterDataDeviceDto();
            flowmeterDataDeviceDto.setTenantId(flowmeterConfig.getTenantId());
            flowmeterDataDeviceDto.setStartTime(startTime);
            flowmeterDataDeviceDto.setEndTime(endTime);
            String result = HttpRequest.post(flowmeterConfig.getInterfaceUrl() + flowmeterConfig.getUrl())
                .header("InterfaceAuth", flowmeterConfig.getAppId() +"::"+ signature)
                .header("YmDate", ymDate)
                .header("Content-Type", "application/json")
                .body(new ObjectMapper().writeValueAsString(flowmeterDataDeviceDto))
                .timeout(20000)
                .execute()
                .body();
            return JSON.parseObject(result,
                new TypeReference<FlowmeterDataOneListResp>() {
                });
        } catch (Exception e) {
            log.error("请求第三方接口 -> 获取流量计数据接口,异常 -> {}", e);
        }
        return null;
    }

    /**
     * 获取污染源在线监控最新实时数据-设备2接口
     *
     * @return
     */
    public FlowmeterDataTwoListResp getFlowmeterDataTwo() {
        try {
            long epochMilli = LocalDateTime.now().toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
            String ymDate = "" + epochMilli;
            String source = new StringBuilder()
                .append(flowmeterConfig.getMethod()).append('\n')
                .append(flowmeterConfig.getUrl()).append('\n')
                .append(ymDate).append('\n')
                .append(flowmeterConfig.getHost()).append('\n').toString();
            Mac mac = Mac.getInstance(flowmeterConfig.getAlgorithmForMac());
            SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decodeBase64(flowmeterConfig.getAppAecret()), flowmeterConfig.getAlgorithmForMac());
            mac.init(secretKeySpec);
            String signature = Hex.encodeHexString(mac.doFinal(source.getBytes("utf-8")));
            // 获取当前时间
            LocalDateTime now = LocalDateTime.now().withMinute(0).withSecond(0);
            // 获取当前时间减去一小时
            LocalDateTime oneHourBefore = LocalDateTimeUtil.offset(now, -1, ChronoUnit.HOURS);
            // 格式化时间为 yyyy-MM-dd HH:00:00
            String endTime = LocalDateTimeUtil.format(now, DatePattern.NORM_DATETIME_PATTERN);
            String startTime = LocalDateTimeUtil.format(oneHourBefore, DatePattern.NORM_DATETIME_PATTERN);
            FlowmeterDataDeviceDto flowmeterDataDeviceDto = new FlowmeterDataDeviceDto();
            flowmeterDataDeviceDto.setTenantId(flowmeterConfig.getTenantId());
            flowmeterDataDeviceDto.setStartTime(startTime);
            flowmeterDataDeviceDto.setEndTime(endTime);
            String result = HttpRequest.post(flowmeterConfig.getInterfaceUrl() + flowmeterConfig.getUrl())
                .header("InterfaceAuth", flowmeterConfig.getAppId() +"::"+ signature)
                .header("YmDate", ymDate)
                .header("Content-Type", "application/json")
                .body(new ObjectMapper().writeValueAsString(flowmeterDataDeviceDto))
                .timeout(20000)
                .execute()
                .body();
            return JSON.parseObject(result,
                new TypeReference<FlowmeterDataTwoListResp>() {
                });
        } catch (Exception e) {
            log.error("请求第三方接口 -> 获取流量计数据接口,异常 -> {}", e);
        }
        return null;
    }
}
