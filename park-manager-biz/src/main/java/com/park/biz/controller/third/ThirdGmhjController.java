package com.park.biz.controller.third;

import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.park.biz.third.gmhj.req.*;
import com.park.common.convert.Base64ToMultipartFileConvert;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.system.domain.SysOss;
import com.park.system.service.ISysOssService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.manager.DeviceManager;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;

import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Validated
@Api(value = "提供第三方接口-管迈环境", tags = { "第三方接口-管迈环境" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/gmhj")
public class ThirdGmhjController extends BaseController {

    private final DeviceManager deviceManager;


    private final ISysOssService iSysOssService;

    /**
     * 河长设备数据上报
     */
    @ApiOperation("河长设备数据上报")
    @PostMapping("/bizMonitorDataReport")
    public AjaxResult bizMonitorDataReport(@RequestBody Map map) {
        log.debug("河长设备数据上报 -> {}", map);
        GmhjBizMonitorReportReq req = BeanUtil.fillBeanWithMap(map, new GmhjBizMonitorReportReq(), false);
        //解析数据
        SensorReportDataDto dto = GmhjBizMonitorReportReq.convertToSensorReportDataDto(req);
        deviceManager.deviceDataReport(dto);

        deviceManager.dataForward(req);
        return AjaxResult.success();
    }

    /**
     * 井下设备数据上报
     */
    @ApiOperation("井下设备数据上报")
    @PostMapping("/wellFacilityDataReport")
    public AjaxResult wellFacilityDataReport(@RequestBody Map map) {
        log.info("井下设备数据上报 -> {}", map);
        GmhjYzWellDataReportReq req = BeanUtil.fillBeanWithMap(map, new GmhjYzWellDataReportReq(), false);
        //解析数据
        SensorReportDataDto dto = GmhjYzWellDataReportReq.convertToSensorReportDataDto(req);
        deviceManager.deviceDataReport(dto);

        deviceManager.dataForward(req);
        return AjaxResult.success();
    }

    @ApiOperation("雨排口数据上报")
    @PostMapping("/rainOutletDataReport")
    public AjaxResult<?> rainOutletDataReport (RainOutletDataReportReq req) {
        log.info("入河排口数据上报request:{}", JSON.toJSONString(req));

        try {
            SensorReportDataDto dto = RainOutletDataReportReq.convertToSensorReportDataDto(req);
            deviceManager.deviceDataReport(dto);
            return AjaxResult.success();
        } catch (Exception e) {
            return AjaxResult.error();
        }
    }
    @ApiOperation("入河排口数据上报")
    @PostMapping("/drainOutletDataReport")
    public AjaxResult<?> drainOutletDataReport(DrainOutletDataReportReq req) {
        log.info("雨排口数据上报request:{}", JSON.toJSONString(req));

        try {
            SensorReportDataDto dto = DrainOutletDataReportReq.convertToSensorReportDataDto(req);
            deviceManager.deviceDataReport(dto);
            return AjaxResult.success();
        } catch (Exception e) {
            return AjaxResult.error();
        }
    }
    @ApiOperation("入河排口监控数据上报")
    @PostMapping("/drainOutletPictureReport")
    public AjaxResult<?> drainOutletPictureReport(DrainOutletPictureDataReportReq req) {
        log.info("入河排口监控数据上报request:{}", JSON.toJSONString(req));

        try {
            MultipartFile pictureFile = new Base64ToMultipartFileConvert(req.getDeviceId(),req.getSnapData(),req.getContentType().split("/")[1], req.getContentType());
            iSysOssService.upload(pictureFile);
            return AjaxResult.success();
        } catch (Exception e) {
            return AjaxResult.error();
        }
    }

}
