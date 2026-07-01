package com.park.biz.manager;

import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.dto.AlarmStat;
import com.park.activiti.domain.dto.AlarmStatChart;
import com.park.activiti.domain.dto.PersonWorkStat;
import com.park.activiti.domain.dto.PointInfo;
import com.park.activiti.domain.dto.ProblemStat;
import com.park.activiti.domain.dto.StatHandledDetail;
import com.park.activiti.service.IFlAlarmInfoService;
import com.park.activiti.service.IFlReportInfoService;
import com.park.activiti.service.StatService;
import com.park.biz.domain.dto.WaterQualityDto;
import com.park.biz.domain.dto.epc.EpcCompanyDto;
import com.park.biz.domain.dto.epc.EpcListResult;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.event.EventStats;
import com.park.biz.domain.entity.event.EventStatsWarnSensor;
import com.park.biz.domain.entity.event.EventStatsWaterQuality;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.EventStatsMapper;
import com.park.biz.mapper.EventStatsWarnSensorMapper;
import com.park.biz.mapper.EventStatsWaterQualityMapper;
import com.park.biz.third.epc.config.EpcConfig;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.JsonUtils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 统计报表服务
 * @Author: park
 * @Date: 2022/02/04
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StatsManager {

    private final EventStatsMapper eventStatsMapper;
    private final CompanyMapper companyMapper;
    private final EventStatsWarnSensorMapper statsWarnSensorMapper;
    private final EventStatsWaterQualityMapper statsWaterQualityMapper;

    private final StatService statService;
    private final IFlReportInfoService iFlReportInfoService;
    private final IFlAlarmInfoService iFlAlarmInfoService;
    private final WaterQualityManager waterQualityManager;
    private final EpcConfig epcConfig;

    /**
     * 定时生成上月统计报表
     */
    public void generateFirstMonthStats() {
        //获取月份
        Date monthDate = DateUtil.lastMonth();
        generateMonthStats(monthDate);
    }

    /**
     * 定时生成月份统计报表
     */
    public void generateMonthStats(Date monthDate) {
        try {
            EventStats bean = eventStatsMapper.selectOne(
                Wrappers.<EventStats>query().lambda()
                    .eq(EventStats::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(EventStats::getStatsMonth, DateUtil.format(monthDate, DateUtils.YYYY_MM)));
            if (bean != null) {
                log.error(monthDate + "已存在统计报表");
                return;
            }

            EventStats eventStats = new EventStats();
            eventStats.setStatsMonth(DateUtil.format(monthDate, "yyyy-MM"));

            //获取企业环保码统计
            setCompanyStats(eventStats);

            //获取问题上报统计
            setQuestionStats(eventStats, monthDate);

            //保存设备告警统计
            setWarnStats(eventStats, monthDate);

            //获取人员工作统计
            setPersonStats(eventStats, monthDate);

            //获取服务统计
            setServeStats(eventStats, monthDate);

            //新增统计报表
            eventStatsMapper.insert(eventStats);

            //保存河道水质类别统计
            saveWaterQuality(eventStats);

            //保存传感器报警数据统计
            saveSensorWarnStats(eventStats, monthDate);

        } catch (Exception e) {
            log.error("生成统计报表异常,", e);
        }
    }

    /**
     * 企业环保码统计
     */
    public void setCompanyStats(EventStats eventStats) {
        try {
            eventStats.setCompanyGreenCode(0);
            eventStats.setCompanyYellowCode(0);
            eventStats.setCompanyRedCode(0);

            //查询企业列表
            List<Company> companies = companyMapper.selectList(Wrappers.<Company>query().lambda()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
            if (companies.isEmpty()) {
                return;
            }

            Map<String, Company> companyMap = new HashMap<>();
            String code = "";
            for (Company company : companies) {
                code += (company.getCompanyCreditCode() + ",");
                companyMap.put(company.getCompanyCreditCode(), company);
            }
            code = code.substring(0, code.length() - 1);

            Long temptime = System.currentTimeMillis() / 1000;
            String pattrn = "yyyy-MM-dd";
            Calendar instance = Calendar.getInstance();
            //取上一天数据
            instance.add(Calendar.DAY_OF_YEAR, -1);
            String format = DateUtil.format(instance.getTime(), pattrn);

            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("dsKeys", epcConfig.getDsKeys());
            paramMap.put("organization_code", code);//企业信用码
            paramMap.put("temptime", temptime);//时间戳
            paramMap.put("start_time", format);//查询开始时间
            paramMap.put("end_time", format);//查询截止时间
            paramMap.put("page", 1);//分页数量
            paramMap.put("pagesize", 9999);//分页条数

            String url = epcConfig.getServerUrl() + epcConfig.getEpcUrl();

            String post;
            try {
                post = HttpUtil.post(url, paramMap);
            } catch (Exception e) {
                e.printStackTrace();
                log.error("调用查询环保码系统接口异常,异常信息:{}", e.toString());
                return;
            }
            log.info("统计报表时请求环保码接口返回 -> {}", post);

            EpcListResult epcHttpResult = JsonUtils.parseObject(post, EpcListResult.class);

            //正常
            if (epcHttpResult.getRet().equals(200)) {

                List<EpcCompanyDto> list = epcHttpResult.getData().getList();
                for (EpcCompanyDto epcCompanyDto : list) {

                    if (epcCompanyDto.getEnvironmental_code_name().equals("绿码")) {
                        eventStats.setCompanyGreenCode(eventStats.getCompanyGreenCode() + 1);
                    }
                    if (epcCompanyDto.getEnvironmental_code_name().equals("黄码")) {
                        eventStats.setCompanyYellowCode(eventStats.getCompanyYellowCode() + 1);
                    }
                    if (epcCompanyDto.getEnvironmental_code_name().equals("红码")) {
                        eventStats.setCompanyRedCode(eventStats.getCompanyRedCode() + 1);
                    }
                }

            } else {
                log.error("调用查询环保码系统接口异常,异常信息:{}", epcHttpResult.getMsg());
            }
        } catch (Exception e) {
            log.error("企业环保码统计", e);
        }
    }

    /**
     * 保存河道水质类别统计
     */
    private void saveWaterQuality(EventStats eventStats) {
        try {
            List<WaterQualityDto> waterQualityDtoList = waterQualityManager.computeWaterQuality();
            waterQualityDtoList.forEach(waterQualityDto -> {
                EventStatsWaterQuality eventStatsWaterQuality = new EventStatsWaterQuality();
                eventStatsWaterQuality.setStatsId(eventStats.getId());
                eventStatsWaterQuality.setStatsMonth(eventStats.getStatsMonth());
                eventStatsWaterQuality.setSiteName(waterQualityDto.getDeviceName());
                eventStatsWaterQuality.setRiverName(waterQualityDto.getWadi());
                eventStatsWaterQuality.setWaterQualityLevel(waterQualityDto.getWaterQuality());
                statsWaterQualityMapper.insert(eventStatsWaterQuality);
            });
        } catch (Exception e) {
            log.error("保存河道水质类别统计，异常 -> ", e);
        }
    }

    /**
     * 获取问题上报统计
     */
    private void setQuestionStats(EventStats eventStats, Date statsDate) {
        try {
            ProblemStat problemStat = iFlReportInfoService.stat(statsDate);
            if (problemStat == null) {
                return;
            }
            List<PointInfo> pointInfoList = problemStat.getPointInfos()
                .stream()
                .sorted(Comparator.comparing(PointInfo::getSizeForInt).reversed())
                .collect(Collectors.toList());

            eventStats.setQuestionCount(problemStat.getTotal());
            eventStats.setQuestionFirstMonthCount(problemStat.getLastTotal());
            eventStats.setQuestionConfirmCount(problemStat.getAffirmCount());
            eventStats.setQuestionFirstMonthConfirmCount(problemStat.getLastAffirmCount());
            eventStats.setQuestionHandleCount(problemStat.getFinishCount());
            eventStats.setQuestionFirstMonthHandleCount(problemStat.getLastFinishCount());
            eventStats.setQuestionIgnoreCount(problemStat.getIgnoreSize());
            eventStats.setQuestionFirstMonthIgnoreCount(problemStat.getLastIgnoreSize());
            eventStats.setQuestionNoHandleCount(problemStat.getWaitProcessSize());
            eventStats.setQuestionFirstMonthNoHandleCount(problemStat.getLastWaitProcessSize());
            eventStats.setQuestionUsuallyPointCount(pointInfoList.size());
            eventStats.setQuestionUsuallyPointNo(
                pointInfoList.stream()
                    .map(PointInfo::getSerialNumber)
                    .collect(Collectors.joining(",")));
            eventStats.setQuestionUsuallyPointPlace(
                pointInfoList.stream()
                    .map(PointInfo::getPlace)
                    .collect(Collectors.joining(",")));
            eventStats.setQuestionUsuallyPointMark(
                pointInfoList.stream()
                    .map(PointInfo::getType)
                    .collect(Collectors.joining(",")));
            eventStats.setQuestionUsuallyPointReportCount(
                pointInfoList.stream()
                    .map(PointInfo::getSize)
                    .collect(Collectors.joining(",")));
            eventStats.setQuestionAvgHandleTime(problemStat.getAvgHour());
            eventStats.setQuestionFirstMonthAvgHandleTime(problemStat.getLastMonthAvgHour());

        } catch (Exception e) {
            log.error("获取问题上报统计", e);
        }
    }

    /**
     * 获取设备告警统计
     */
    private void setWarnStats(EventStats eventStats, Date statsDate) {
        try {
            AlarmStat alarmStat = iFlAlarmInfoService.stat(statsDate);
            if (alarmStat == null) {
                return;
            }
            ;
            List<PointInfo> pointInfoList = alarmStat.getPointInfos()
                .stream()
                .sorted(Comparator.comparing(PointInfo::getSizeForInt).reversed())
                .collect(Collectors.toList());

            eventStats.setWarnCount(alarmStat.getTotal());
            eventStats.setWarnAssignCount(alarmStat.getAffirmCount());
            eventStats.setWarnHandleCount(alarmStat.getFinishCount());
            eventStats.setWarnUsuallyPointCount(alarmStat.getFrequentCount());
            eventStats.setWarnUsuallyPointNo(
                pointInfoList.stream()
                    .map(PointInfo::getSerialNumber)
                    .collect(Collectors.joining(",")));
            eventStats.setWarnUsuallyPointPlace(
                pointInfoList.stream()
                    .map(PointInfo::getPlace)
                    .collect(Collectors.joining(",")));
            eventStats.setWarnUsuallyPointMark(
                pointInfoList.stream()
                    .map(PointInfo::getType)
                    .collect(Collectors.joining(",")));
            eventStats.setWarnUsuallyPointReportCount(
                pointInfoList.stream()
                    .map(PointInfo::getSize)
                    .collect(Collectors.joining(",")));
            eventStats.setWarnAvgHandleTime(alarmStat.getAvgHour());
            eventStats.setWarnFirstMonthAvgHandleTime(alarmStat.getLastMonthAvgHour());
        } catch (Exception e) {
            log.error("获取设备告警统计", e);
        }
    }

    /**
     * 保存传感器报警数据
     */
    private void saveSensorWarnStats(EventStats eventStats, Date statsDate) {
        try {
            AlarmStat alarmStat = iFlAlarmInfoService.stat(statsDate);
            if (alarmStat == null) {
                return;
            }
            for (AlarmStatChart alarmStatChart : alarmStat.getAlarmStatChart()) {
                SensorUnitEnum sensorUnitEnum = SensorUnitEnum.getByName(alarmStatChart.getName());
                if (sensorUnitEnum == null) {
                    continue;
                }
                EventStatsWarnSensor warnSensor = new EventStatsWarnSensor();
                warnSensor.setStatsId(eventStats.getId());
                warnSensor.setStatsMonth(eventStats.getStatsMonth());
                warnSensor.setSensorName(sensorUnitEnum.getName());
                warnSensor.setSensorCode(sensorUnitEnum.getCode());
                warnSensor.setWarnCount(alarmStatChart != null ? alarmStatChart.getValue() : 0);
                warnSensor.setFirstMonthWarnCount(alarmStatChart != null ? alarmStatChart.getLastValue() : 0);
                statsWarnSensorMapper.insert(warnSensor);
            }
        } catch (Exception e) {
            log.error("保存传感器报警数据，异常 -> ", e);
        }
    }

    /**
     * 获取人员工作统计
     */
    private void setPersonStats(EventStats eventStats, Date statsDate) {
        try {
            PersonWorkStat personWorkStat = statService.personWorkStat(statsDate);
            eventStats.setPersonCount(personWorkStat.getTotalPerson());
            eventStats.setPersonHandleWarnCount(personWorkStat.getTotalHandledAlarm());
            eventStats.setPersonHandleQuestionCount(personWorkStat.getTotalHandledProblem());
            eventStats.setPersonUserId(
                personWorkStat.getStatHandledPerson().stream()
                    .map(statHandledDetail -> StrUtil.toStringOrNull(statHandledDetail.getUserId()))
                    .collect(Collectors.joining(",")));
            eventStats.setPersonUserName(
                personWorkStat.getStatHandledPerson().stream()
                    .map(StatHandledDetail::getName)
                    .collect(Collectors.joining(",")));
            eventStats.setPersonUserHandleWarnCount(
                personWorkStat.getStatHandledPerson().stream()
                    .map(statHandledDetail -> StrUtil.toStringOrNull(statHandledDetail.getAlarmSize()))
                    .collect(Collectors.joining(",")));
            eventStats.setPersonUserHandleQuestionCount(
                personWorkStat.getStatHandledPerson().stream()
                    .map(statHandledDetail -> StrUtil.toStringOrNull(statHandledDetail.getProblemSize()))
                    .collect(Collectors.joining(",")));

        } catch (Exception e) {
            log.error("获取人员工作统计", e);
        }
    }

    /**
     * 获取服务统计
     */
    private void setServeStats(EventStats eventStats, Date statsDate) {
        try {
            Integer serveSmsCount = statService.msgSize(statsDate);
            eventStats.setServeSmsCount(serveSmsCount);
            //TODO:获取语音电话时长
            eventStats.setServeCallDuration(null);

        } catch (Exception e) {
            log.error("获取服务统计", e);
        }
    }

}
