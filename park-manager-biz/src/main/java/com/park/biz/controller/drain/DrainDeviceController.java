package com.park.biz.controller.drain;

import com.park.biz.domain.bo.drain.*;
import com.park.biz.domain.dto.RainfallMeanGroupDataDto;
import com.park.biz.domain.dto.SensorMeanGroupDataDto;
import com.park.biz.domain.entity.drain.DrainBelongRiverCourse;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.standard.WaterQualityStandards;
import com.park.biz.domain.vo.drain.*;
import com.park.biz.manager.DeviceManager;
import com.park.biz.manager.DeviceSewageWaterAlarmManager;
import com.park.biz.manager.UpstreamDataManager;
import com.park.biz.service.drain.DrainBelongRiverCourseService;
import com.park.biz.service.drain.IDrainDeviceService;
import com.park.biz.service.standard.WaterQualityStandardsService;
import com.park.biz.third.daixiRiver.req.DaixiRiverSwitcherControllerReq;
import com.park.biz.third.dtuip.req.DtuipSwitcherControllerReq;
import com.park.biz.third.haiNing.valve.req.ValveSwitcherControllerReq;
import com.park.common.annotation.Encrypt;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.exception.ServiceException;
import com.park.common.utils.DateUtils;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 智慧排水-雨污管网监控-排水设施智慧化感知抽象Controller
 *
 * @author yz
 * @date 2022-01-05
 */
@Validated
@Api(value = "智慧排水-雨污管网监控-排水设施智慧化感知抽象控制器", tags = { "智慧排水-设备管理" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/drainDevice")
public class DrainDeviceController extends BaseController {

    private final IDrainDeviceService iDrainDeviceService;
    private final DeviceManager deviceManager;
    private final DeviceSewageWaterAlarmManager deviceSewageWaterAlarmManager;

    private final DrainBelongRiverCourseService drainBelongRiverCourseService;
    private final UpstreamDataManager upstreamDataManager;
    private final WaterQualityStandardsService waterQualityStandardsService;

    @Encrypt
    @ApiOperation("智慧设备-设备列表")
    @GetMapping("/list")
    public TableDataInfo<DrainDeviceVo> list(@Validated(QueryGroup.class) DrainDeviceListBo bo, PageQuery pageQuery) {
        return iDrainDeviceService.queryPageList(bo, pageQuery);
    }

    @Encrypt
    @ApiOperation("智慧河道-所属河道")
    @GetMapping("/getBelongRiverCourse")
    public List<DrainBelongRiverCourse> getBelongRiverCourse() {
        return drainBelongRiverCourseService.list();
    }



//    @ApiOperation("智慧设备-设备列表")
//    @GetMapping("/test")
//    public TableDataInfo<DrainDeviceVo> test(@Validated(QueryGroup.class) DrainDeviceListBo bo, PageQuery pageQuery) {
//        return iDrainDeviceService.queryPageList(bo, pageQuery);
//    }

//    @ApiOperation("智慧设备-根据设备类型获取设备传感器单位")
//    @GetMapping("/test2/{deviceType}")
//    public AjaxResult<List<SensorUnitVo>> test2(@PathVariable Integer deviceType) {
//        return AjaxResult.success(iDrainDeviceService.deviceSensorUnit(deviceType));
//    }

    @Encrypt
    @ApiOperation("降雨量监测-获取降雨量单位")
    @GetMapping("/rainfallSensorUnit/{deviceType}")
    public AjaxResult<List<SensorUnitVo>> rainfallSensorUnit(@PathVariable Integer deviceType) {
        return AjaxResult.success(iDrainDeviceService.rainfallSensorUnit(deviceType));
    }

    @Encrypt
    @ApiOperation("降雨量监测-降雨量列表")
    @GetMapping("/rainfallList")
    public TableDataInfo<DrainDeviceVo> rainfallList(@Validated(QueryGroup.class) DrainDeviceListBo bo, PageQuery pageQuery) {
        return iDrainDeviceService.queryRainfallPageList(bo, pageQuery);
    }

    @Encrypt
    @ApiOperation("降雨量监测-设备上报记录(平均值分组) 折线图统计")
    @GetMapping("/rainfallReportRecordMeanGroup")
    public AjaxResult<List<RainfallMeanGroupDataDto>> rainfallReportRecordMeanGroup(SensorDataListBo bo) {
        return AjaxResult.success(iDrainDeviceService.rainfallRecordMeanGroup(bo));
    }

    @Encrypt
    @ApiOperation("降雨量监测-设备上报记录")
    @GetMapping("/rainfallReportRecord")
    public TableDataInfo<RainfallDataVo> rainfallReportRecord(SensorDataListBo bo) {
        return iDrainDeviceService.RainfallReportRecord(bo);
    }

//    @ApiOperation("智慧设备-设备上报记录(平均值分组) 折线图统计")
//    @GetMapping("/test4")
//    public AjaxResult<List<SensorMeanGroupDataDto>> test4(SensorDataListBo bo) {
//        return AjaxResult.success(iDrainDeviceService.deviceReportRecordMeanGroup(bo));
//    }
//
//    @ApiOperation("智慧设备-设备上报记录")
//    @GetMapping("/test5")
//    public TableDataInfo<SensorDataVo> test5(SensorDataListBo bo) {
//        return iDrainDeviceService.deviceReportRecord(bo);
//    }


    @Encrypt
    @ApiOperation("智慧设备-导出设备")
    @Log(title = "智慧设备-导出设备", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated DrainDeviceListBo bo, HttpServletResponse response) {
        List<DrainDeviceVo> list = iDrainDeviceService.queryList(bo);
        List<SensorUnitVo> sensorUnitList
            = iDrainDeviceService.deviceSensorUnit(bo.getDeviceType().intValue());

        //设置表头
        List<String> columnList = new ArrayList<>();
        columnList.add("设备名称");
        columnList.add("序列号");
        columnList.add("设备类型");
        for (SensorUnitVo sensorUnitVo : sensorUnitList) {
            columnList.add(sensorUnitVo.getSensorName());
        }
        columnList.add("经度");
        columnList.add("纬度");
        columnList.add("位置");
        columnList.add("监测时间");

        //拼装数据
        List<List<Object>> dataList = list.stream().map(vo -> {
                List<Object> data = new ArrayList<>();
                data.add(vo.getDeviceName());
                data.add(vo.getDeviceSerial());
                data.add(vo.getSensorNames());
                for (SensorUnitVo sensorUnitVo : sensorUnitList) {
                    DrainSensorVo sensor = vo.getSensorVoList().stream()
                        .filter(drainSensorVo -> drainSensorVo.getSensorCode().equals(sensorUnitVo.getSensorCode()))
                        .findAny().orElse(null);
                    if (sensor != null) {
                        data.add(sensor.getSensorLatestValue());
                    } else {
                        data.add(null);
                    }
                }
                data.add(vo.getLon());
                data.add(vo.getLat());
                data.add(vo.getLocationName());
                data.add(DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, vo.getDataReportTime()));
                return data;
            })
            .collect(Collectors.toList());

        ExcelUtil.exportExcel(columnList, dataList, "设备数据", response);
    }

    @Encrypt
    @ApiOperation("智慧设备-设备详情")
    @GetMapping("/{id}")
    public AjaxResult<DrainDeviceVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iDrainDeviceService.queryById(id));
    }


    @Encrypt
    @ApiOperation("智慧设备-设备更新")
    @PostMapping("/update")
    public AjaxResult<Void> update(@Validated @RequestBody DrainDevice drainDevice) {
        if (iDrainDeviceService.updateById(drainDevice)){
            return success();
        }else {
            return error();
        }
    }

    @Encrypt
    @ApiOperation("智慧设备-设备删除")
    @GetMapping("/delete/{id}")
    public AjaxResult<Void> deleteById(@ApiParam("主键")
                                           @NotNull(message = "主键不能为空")
                                           @PathVariable("id") Long id) {
        if (iDrainDeviceService.removeById(id)){
            return success();
        }else {
            return error();
        }
    }

    @Encrypt
    @ApiOperation("智慧设备-设备报警设置")
    @Log(title = "智慧设备-设备报警设置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/alarmSet")
    public AjaxResult<Void> alarmSet(@Validated @RequestBody DrainDeviceAlarmSetBo bo) {
        iDrainDeviceService.alarmSet(bo);
        return success();
    }

    @Encrypt
    @ApiOperation("智慧设备-设备关联")
    @Log(title = "智慧设备-设备关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/relation")
    public AjaxResult<Void> relation(@Validated @RequestBody DrainDeviceRelationBo bo) {
        iDrainDeviceService.relation(bo);
        return success();
    }

    @Encrypt
    @ApiOperation("智慧设备-设备上报记录")
    @GetMapping("/reportRecord")
    public TableDataInfo<SensorDataVo> reportRecord(SensorDataListBo bo) {
        return iDrainDeviceService.deviceReportRecord(bo);
    }


    @Encrypt
    @ApiOperation("智慧设备-设备上报记录(平均值分组) 折线图统计")
    @GetMapping("/reportRecordMeanGroup")
    public AjaxResult<List<SensorMeanGroupDataDto>> reportRecordMeanGroup(SensorDataListBo bo) {
        return AjaxResult.success(iDrainDeviceService.deviceReportRecordMeanGroup(bo));
    }

    @Encrypt
    @ApiOperation("智慧设备-导出设备上报记录")
    @Log(title = "智慧设备-导出设备上报记录", businessType = BusinessType.EXPORT)
    @PostMapping("/reportRecord/export")
    public void export(@Validated SensorDataListBo bo, HttpServletResponse response) {
        if (bo.getDeviceId() == null) {
            throw new ServiceException("设备id不能为空");
        }
        DrainDevice device = iDrainDeviceService.getById(bo.getDeviceId());
        if (device == null) {
            throw new ServiceException("设备不存在");
        }
        List<SensorDataVo> list = iDrainDeviceService.deviceReportRecordList(bo);
        //获取传感器因子
        List<SensorUnitVo> sensorUnitList
            = iDrainDeviceService.deviceSensorUnit(device.getDeviceType());
        //设置表头
        List<String> columnList = new ArrayList<>();
        columnList.add("设备名称");
        columnList.add("序列号");
        for (SensorUnitVo sensorUnitVo : sensorUnitList) {
            columnList.add(sensorUnitVo.getSensorName());
        }
        columnList.add("监测时间");
        //拼装数据
        List<List<Object>> dataList = list.stream().map(vo -> {
                List<Object> data = new ArrayList<>();
                data.add(vo.getDeviceName());
                data.add(vo.getDeviceSerial());

                for (SensorUnitVo sensorUnitVo : sensorUnitList) {
                    data.add(vo.getValue(sensorUnitVo.getSensorCode()));
                }
                data.add(DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS,
                    DateUtils.timestampToDate(Long.valueOf(vo.getTimestamp()))));
                return data;
            })
            .collect(Collectors.toList());

        ExcelUtil.exportExcel(columnList, dataList, "设备上报记录", response);
    }

    @Encrypt
    @ApiOperation("智慧设备-开关电磁阀门")
    @Log(title = "智慧设备-开关电磁阀门", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/switchEmValve")
    public AjaxResult<Void> switchEmValve(@Validated @RequestBody DeviceSwitchEmValveBo bo) {
        deviceManager.guhjDeviceSwitchEmValve(bo);
        return success();
    }

    @Encrypt
    @ApiOperation("雨水阀门控制-设备开关下行控制")
    @Log(title = "雨水阀门控制-设备开关下行控制", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/switcherController")
    public AjaxResult<Void> switcherController(@Validated @RequestBody ValveSwitcherControllerReq bo) {
        Boolean flag = deviceManager.valveSwitcherController(bo);
        if(flag){
            return AjaxResult.success("操作成功！");
        }else{
            return AjaxResult.success("该阀门正在运行中，请稍后再试");
        }
    }

    @Encrypt
    @ApiOperation("水质类别标准")
    @PostMapping("/waterQualityStandards")
    public TableDataInfo<WaterQualityStandards> waterQualityStandards(PageQuery pageQuery) {
        return waterQualityStandardsService.queryPageList(pageQuery);
    }

    @Encrypt
    @ApiOperation("智慧设备-设备实时视频")
    @GetMapping("/video/{id}")
    public AjaxResult<DeviceVideoVo> deviceVideo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(deviceManager.guhjDeviceVideo(id));
    }

    @Encrypt
    @ApiOperation("智慧设备-设备预警设置")
    @Log(title = "智慧设备-设备预警设置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/warnSet")
    public AjaxResult<Void> warnSet(@Validated @RequestBody DrainDeviceWarnSetBo bo) {
        iDrainDeviceService.warnSet(bo);
        return success();
    }

    @Encrypt
    @ApiOperation("智慧设备-根据设备类型获取设备传感器单位")
    @GetMapping("/deviceSensorUnit/{deviceType}")
    public AjaxResult<List<SensorUnitVo>> deviceSensorUnit(@PathVariable Integer deviceType) {
        return AjaxResult.success(iDrainDeviceService.deviceSensorUnit(deviceType));
    }

    @Encrypt
    @ApiOperation("计算污水基础流量")
    @GetMapping("/sewageBaseFlow")
    public AjaxResult sewageBaseFlow() {
        return AjaxResult.success(deviceSewageWaterAlarmManager.sewageBaseFlow());
    }

    @Encrypt
    @ApiOperation("智慧设备-设备关联列表")
    @GetMapping("/deviceRelationList")
    public AjaxResult<List<DrainDeviceRelationVo>> deviceRelationList(DrainDeviceRelationListBo bo) {
        return AjaxResult.success(iDrainDeviceService.deviceRelationList(bo));
    }

    @Encrypt
    @ApiOperation("智慧设备-设备类型")
    @GetMapping("/deviceTypeList")
    public AjaxResult<Map<String, Integer>> deviceTypeList() {
        return AjaxResult.success(iDrainDeviceService.deviceType());
    }

    @Encrypt
    @ApiOperation("智慧设备-根据设备类型查询设备名称")
    @GetMapping("/getListByDeviceType/{deviceType}")
    public AjaxResult<List<DrainDeviceVo>> getListByDeviceType(@PathVariable Integer deviceType) {
        return AjaxResult.success(iDrainDeviceService.getListByDeviceType(deviceType));
    }

    @Encrypt
    @ApiOperation("智慧设备-根据设备id查询传感器因子")
    @GetMapping("/getSensorByDeviceId/{deviceId}")
    public AjaxResult<List<SensorUnitVo>> getSensorByDeviceId(@PathVariable Integer deviceId) {
        return AjaxResult.success(iDrainDeviceService.getSensorByDeviceId(deviceId));
    }
}
