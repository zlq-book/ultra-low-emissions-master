package com.park.biz.service.company.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.company.*;
import com.park.biz.mapper.*;
import com.park.biz.service.alarm.IAlarmInfoService;
import com.park.common.enums.AlarmPointTypeEnum;
import org.checkerframework.checker.units.qual.A;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.dto.ReportModuleFlowParam;
import com.park.activiti.service.ReportModuleStartFlowService;
import com.park.biz.domain.bo.company.CompanyWaterBalanceCalculateBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceEditBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceListBo;
import com.park.biz.domain.dto.CompanyWaterRecordDto;
import com.park.biz.domain.vo.company.CompanyWaterBalanceCalculateVo;
import com.park.biz.domain.vo.company.CompanyWaterBalanceVo;
import com.park.biz.manager.UserManager;
import com.park.biz.service.company.ICompanyWaterBalanceService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.SysConfigConstants;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.service.ConfigService;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.YesNoEnum;
import com.park.common.enums.eventCenter.ProblemSourceEnum;
import com.park.common.enums.eventCenter.ProblemTableTypeEnum;
import com.park.common.enums.eventCenter.ProblemType;
import com.park.common.exception.ServiceException;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业水平衡Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyWaterBalanceServiceImpl
    extends ServicePlusImpl<CompanyWaterBalanceMapper, CompanyWaterBalance, CompanyWaterBalanceVo>
    implements ICompanyWaterBalanceService {

    private final UserManager userManager;
    private final ConfigService configService;
    private final ReportModuleStartFlowService reportModuleStartFlowService;

    private final CompanyUsewaterRecordMapper companyUsewaterRecordMapper;
    private final CompanyDrainRecordMapper companyDrainRecordMapper;
    private final CompanyMapper companyMapper;
    private final CompanyWaterBalanceRecordMapper companyWaterBalanceRecordMapper;
    private final AlarmInfoMapper alarmInfoMapper;
    private final IAlarmInfoService alarmInfoService;

    @Override
    public CompanyWaterBalanceVo queryByCompanyId(Long companyId) {
        CompanyWaterBalanceVo vo = baseMapper.selectVoOne(
            Wrappers.<CompanyWaterBalance>query().lambda()
                .eq(CompanyWaterBalance::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyWaterBalance::getCompanyId, companyId),
            CompanyWaterBalanceVo.class
        );
        if (vo == null) {
            vo = new CompanyWaterBalanceVo();
            //默认配置
            BigDecimal waterBalanceMin = new BigDecimal(configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_WATER_BALANCE_MIN));
            BigDecimal waterBalanceMax = new BigDecimal(configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_WATER_BALANCE_MAX));

            vo.setCompanyId(companyId);
            vo.setWaterBalanceMin(waterBalanceMin);
            vo.setWaterBalanceMax(waterBalanceMax);
        }
        return vo;
    }

    @Override
    public TableDataInfo<CompanyWaterBalanceCalculateVo> queryPageList(CompanyWaterBalanceListBo bo,
        PageQuery pageQuery) {
        //查询企业列表
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        List<Company> companyList = companyMapper.selectList(
            Wrappers.<Company>query().lambda()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(loginUserCompanyId != null, Company::getId, loginUserCompanyId)
                .eq(bo.getCompanyId() != null, Company::getId, bo.getCompanyId())
                .like(StringUtils.isNotBlank(bo.getCompanyName()), Company::getCompanyName, bo.getCompanyName())
        );

        List<CompanyWaterBalanceCalculateVo> voList = companyList.stream()
            .map(company -> {
                CompanyWaterBalanceCalculateVo vo = new CompanyWaterBalanceCalculateVo();
                vo.setCompanyId(company.getId());
                vo.setCompanyName(company.getCompanyName());

                //获取最新数据月份
                String recordMonth = bo.getRecordMonth();
                if (StringUtils.isBlank(recordMonth)) {
                    CompanyWaterRecordDto companyWaterRecordDto =
                        companyUsewaterRecordMapper.selectCompanyLatestWaterRecord(
                            company.getId());
                    if (companyWaterRecordDto == null) {
                        return vo;
                    }
                    recordMonth = companyWaterRecordDto.getRecordMonth();
                }

                //获取水平衡
                CompanyWaterBalanceCalculateBo calculateBo = new CompanyWaterBalanceCalculateBo();
                calculateBo.setCompanyId(company.getId());
                calculateBo.setRecordMonth(recordMonth);
                CompanyWaterBalanceCalculateVo calculateVo = waterBalanceCalculate(calculateBo);

                vo.setRecordMonth(recordMonth);
                vo.setWaterBalance(calculateVo.getWaterBalance());
                vo.setIsAbnormal(calculateVo.getIsAbnormal());
                return vo;
            })
            .sorted(Comparator.comparing(CompanyWaterBalanceCalculateVo::getWaterBalance,
                    Comparator.nullsFirst(BigDecimal::compareTo).reversed())
                .thenComparing(CompanyWaterBalanceCalculateVo::getCompanyName))
            .collect(Collectors.toList());

        List<CompanyWaterBalanceCalculateVo> list = ListUtil.sub(voList,
            (pageQuery.getPageNum() - 1) * pageQuery.getPageSize(),
            pageQuery.getPageNum() * pageQuery.getPageSize());
        return TableDataInfo.build(list, Long.valueOf(companyList.size()));
    }

    @Override
    public Boolean updateByBo(CompanyWaterBalanceEditBo bo) {
        //获取企业信息
        Company company = companyMapper.selectById(bo.getCompanyId());
        if (company == null) {
            throw new ServiceException("企业不存在");
        }
        if (bo.getWaterBalanceMin() == null || bo.getWaterBalanceMax() == null
            || bo.getWaterBalanceMin().compareTo(bo.getWaterBalanceMax()) == 1) {
            throw new ServiceException("请填写企业水平衡合理范围");
        }
        CompanyWaterBalance model = BeanUtil.toBean(bo, CompanyWaterBalance.class);
        model.setCompanyName(company.getCompanyName());
        CompanyWaterBalance companyWaterBalance = baseMapper.selectOne(
            Wrappers.<CompanyWaterBalance>query().lambda()
                .eq(CompanyWaterBalance::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyWaterBalance::getCompanyId, bo.getCompanyId())
        );
        if (companyWaterBalance == null) {
            return save(model);
        } else {
            model.setId(companyWaterBalance.getId());
            return updateById(model);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CompanyWaterBalanceCalculateVo waterBalanceCalculate(CompanyWaterBalanceCalculateBo bo) {
        //获取企业信息
        Company company = companyMapper.selectById(bo.getCompanyId());
        if (company == null) {
            throw new ServiceException("无企业数据");
        }

        CompanyWaterBalanceCalculateVo vo = new CompanyWaterBalanceCalculateVo();
        vo.setCompanyId(bo.getCompanyId());
        vo.setCompanyName(company.getCompanyName());
        vo.setRecordMonth(bo.getRecordMonth());

        if (StringUtils.isBlank(bo.getRecordMonth())) {
            return vo;
        }

        //获取排水量
        CompanyDrainRecord companyDrainRecord = companyDrainRecordMapper.selectOne(
            Wrappers.<CompanyDrainRecord>query().lambda()
                .eq(CompanyDrainRecord::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyDrainRecord::getCompanyId, bo.getCompanyId())
                .eq(CompanyDrainRecord::getRecordMonth, bo.getRecordMonth())
        );
        if (companyDrainRecord == null) {
            return vo;
        }
        //获取用水量
        Double useWaterVolume = companyUsewaterRecordMapper.sumByCompanyIdAndRecordMonth(
            bo.getCompanyId(), bo.getRecordMonth());
        if (useWaterVolume == null || useWaterVolume == 0) {
            return vo;
        }

        //获取企业水平衡配置
        BigDecimal waterBalanceMin;
        BigDecimal waterBalanceMax;
        CompanyWaterBalance companyWaterBalance = baseMapper.selectOne(
            Wrappers.<CompanyWaterBalance>query().lambda()
                .eq(CompanyWaterBalance::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyWaterBalance::getCompanyId, bo.getCompanyId())
        );
        if (companyWaterBalance != null) {
            waterBalanceMin = companyWaterBalance.getWaterBalanceMin();
            waterBalanceMax = companyWaterBalance.getWaterBalanceMax();
        } else {
            //默认配置
            waterBalanceMin = new BigDecimal(configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_WATER_BALANCE_MIN));
            waterBalanceMax = new BigDecimal(configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_WATER_BALANCE_MAX));
        }
        //计算水平衡（排水量/用水量）
        BigDecimal waterBalance = companyDrainRecord.getWaterVolume()
            .divide(BigDecimal.valueOf(useWaterVolume), 2, RoundingMode.HALF_UP);
        Integer isAbnormal = YesNoEnum.NO.getCode();
        if (waterBalance.compareTo(waterBalanceMin) == -1 || waterBalance.compareTo(waterBalanceMax) == 1) {
            isAbnormal = YesNoEnum.YES.getCode();
            if (bo.getIsAlarm()) {
                //启动流程1
//                ReportModuleFlowParam reportModuleFlowParam = new ReportModuleFlowParam();
//                reportModuleFlowParam.setProblemPlace(company.getCompanyName());
//                reportModuleFlowParam.setProblemType(ProblemType.SUPERVISION_REPORT.getCode());
//                reportModuleFlowParam.setProblemDescribe("水平衡核算值为" + waterBalance);
//                reportModuleFlowParam.setImage(null);
//                //                reportModuleFlowParam.setReportId(loginUser.getUserId());
//                reportModuleFlowParam.setReportTime(DateUtils.getNowDate());
//                reportModuleFlowParam.setProblemSource(ProblemSourceEnum.COMPANY_WATER_BALANCE_ABNORMAL.getCode());
//                reportModuleFlowParam.setTableType(ProblemTableTypeEnum.COMPANY.getCode());
//                reportModuleFlowParam.setTableId(company.getId());
//                reportModuleFlowParam.setPointSerialNumber(company.getCompanyCreditCode());
//                reportModuleFlowParam.setPointName("水平衡核算异常");
//                reportModuleFlowParam.setPointPlace(company.getCompanyPosition());
//                reportModuleFlowParam.setPointMark(ProblemSourceEnum.COMPANY_WATER_BALANCE_ABNORMAL.getDesc());
//                reportModuleFlowParam.setPointType(PointTypeEnum.COMPANY.getCode());
//                reportModuleFlowParam.setFlowId(FlowConstants.FLOW_ONE_ID);
//                reportModuleFlowParam.setPointLongitude(new BigDecimal(company.getCompanyLongitude()));
//                reportModuleFlowParam.setPointLatitude(new BigDecimal(company.getCompanyLatitude()));
//                reportModuleStartFlowService.startFlow(reportModuleFlowParam);
                AlarmInfo alarmInfo = alarmInfoMapper.selectOne(
                    Wrappers.<AlarmInfo>query().lambda()
                        .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(AlarmInfo::getState, 1)
                        .eq(AlarmInfo::getCompanyId, company.getId())
                        .eq(AlarmInfo::getRecordMonth, bo.getRecordMonth())
                        .last("limit 1")
                );
                if(alarmInfo != null){
//                    bo.setReportTime(DateUtil.date(System.currentTimeMillis()));
                    LambdaUpdateWrapper<AlarmInfo> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper
                        .eq(AlarmInfo::getCompanyId, company.getId())
                        .eq(AlarmInfo::getRecordMonth, bo.getRecordMonth())
                        .set(AlarmInfo::getAlarmSize, alarmInfo.getAlarmSize() + 1)
                        .set(AlarmInfo::getLastReportTime, DateUtil.date(System.currentTimeMillis()));
                    alarmInfoMapper.update(null, updateWrapper);
                }else {
                    AlarmInfoBo alarmInfoBo = new AlarmInfoBo();
                    alarmInfoBo.setAlarmName("水平衡核算异常");
                    alarmInfoBo.setAlarmSize(1l);
                    alarmInfoBo.setLastReportTime(DateUtil.date(System.currentTimeMillis()));
                    alarmInfoBo.setState(1l);
                    alarmInfoBo.setPointType(AlarmPointTypeEnum.XITONGSHANGBAO.getCode().intValue());
                    alarmInfoBo.setCompanyId(company.getId());
                    alarmInfoBo.setRecordMonth(bo.getRecordMonth());
                    alarmInfoService.busInsertByBo(alarmInfoBo);
                }
            }
        }

        //水平衡记录
        CompanyWaterBalanceRecord record = new CompanyWaterBalanceRecord();
        record.setCompanyId(company.getId());
        record.setCompanyName(company.getCompanyName());
        record.setRecordMonth(bo.getRecordMonth());
        record.setUseVolume(BigDecimal.valueOf(useWaterVolume));
        record.setDrainVolume(companyDrainRecord.getWaterVolume());
        record.setBalanceCalculate(waterBalance);
        record.setIsError(isAbnormal);
        companyWaterBalanceRecordMapper.insert(record);

        vo.setWaterBalance(waterBalance);
        vo.setIsAbnormal(isAbnormal);
        return vo;
    }
}
