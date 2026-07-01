package com.park.biz.controller.eventCenter;

import com.park.activiti.domain.bo.FlAlarmInfoBo;
import com.park.activiti.domain.vo.ActivitiNameType;
import com.park.activiti.domain.vo.FlAlarmInfoVo;
import com.park.activiti.service.IFlAlarmInfoService;
import com.park.biz.domain.bo.company.CompanyWaterBalanceRecordBo;
import com.park.biz.domain.bo.event.EventStatsListBo;
import com.park.biz.domain.vo.cockpit.NameType;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo;
import com.park.biz.domain.vo.epc.EpcStatDay;
import com.park.biz.domain.vo.event.EventStatsVo;
import com.park.biz.domain.vo.event.StatsArchiveVo;
import com.park.biz.domain.vo.event.StatsCompanyVo;
import com.park.biz.service.company.ICompanyWaterBalanceRecordService;
import com.park.biz.service.epc.IEpcStatService;
import com.park.biz.service.event.IEventStatsService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.YesNoEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 数据统计Controller
 *
 * @author yz
 * @date 2022-01-29
 */
@Validated
@Api(value = "数据统计控制器", tags = { "统计报表" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/eventStats")
public class EventStatsController extends BaseController {

    private final IEventStatsService iEventStatsService;
    private final IEpcStatService iEpcStatService;
    private final IFlAlarmInfoService iFlAlarmInfoService;
    private final ICompanyWaterBalanceRecordService iCompanyWaterBalanceRecordService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("统计报表-列表")
    @GetMapping("/list")
    public TableDataInfo<EventStatsVo> list(EventStatsListBo bo, PageQuery pageQuery) {
        return iEventStatsService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("统计报表-详情")
    @GetMapping("/info/{month}")
    public AjaxResult<EventStatsVo> info(@PathVariable("month") String month) {
        return AjaxResult.success(iEventStatsService.queryByMonth(month));
    }

    /**
     * 企业环保码当日统计
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("企业环保档案-环保码当日统计")
    @GetMapping("/epcDayStat")
    public AjaxResult<EpcStatDay> epcDayStat() {
        return iEpcStatService.toDayStat();
    }

    /**
     * 设备报警列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("设备报警列表")
    @GetMapping("/alarmInfoList")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "type", value = "统计类型，1：7天，2:30天，3：90天", required = true),
    })
    public TableDataInfo<FlAlarmInfoVo> alarmInfoList(Integer type, PageQuery pageQuery) {

        Calendar instance = Calendar.getInstance();
        Date start;
        Date end = instance.getTime();

        //设置开始时间为当天0点0分0秒
        instance.set(Calendar.HOUR_OF_DAY, 0);
        instance.set(Calendar.MINUTE, 0);
        instance.set(Calendar.SECOND, 0);
        if (type == 1) {
            instance.add(Calendar.DAY_OF_YEAR, -6);
            start = instance.getTime();
        } else if (type == 2) {
            instance.add(Calendar.DAY_OF_YEAR, -29);
            start = instance.getTime();
        } else {
            instance.add(Calendar.DAY_OF_YEAR, -89);
            start = instance.getTime();
        }

        FlAlarmInfoBo bo = new FlAlarmInfoBo();
        bo.setSearchStartTime(start);
        bo.setSearchEndTime(end);
        return iFlAlarmInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 监控设备告警统计
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("监控设备告警统计")
    @GetMapping("/alarmStat")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "type", value = "统计类型，1：7天，2:30天，3：90天", required = true),
    })
    public AjaxResult<List<ActivitiNameType>> alarmStat(Integer type) {

        AjaxResult<List<ActivitiNameType>> listAjaxResult = iFlAlarmInfoService.alarmStat(type);

        return listAjaxResult;
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("企业统计")
    @GetMapping("/statsCompany")
    public AjaxResult<StatsCompanyVo> statsCompany() {
        return AjaxResult.success(iEventStatsService.statsCompany());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("监管概况统计")
    @GetMapping("/statsSupervisionOverview")
    public AjaxResult<List<NameType>> statsSupervisionOverview(@RequestParam("year") String year) {
        return AjaxResult.success(iEventStatsService.statsSupervisionOverview(year));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("水平衡核算异常列表")
    @GetMapping("/waterBalanceErrorList")
    public TableDataInfo<CompanyWaterBalanceRecordVo> waterBalanceErrorList(
        CompanyWaterBalanceRecordBo bo, PageQuery pageQuery) {
        bo.setIsError(YesNoEnum.YES.getCode());
        return iCompanyWaterBalanceRecordService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("档案统计")
    @GetMapping("/statsArchive")
    public AjaxResult<StatsArchiveVo> statsArchive() {
        return AjaxResult.success(iEventStatsService.statsArchive());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("排水设施感知统计")
    @GetMapping("/statsDrainFacilityPerception")
    public AjaxResult<List<NameType>> statsDrainFacilityPerception() {
        return AjaxResult.success(iEventStatsService.statsDrainFacilityPerception());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("预警数量统计")
    @GetMapping("/getAlarmCountDevice")
    public AjaxResult<List<NameValue>> getAlarmCountDevice() {
        return AjaxResult.success(iEventStatsService.getAlarmCountDevice());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("预警处置统计")
    @GetMapping("/getAlarmStateCount")
    public AjaxResult<List<NameValue>> getAlarmStateCount() {
        return AjaxResult.success(iEventStatsService.getAlarmStateCount());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("企业预警排序")
    @GetMapping("/getCompanyAlarmData")
    public AjaxResult<List<NameValue>> getCompanyAlarmData(@RequestParam("year") String year) {
        return AjaxResult.success(iEventStatsService.getCompanyAlarmData(year));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("事件统计-预警统计")
    @GetMapping("/getAlarmCount")
    public AjaxResult<List<NameValue>> getAlarmCount() {
        return AjaxResult.success(iEventStatsService.getAlarmCount());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("事件统计-预警指标统计饼状图")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "type",value = "类型：1排污,2雨水,3河道",dataType = "Integer",required = true),
    })
    @GetMapping("/getPieChatAlarmData")
    public AjaxResult<List<NameValue>> getPieChatAlarmData(@RequestParam("type") Integer type) {
        return AjaxResult.success(iEventStatsService.getPieChatAlarmData(type));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("事件统计-处置进度统计")
    @GetMapping("/getAllAlarmStateCount")
    public AjaxResult<List<NameValue>> getAllAlarmStateCount() {
        return AjaxResult.success(iEventStatsService.getAllAlarmStateCount());
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("污染源概况-监控概况")
    @GetMapping("/getMonitorCount")
    public AjaxResult<List<NameValue>> getMonitorCount() {
        return AjaxResult.success(iEventStatsService.getMonitorCount());
    }
}
