package com.park.biz.service.event.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.event.EventStatsListBo;
import com.park.biz.domain.dto.MonthStatsDto;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainPipeNetworkArchives;
import com.park.biz.domain.entity.drain.DrainRainSewageWellArchives;
import com.park.biz.domain.entity.event.EventStats;
import com.park.biz.domain.entity.event.EventStatsWarnSensor;
import com.park.biz.domain.entity.event.EventStatsWaterQuality;
import com.park.biz.domain.vo.cockpit.NameType;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.drain.DrainDeviceRelationVo;
import com.park.biz.domain.vo.event.EventStatsVo;
import com.park.biz.domain.vo.event.StatsArchiveVo;
import com.park.biz.domain.vo.event.StatsCompanyVo;
import com.park.biz.mapper.*;
import com.park.biz.service.event.IEventStatsService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.AlarmPointTypeEnum;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.*;
import com.park.common.enums.eventCenter.AlarmInfoState;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 数据统计Service业务层处理
 *
 * @author yz
 * @date 2022-01-29
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EventStatsServiceImpl extends ServicePlusImpl<EventStatsMapper, EventStats, EventStatsVo> implements
    IEventStatsService {

    private final EventStatsWarnSensorMapper statsWarnSensorMapper;
    private final EventStatsWaterQualityMapper statsWaterQualityMapper;

    private final CompanyMapper companyMapper;
    private final CompanyComplaintMapper companyComplaintMapper;
    private final CompanyDrainLicenseMapper companyDrainLicenseMapper;
    private final CompanyDrainRecordMapper companyDrainRecordMapper;
    private final CompanyEmergencyPlanMapper companyEmergencyPlanMapper;
    private final CompanyEpAcceptanceMapper companyEpAcceptanceMapper;
    private final CompanyEpFacilityMapper companyEpFacilityMapper;
    private final CompanyProductMapper companyProductMapper;
    private final CompanyProjectMapper companyProjectMapper;
    private final CompanySewageMapper companySewageMapper;
    private final CompanySewageLicenseMapper companySewageLicenseMapper;
    private final CompanyUsewaterRecordMapper companyUsewaterRecordMapper;
    private final CompanyWaterBalanceMapper companyWaterBalanceMapper;
    private final CompanyWaterBalanceRecordMapper companyWaterBalanceRecordMapper;
    private final CompanySelfTestMapper companySelfTestMapper;

    private final DrainDeviceMapper drainDeviceMapper;
    private final DrainDeviceRelationMapper deviceRelationMapper;
    private final DrainPipeNetworkArchivesMapper drainPipeNetworkArchivesMapper;
    private final DrainIntoRiverArchivesMapper drainIntoRiverArchivesMapper;
    private final DrainRainSewageWellArchivesMapper drainRainSewageWellArchivesMapper;
    private final DrainPumpStationArchivesMapper drainPumpStationArchivesMapper;
    private final AlarmInfoMapper alarmInfoMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;

    @Override
    public EventStatsVo queryByMonth(String month) {
        EventStatsVo vo = baseMapper.selectVoOne(
            Wrappers.<EventStats>query().lambda()
                .eq(EventStats::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(EventStats::getStatsMonth, month),
            EventStatsVo.class
        );

        List<EventStatsWaterQuality> waterQualityList = statsWaterQualityMapper.selectList(
            Wrappers.<EventStatsWaterQuality>query().lambda()
                .eq(EventStatsWaterQuality::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(EventStatsWaterQuality::getStatsId, vo.getId())
        );
        vo.setWaterQualityList(waterQualityList);

        List<EventStatsWarnSensor> warnSensorList = statsWarnSensorMapper.selectList(
            Wrappers.<EventStatsWarnSensor>query().lambda()
                .eq(EventStatsWarnSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(EventStatsWarnSensor::getStatsId, vo.getId())
        );
        vo.setWarnSensorList(warnSensorList);

        return vo;
    }

    @Override
    public TableDataInfo<EventStatsVo> queryPageList(EventStatsListBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EventStats> lqw = Wrappers.lambdaQuery();
        lqw.likeRight(StringUtils.isNotBlank(bo.getStatsYear()), EventStats::getStatsMonth, bo.getStatsYear());
        lqw.ge(bo.getSearchStartTime() != null, EventStats::getStatsMonth,
            DateUtils.parseDateToStr(DateUtils.YYYY_MM, bo.getSearchStartTime()));
        lqw.le(bo.getSearchEndTime() != null, EventStats::getStatsMonth,
            DateUtils.parseDateToStr(DateUtils.YYYY_MM, bo.getSearchEndTime()));
        lqw.orderByDesc(EventStats::getStatsMonth);
        Page<EventStatsVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public StatsCompanyVo statsCompany() {
        StatsCompanyVo vo = new StatsCompanyVo();
        vo.setCompanyProductCount(companyProductMapper.selectCount(Wrappers.query()));
        vo.setCompanySewageCount(companySewageMapper.selectCount(Wrappers.query()));
        vo.setCompanySewageLicenseCount(companySewageLicenseMapper.selectCount(Wrappers.query()));
        vo.setCompanyDrainLicenseCount(companyDrainLicenseMapper.selectCount(Wrappers.query()));
        vo.setCompanyProjectCount(companyProjectMapper.selectCount(Wrappers.query()));
        vo.setCompanyEpAcceptanceCount(companyEpAcceptanceMapper.selectCount(Wrappers.query()));
        vo.setCompanyEmergencyPlanCount(companyEmergencyPlanMapper.selectCount(Wrappers.query()));
        vo.setCompanyComplaintCount(companyComplaintMapper.selectCount(Wrappers.query()));
        vo.setCompanyEpFacilityCount(companyEpFacilityMapper.selectCount(Wrappers.query()));
        vo.setCompanySelfTestCount(companySelfTestMapper.selectCount(Wrappers.query()));
        return vo;
    }

    @Override
    public List<NameType> statsSupervisionOverview(String year) {
        List<NameType> voList = new ArrayList<>();
        try {
            //获取时间
            Date yearDate = DateUtils.parseDate(year, DateUtils.YYYY);
            List<String> monthList = DateUtils.getMonthList(
                DateUtil.beginOfYear(yearDate), DateUtil.endOfYear(yearDate));

            //获取用水量
            List<MonthStatsDto> usewaterMonthStatsDtoList = companyUsewaterRecordMapper.countMonth(year);
            //获取排水量
            List<MonthStatsDto> drainMonthStatsDtoList = companyDrainRecordMapper.countMonth(year);
            //获取水平衡
            List<MonthStatsDto> waterBalanceMonthStatsDtoList = companyWaterBalanceRecordMapper.countMonth(year);

            for (String month : monthList) {
                MonthStatsDto usewaterMonthStatsDto = usewaterMonthStatsDtoList.stream()
                    .filter(dto -> month.equals(dto.getMonth())).findAny().orElse(null);
                MonthStatsDto drainMonthStatsDto = drainMonthStatsDtoList.stream()
                    .filter(dto -> month.equals(dto.getMonth())).findAny().orElse(null);
                MonthStatsDto waterBalanceMonthStatsDto = waterBalanceMonthStatsDtoList.stream()
                    .filter(dto -> month.equals(dto.getMonth())).findAny().orElse(null);

                //排水监控
                Long fsbpkDeviceCount = deviceRelationMapper.countCompanyByMonth(month);

                NameValue nameValue1 = new NameValue("用水量监管",
                    usewaterMonthStatsDto != null ?
                        BigDecimal.valueOf(usewaterMonthStatsDto.getSize()) : BigDecimal.ZERO);
                NameValue nameValue2 = new NameValue("排水量监管",
                    drainMonthStatsDto != null ?
                        BigDecimal.valueOf(drainMonthStatsDto.getSize()) : BigDecimal.ZERO);
                NameValue nameValue3 = new NameValue("水平衡核算",
                    waterBalanceMonthStatsDto != null ?
                        BigDecimal.valueOf(waterBalanceMonthStatsDto.getSize()) : BigDecimal.ZERO);
                NameValue nameValue4 = new NameValue("排水监控", BigDecimal.valueOf(fsbpkDeviceCount));

                List<NameValue> nameValueList = new ArrayList<>();
                nameValueList.add(nameValue1);
                nameValueList.add(nameValue2);
                nameValueList.add(nameValue3);
                nameValueList.add(nameValue4);
                NameType nameType = new NameType();
                nameType.setName(month);
                nameType.setData(nameValueList);
                voList.add(nameType);
            }
        } catch (ParseException e) {
            log.error("监管概况统计异常 -> ", e);
        }
        return voList;
    }

    @Override
    public StatsArchiveVo statsArchive() {
        StatsArchiveVo vo = new StatsArchiveVo();
        vo.setGwWaterArchiveCount(
            drainPipeNetworkArchivesMapper.selectCount(
                Wrappers.<DrainPipeNetworkArchives>query().lambda()
                    .eq(DrainPipeNetworkArchives::getPipeType, PipeTypeEnum.WATER.getCode())
            ));
        vo.setGwSewageArchiveCount(
            drainPipeNetworkArchivesMapper.selectCount(
                Wrappers.<DrainPipeNetworkArchives>query().lambda()
                    .eq(DrainPipeNetworkArchives::getPipeType, PipeTypeEnum.SEWAGE.getCode())
            ));
        vo.setRhpkArchiveCount(drainIntoRiverArchivesMapper.selectCount(Wrappers.query()));
        vo.setYwjRainwaterArchiveCount(
            drainRainSewageWellArchivesMapper.selectCount(
                Wrappers.<DrainRainSewageWellArchives>query().lambda()
                    .eq(DrainRainSewageWellArchives::getWellType, WellTypeEnum.WATER.getCode())
            ));
        vo.setYwjSewageArchiveCount(
            drainRainSewageWellArchivesMapper.selectCount(
                Wrappers.<DrainRainSewageWellArchives>query().lambda()
                    .eq(DrainRainSewageWellArchives::getWellType, WellTypeEnum.SEWAGE.getCode())
            ));
        vo.setBzArchiveCount(drainPumpStationArchivesMapper.selectCount(Wrappers.query()));
        vo.setArchiveTotal(vo.getGwSewageArchiveCount() + vo.getGwSewageArchiveCount() + vo.getRhpkArchiveCount() +
            vo.getYwjRainwaterArchiveCount() + vo.getYwjSewageArchiveCount() + vo.getBzArchiveCount());
        return vo;
    }

    /**
     * 统计设备状态
     */
    private NameType statsDeviceStatus(String title, List<Integer> deviceType) {
        NameValue alarm1 = new NameValue("报警",
            BigDecimal.valueOf(
                drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                    .in(DrainDevice::getDeviceType, deviceType)
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.ALARM.getCode())
                )));
        NameValue online1 = new NameValue("在线",
            BigDecimal.valueOf(
                drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                    .in(DrainDevice::getDeviceType, deviceType)
                    .in(DrainDevice::getDeviceStatus, Arrays.asList(
                        DeviceStatusEnum.NORMAL.getCode(), DeviceStatusEnum.ALARM.getCode()))
                )));
        NameValue offline1 = new NameValue("离线",
            BigDecimal.valueOf(
                drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                    .in(DrainDevice::getDeviceType, deviceType)
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.OFFLINE.getCode())
                )));
        NameType nameType = new NameType();
        nameType.setName(title);
        nameType.setData(Arrays.asList(alarm1, online1, offline1));
        return nameType;
    }

    @Override
    public List<NameType> statsDrainFacilityPerception() {
        List<NameType> voList = new ArrayList<>();
        //雨水管网监控
        NameType nameType1 = statsDeviceStatus(
            "雨水管网监控", Arrays.asList(DeviceTypeEnum.PIPE.getCode()));
        //污水管网监控
        NameType nameType2 = statsDeviceStatus(
            "污水管网监控", Arrays.asList(DeviceTypeEnum.WELL.getCode()));
        //雨排口控制系统
        NameType nameType3 = statsDeviceStatus(
            "雨排口控制系统", Arrays.asList(DeviceTypeEnum.DRAIN.getCode()));
        //河道水质监控
        NameType nameType4 = statsDeviceStatus(
            "河道水质监控", Arrays.asList(DeviceTypeEnum.PUMP_STATION.getCode()));
        voList.add(nameType1);
        voList.add(nameType2);
        voList.add(nameType3);
        voList.add(nameType4);
        return voList;
    }

    @Override
    public List<NameValue> getAlarmCountDevice() {
        List<NameValue> result = new ArrayList<>();
        Long rainCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .in(AlarmInfo::getDeviceType, Arrays.asList(
                DeviceTypeEnum.PIPE.getCode(), DeviceTypeEnum.RAIN_OUTLET.getCode())));
        Long balanceCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.XITONGSHANGBAO.getCode()));
        Long wasteWater = 0l;
        Long sum = rainCount + wasteWater + balanceCount;

        NameValue one = new NameValue("rainCount", new BigDecimal(rainCount));
        NameValue two = new NameValue("wasteWater", new BigDecimal(wasteWater));
        NameValue three = new NameValue("balanceCount", new BigDecimal(balanceCount));
        NameValue five = new NameValue("sum", new BigDecimal(sum));

        result.add(one);
        result.add(two);
        result.add(three);
        result.add(five);
        return result;
    }

    @Override
    public List<NameValue> getAlarmStateCount() {
        List<NameValue> result = new ArrayList<>();
        Long wait = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .in(AlarmInfo::getDeviceType, Arrays.asList(
                DeviceTypeEnum.PIPE.getCode(), DeviceTypeEnum.RAIN_OUTLET.getCode()))
            .eq(AlarmInfo::getState, AlarmInfoState.WAIT.getCode()));
        Long misinformation = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .in(AlarmInfo::getDeviceType, Arrays.asList(
                DeviceTypeEnum.PIPE.getCode(), DeviceTypeEnum.RAIN_OUTLET.getCode()))
            .eq(AlarmInfo::getState, AlarmInfoState.MISINFORMATION.getCode()));
        Long well = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .in(AlarmInfo::getDeviceType, Arrays.asList(
                DeviceTypeEnum.PIPE.getCode(), DeviceTypeEnum.RAIN_OUTLET.getCode()))
            .eq(AlarmInfo::getState, AlarmInfoState.WELL.getCode()));
        Long finish = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .in(AlarmInfo::getDeviceType, Arrays.asList(
                DeviceTypeEnum.PIPE.getCode(), DeviceTypeEnum.RAIN_OUTLET.getCode()))
            .eq(AlarmInfo::getState, AlarmInfoState.FINISH.getCode()));

        NameValue one = new NameValue("wait", new BigDecimal(wait));
        NameValue two = new NameValue("misinformation", new BigDecimal(misinformation));
        NameValue three = new NameValue("well", new BigDecimal(well));
        NameValue four = new NameValue("finish", new BigDecimal(finish));

        result.add(one);
        result.add(two);
        result.add(three);
        result.add(four);
        return result;
    }

    @Override
    public List<NameValue> getCompanyAlarmData(String year) {
        List<NameValue> result = new ArrayList<>();
        List<Company> companies = companyMapper.selectList(Wrappers.<Company>query().lambda()
            .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
            .orderByAsc(Company::getId));
        List<NameValue> companyAlarmData = alarmInfoMapper.getCompanyAlarmData(year);
        List<String> collect = companyAlarmData.stream().map(NameValue::getName).collect(Collectors.toList());
        for(Company c : companies){
            BigDecimal value = new BigDecimal(0);
            int index = collect.indexOf(c.getCompanyName());
            if(index != -1){
                value = companyAlarmData.get(index).getValue();
            }
            result.add(new NameValue(c.getCompanyName(),value));
        }
        return result;
    }

    @Override
    public List<NameValue> getAlarmCount() {
        List<NameValue> result = new ArrayList<>();
        Long rainPipeCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .eq(AlarmInfo::getDeviceType, DeviceTypeEnum.HaiNing_PIPE.getCode()));//雨水管网
        Long dtuipCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .in(AlarmInfo::getDeviceType, Arrays.asList(
                DeviceTypeEnum.HaiNing_Buoy.getCode(), DeviceTypeEnum.HaiNing_River.getCode())));//河道水质
        Long rainCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .eq(AlarmInfo::getDeviceType, DeviceTypeEnum.HaiNing_Valve.getCode()));//企业雨水
        Long wasteCount = 0l;//企业排污
//        Long emergencyPoolCount = 0l;//企业应急池
        Long deviceAlarmCount = rainPipeCount + dtuipCount + rainCount + wasteCount;//设备告警
        Long systemCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.XITONGSHANGBAO.getCode()));//系统上报
        Long watchCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.WENTISHANGBAO.getCode()));//监管上报
        Long inspectionCount = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.XUNJIANWENHU.getCode()));//巡检上报
        Long eventCount = systemCount + watchCount + inspectionCount;

        NameValue one = new NameValue("rainPipeCount", new BigDecimal(rainPipeCount));//雨水管网
        NameValue two = new NameValue("dtuipCount", new BigDecimal(dtuipCount));//河道水质
        NameValue three = new NameValue("rainCount", new BigDecimal(rainCount));//企业雨水
        NameValue four = new NameValue("wasteCount", new BigDecimal(wasteCount));//企业排污
//        NameValue five = new NameValue("emergencyPoolCount", new BigDecimal(emergencyPoolCount));
        NameValue six = new NameValue("deviceAlarmCount", new BigDecimal(deviceAlarmCount));//设备告警
        NameValue seven = new NameValue("systemCount", new BigDecimal(systemCount));//系统上报
        NameValue eight = new NameValue("watchCount", new BigDecimal(watchCount));//监管上报
        NameValue nine = new NameValue("inspectionCount", new BigDecimal(inspectionCount));//巡检上报
        NameValue ten = new NameValue("eventCount", new BigDecimal(eventCount));//问题上报事件

        result.add(one);
        result.add(two);
        result.add(three);
        result.add(four);
//        result.add(five);
        result.add(six);
        result.add(seven);
        result.add(eight);
        result.add(nine);
        result.add(ten);
        return result;
    }

    @Override
    public List<NameValue> getPieChatAlarmData(Integer type) {
        List<NameValue> result = new ArrayList<>();
        if(1 == type){//排污
        }else if(2 == type){//雨水
            result = alarmInfoMapper.getPieChatAlarmData(AlarmPointTypeEnum.DEVICE.getCode(), StringUtils.join(Arrays.asList(
                DeviceTypeEnum.PIPE.getCode(), DeviceTypeEnum.RAIN_OUTLET.getCode()), ","));
        }else if(3 == type){//河道
            result = alarmInfoMapper.getPieChatAlarmData(AlarmPointTypeEnum.DEVICE.getCode(), StringUtils.join(Arrays.asList(
                 DeviceTypeEnum.DTUIP.getCode()), ","));
        }
        return result;
    }

    @Override
    public List<NameValue> getAllAlarmStateCount() {
        List<NameValue> result = new ArrayList<>();
        Long wait = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .eq(AlarmInfo::getState, AlarmInfoState.WAIT.getCode()));
        Long misinformation = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .eq(AlarmInfo::getState, AlarmInfoState.MISINFORMATION.getCode()));
        Long well = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .eq(AlarmInfo::getState, AlarmInfoState.WELL.getCode()));
        Long finish = alarmInfoMapper.selectCount(Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getPointType, AlarmPointTypeEnum.DEVICE.getCode())
            .eq(AlarmInfo::getState, AlarmInfoState.FINISH.getCode()));

        NameValue one = new NameValue("wait", new BigDecimal(wait));
        NameValue two = new NameValue("misinformation", new BigDecimal(misinformation));
        NameValue three = new NameValue("well", new BigDecimal(well));
        NameValue four = new NameValue("finish", new BigDecimal(finish));

        result.add(one);
        result.add(two);
        result.add(three);
        result.add(four);
        return result;
    }

    @Override
    public List<NameValue> getMonitorCount() {
        List<NameValue> result = new ArrayList<>();
        Long drainCount = drainDeviceRelationMapper.selectCount(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                .eq(DrainDeviceRelation::getDeviceType, DeviceTypeEnum.DRAIN.getCode())
                .groupBy(DrainDeviceRelation::getTargetId)
        );
        if(drainCount == null){
            drainCount = 0l;
        }
        List<DrainDeviceRelationVo> drainDeviceRelations = drainDeviceRelationMapper.getCompanyAlarm(DeviceTypeEnum.DRAIN.getCode());
        Long drainCountNormal = drainCount - drainDeviceRelations.size();

        Long wellCount = drainDeviceRelationMapper.selectCount(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                .eq(DrainDeviceRelation::getDeviceType, DeviceTypeEnum.WELL.getCode())
                .groupBy(DrainDeviceRelation::getTargetId)
        );
        if(wellCount == null){
            wellCount = 0l;
        }
        List<DrainDeviceRelationVo> wellDeviceRelations = drainDeviceRelationMapper.getCompanyAlarm(DeviceTypeEnum.WELL.getCode());
        Long wellCountNormal = wellCount - wellDeviceRelations.size();

        Long companyCount = companyMapper.selectCount(
            Wrappers.<Company>query().lambda()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));

        Long companyBalanceCountAlarm = alarmInfoMapper.getAlarmCompanyCount(AlarmPointTypeEnum.XITONGSHANGBAO.getCode(),AlarmInfoState.WAIT.getCode());
        if(companyBalanceCountAlarm == null){
            companyBalanceCountAlarm = 0l;
        }
        Long companyBalanceCountNormal = companyCount - companyBalanceCountAlarm;

        NameValue one = new NameValue("drainCount", new BigDecimal(drainCount));
        NameValue two = new NameValue("drainCountNormal", new BigDecimal(drainCountNormal));
        NameValue three = new NameValue("drainCountAlarm", new BigDecimal(drainDeviceRelations.size()));
        NameValue four = new NameValue("wellCount", new BigDecimal(wellCount));
        NameValue five = new NameValue("wellCountNormal", new BigDecimal(wellCountNormal));
        NameValue six = new NameValue("wellCountAlarm", new BigDecimal(wellDeviceRelations.size()));
        NameValue seven = new NameValue("companyCount", new BigDecimal(companyCount));
        NameValue eight = new NameValue("companyBalanceCountNormal", new BigDecimal(companyBalanceCountNormal));
        NameValue nine = new NameValue("companyBalanceCountAlarm", new BigDecimal(companyBalanceCountAlarm));

        result.add(one);
        result.add(two);
        result.add(three);
        result.add(four);
        result.add(five);
        result.add(six);
        result.add(seven);
        result.add(eight);
        result.add(nine);
        return result;
    }
}
