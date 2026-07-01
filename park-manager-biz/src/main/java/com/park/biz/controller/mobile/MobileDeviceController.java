package com.park.biz.controller.mobile;

import javax.validation.constraints.NotNull;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.biz.domain.bo.drain.DrainDeviceListBo;
import com.park.biz.domain.bo.drain.SensorDataListBo;
import com.park.biz.domain.vo.drain.DeviceVideoVo;
import com.park.biz.domain.vo.drain.DrainDeviceVo;
import com.park.biz.domain.vo.drain.SensorDataVo;
import com.park.biz.manager.DeviceManager;
import com.park.biz.service.drain.IDrainDeviceService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.QueryGroup;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "移动端-设备接口", tags = { "移动端-设备接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/mobile/device")
public class MobileDeviceController extends BaseController {

    private final IDrainDeviceService iDrainDeviceService;
    private final DeviceManager deviceManager;

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备列表")
    @GetMapping("/list")
    @PreAuthorize("@ss.hasPermi('biz:phone:device-manager')")
    public TableDataInfo<DrainDeviceVo> list(@Validated(QueryGroup.class) DrainDeviceListBo bo, PageQuery pageQuery) {
        return iDrainDeviceService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备详情")
    @GetMapping("/info/{id}")
    public AjaxResult<DrainDeviceVo> info(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iDrainDeviceService.queryById(id));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备上报记录")
    @GetMapping("/reportRecord")
    public TableDataInfo<SensorDataVo> reportRecord(SensorDataListBo bo) {
        return iDrainDeviceService.deviceReportRecord(bo);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备实时视频")
    @GetMapping("/video/{id}")
    @PreAuthorize("@ss.hasPermi('biz:phone:video-monitor')")
    public AjaxResult<DeviceVideoVo> deviceVideo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        iDrainDeviceService.checkAllowed(id);
        return AjaxResult.success(deviceManager.guhjDeviceVideo(id));
    }
}
