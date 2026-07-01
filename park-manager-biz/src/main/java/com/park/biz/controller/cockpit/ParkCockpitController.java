package com.park.biz.controller.cockpit;

import com.park.biz.domain.bo.drain.SensorDataListBo;
import com.park.biz.domain.dto.SensorMeanGroupDataDto;
import com.park.biz.domain.vo.PointInfoVo;
import com.park.biz.domain.vo.PointVo;
import com.park.biz.domain.vo.cockpit.*;
import com.park.biz.domain.vo.drain.DeviceVideoVo;
import com.park.biz.domain.vo.drain.DrainCameraVo;
import com.park.biz.domain.vo.drain.SensorDataVo;
import com.park.biz.manager.AlarmManager;
import com.park.biz.manager.DeviceManager;
import com.park.biz.manager.PointManager;
import com.park.biz.service.cockpit.IParkCockpitService;
import com.park.biz.service.company.ICompanyTraceabilityService;
import com.park.biz.service.drain.IDrainDeviceService;
import com.park.biz.third.video.HIKVISIONManager;
import com.park.biz.third.video.resp.HIKVISIONCameraUrlResp;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.page.TableDataInfo;
import io.swagger.annotations.*;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 园区管理驾驶舱
 *
 * @author huangr
 */
@Api(tags = "驾驶舱接口")
@RequiredArgsConstructor
@RestController
@RequestMapping("/cockpit")
public class ParkCockpitController {

    private final PointManager pointManager;
    private final DeviceManager deviceManager;
    private final IParkCockpitService parkCockpitService;
    private final IDrainDeviceService iDrainDeviceService;
    private final ICompanyTraceabilityService iCompanyTraceabilityService;
    private final HIKVISIONManager hikvisionManager;
    private final AlarmManager alarmManager;

    /**
     * 企业概况-数量统计
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("企业概况-数量统计")
    @GetMapping("/ent/num")
    public AjaxResult<EntNumResponse> entNum() {
        EntNumResponse map = parkCockpitService.entNum();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("企业概况-近一周各状态码数量")
    @GetMapping("/ent/codeNum")
    public AjaxResult<List<NameType>> entCodeNum() {
        return parkCockpitService.entCodeNum();
    }

    /**
     * 智能感知
     *
     * @return 饼状图数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("智能感知")
    @GetMapping("/intellisenseAll")
    public AjaxResult<List<List<NameValue>>> intellisenseAll() {
        List<List<NameValue>> map = parkCockpitService.intellisenseAll();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设施概况统计")
    @GetMapping("/device/num")
    public AjaxResult<DeviceNumResponse> deviceNum() {
        DeviceNumResponse map = parkCockpitService.deviceNum();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检维护统计")
    @GetMapping("/patrol/num")
    public AjaxResult<List<NameData>> patrolNum() {
        List<NameData> map = parkCockpitService.patrolNum();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检维护统计-累计巡检")
    @GetMapping("/patrol/totalNum")
    public AjaxResult<List<NameValue>> patrolTotalNum() {
        List<NameValue> map = parkCockpitService.patrolTotalNum();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("河道水质")
    @GetMapping("/water/level")
    public AjaxResult<List<WaterLevelResponse>> waterLevel() {
        List<WaterLevelResponse> waterLevelResponses = parkCockpitService.waterLevel();
        return AjaxResult.success(waterLevelResponses);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("驾驶舱长-设备告警&问题上报")
    @GetMapping("/alarm/num")
    public AjaxResult<List<NameValue>> alarmAndProblem() {
        List<NameValue> map = parkCockpitService.alarmAndProblem();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("异常概况")
    @GetMapping("/alarm/alarmNum")
    public AjaxResult<List<NameValue>> alarmNum() {
        List<NameValue> map = parkCockpitService.alarmNum();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("协同处置")
    @GetMapping("/alarm/solve")
    public AjaxResult<List<NameType>> alarmSolve() {
        List<NameType> map = parkCockpitService.alarmSolve();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("事件归档")
    @GetMapping("/alarm/archives")
    public AjaxResult<List<NameData>> alarmArchives() {
        List<NameData> map = parkCockpitService.alarmArchives();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("水量统计")
    @GetMapping("/water/waterStat")
    public AjaxResult<List<NameData>> waterStat() {
        List<NameData> map = parkCockpitService.waterStat();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("数据归集")
    @GetMapping("/dataCollection")
    public AjaxResult<List<NameValue>> dataCollection() {
        List<NameValue> map = parkCockpitService.dataCollection();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("点位列表")
    @GetMapping("/point/list")
    public AjaxResult<List<PointVo>> pointList(@RequestParam(value = "pointType", required = false) String pointType) {
        return AjaxResult.success(pointManager.pointListForMany(pointType));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("点位详情")
    @GetMapping("/point/info")
    public AjaxResult<PointInfoVo> pointInfo(@RequestParam("pointId") Long pointId,
        @RequestParam("pointType") Integer pointType) {
        return AjaxResult.success(pointManager.pointInfo(pointId, pointType));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备上报记录")
    @GetMapping("/device/reportRecord")
    public TableDataInfo<SensorDataVo> reportRecord(SensorDataListBo bo) {
        return iDrainDeviceService.deviceReportRecord(bo);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备上报记录(平均值分组)")
    @GetMapping("/device/reportRecordMeanGroup")
    public AjaxResult<List<SensorMeanGroupDataDto>> reportRecordMeanGroup(SensorDataListBo bo) {
        return AjaxResult.success(iDrainDeviceService.deviceReportRecordMeanGroup(bo));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备实时视频")
    @GetMapping("/device/video/{id}")
    public AjaxResult<DeviceVideoVo> deviceVideo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(deviceManager.guhjDeviceVideo(id));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("企业饼状图数据")
    @GetMapping("/getPieChatData")
    public AjaxResult<Map<String, Object>> getPieChatData() {
        Map<String, Object> map = parkCockpitService.getPieChatData();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("巡检数据")
    @GetMapping("/getLast12MonthsTaskData")
    public AjaxResult<Map<String,Object>> getLast12MonthsTaskData() {
        Map<String,Object> map = parkCockpitService.getLast12MonthsTaskData();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("异常情况")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "type",value = "类型：1本周,2本月,3本年,4所有",dataType = "Integer",required = true),
    })
    @GetMapping("/getAlarmCount")
    public AjaxResult<Map<String,Object>> getAlarmCount(@RequestParam("type") Integer type) {
        Map<String,Object> map = parkCockpitService.getAlarmCount(type);
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("协同数据")
    @GetMapping("/getAlarmInfo7Day")
    public AjaxResult<Map<String,Object>> getAlarmInfo7Day() {
        Map<String,Object> map = parkCockpitService.getAlarmInfo7Day();
        return AjaxResult.success(map);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("溯源数据")
    @GetMapping("/getTraceabilityData")
    public AjaxResult<Map<String, Object>> getTraceabilityData(@RequestParam("deviceId") Long deviceId) {
        Map<String, Object> map = iCompanyTraceabilityService.getTraceabilityData(deviceId);
        return AjaxResult.success(map);
    }
    @com.park.common.annotation.Encrypt
    @ApiOperation("溯源企业数据")
    @GetMapping("/getCockpitCompanyTraceability")
    public AjaxResult<List<CockpitCompanyTraceabilityVo>> getCockpitCompanyTraceability(@RequestParam("deviceId") Long deviceId) {
        List<CockpitCompanyTraceabilityVo> list = iCompanyTraceabilityService.getCockpitCompany(deviceId);
        return AjaxResult.success(list);
    }

    /**
     * @param beginTime
     * @param endTime
     * @param cameraIndexCode
     * return AjaxResult<HIKVISIONCameraUrlResp>
     * @author fanxq
     * @date 2024/12/17
     * @description 获取历史视频
     */
    @com.park.common.annotation.Encrypt
    @GetMapping("/playbackURLs")
    public AjaxResult<HIKVISIONCameraUrlResp> playbackURLs(@RequestParam("beginTime") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date beginTime, @RequestParam("endTime") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime, @RequestParam("cameraIndexCode") String cameraIndexCode) {
        HIKVISIONCameraUrlResp s = hikvisionManager.playbackURLs(cameraIndexCode,beginTime,endTime);
        return AjaxResult.success(s);
    }

    /**
     * @param cameraIndexCode
     * return AjaxResult<HIKVISIONCameraUrlResp>
     * @author fanxq
     * @date 2024/12/17
     * @description 获取实时视频
     */
    @com.park.common.annotation.Encrypt
    @GetMapping("/previewURLs")
    public AjaxResult<HIKVISIONCameraUrlResp> previewURLs(@RequestParam("cameraIndexCode") String cameraIndexCode) {
        HIKVISIONCameraUrlResp s = hikvisionManager.previewURLs(cameraIndexCode);
        return AjaxResult.success(s);
    }

    /**
     * @param deviceSerial
     * return AjaxResult<List<DrainCameraVo>>
     * @author fanxq
     * @date 2024/12/17
     * @description 根据设备编号获取视频通道
     */
    @com.park.common.annotation.Encrypt
    @GetMapping("/getCameras")
    public AjaxResult<List<DrainCameraVo>> getCameras(@RequestParam("deviceSerial") String deviceSerial) {
        List<DrainCameraVo> cameras = deviceManager.getCameras(deviceSerial);
        return AjaxResult.success(cameras);
    }

    /**
     * @param
     * return AjaxResult<List<DrainCameraVo>>
     * @author fanxq
     * @date 2024/12/24
     * @description 历史视频列表
     */
    @com.park.common.annotation.Encrypt
    @GetMapping("/getPlayBackList")
    public AjaxResult<List<DrainCameraVo>> getPlayBackList() {
        List<DrainCameraVo> cameras = deviceManager.getPlayBackList();
        return AjaxResult.success(cameras);
    }
}
