package com.park.biz.controller.third;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.manager.DeviceManager;
import com.park.biz.service.company.ICompanyService;
import com.park.biz.third.sjmh.resp.SjmhPolluteWasteWaterDataResp;
import com.park.biz.third.sjmh.resp.SjmhPolluteWasteWaterResp;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.enums.DelFlagEnum;

import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Validated
@Api(value = "提供第三方接口-生态环境厅", tags = { "第三方接口-生态环境厅" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/sjmh")
public class ThirdSjmhController extends BaseController {

    private final DeviceManager deviceManager;
    private final ICompanyService companyService;

    /**
     * 废水数据上报
     */
    @ApiOperation("废水数据上报")
    @PostMapping("/wasteWater/report")
    public AjaxResult wasteWaterReport(@RequestBody Map map) {
        log.debug("废水数据上报 -> {}", map);
        SjmhPolluteWasteWaterResp reqList = BeanUtil.fillBeanWithMap(map, new SjmhPolluteWasteWaterResp(), false);
        List<String> companyNameList = companyService.list(
                Wrappers.<Company>query().lambda()
                    .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                    .select(Company::getCompanyName))
            .stream().map(Company::getCompanyName).collect(Collectors.toList());
        reqList.getWRYZXJCFSXSSJ().forEach(req -> {
            try {
                //校验企业是否存在
                if (!companyNameList.contains(req.getQYMC())) {
                    return;
                }
                //解析传感器因子
                SensorReportDataDto sensorReportDataDto = SjmhPolluteWasteWaterDataResp.convertToSensorReportDataDto(
                    req);
                if (sensorReportDataDto == null) {
                    return;
                }
                //获取设备信息
                req.setPKMC(req.getQYMC() + "-" + req.getPKMC());
                DrainDevice drainDevice = deviceManager.syncSjmhWasteWaterDevice(req.getPKBH(), req.getPKMC());
                if (drainDevice == null) {
                    return;
                }
                //上报数据处理
                deviceManager.deviceDataReport(sensorReportDataDto);
            } catch (Exception e) {
                log.error("废水数据上报 -> 数据处理异常 -> {}", e);
            }
        });
        return AjaxResult.success();
    }

}
