package com.park.biz.service.company.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyDrainRecordBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceCalculateBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyDrainRecord;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.vo.company.CompanyDrainRecordVo;
import com.park.biz.domain.vo.company.CompanyWaterTrendVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyDrainRecordMapper;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.service.company.ICompanyDrainRecordService;
import com.park.biz.service.company.ICompanyWaterBalanceService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.CompanyDrainSourceEnum;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业排水量Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyDrainRecordServiceImpl
    extends ServicePlusImpl<CompanyDrainRecordMapper, CompanyDrainRecord, CompanyDrainRecordVo>
    implements ICompanyDrainRecordService {

    private final ICompanyWaterBalanceService companyWaterBalanceService;
    private final UserManager userManager;
    private final CompanyManager companyManager;

    private final CompanyMapper companyMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;

    @Override
    public CompanyDrainRecordVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyDrainRecordVo> queryPageList(CompanyDrainRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyDrainRecord> lqw = buildQueryWrapper(bo);
        Page<CompanyDrainRecordVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyDrainRecordVo> queryList(CompanyDrainRecordBo bo) {
        LambdaQueryWrapper<CompanyDrainRecord> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyDrainRecord> buildQueryWrapper(CompanyDrainRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyDrainRecord> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyDrainRecord::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyDrainRecord::getId, bo.getIdList());
        lqw.eq(CompanyDrainRecord::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.eq(bo.getCompanyId() != null, CompanyDrainRecord::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyDrainRecord::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getDataSource() != null, CompanyDrainRecord::getDataSource, bo.getDataSource());
        lqw.eq(StringUtils.isNotBlank(bo.getRecordMonth()), CompanyDrainRecord::getRecordMonth, bo.getRecordMonth());
        lqw.ge(bo.getWaterVolumeMin() != null, CompanyDrainRecord::getWaterVolume, bo.getWaterVolumeMin());
        lqw.le(bo.getWaterVolumeMax() != null, CompanyDrainRecord::getWaterVolume, bo.getWaterVolumeMax());
        lqw.ge(bo.getSearchStartTime() != null, CompanyDrainRecord::getRecordMonth,
            DateUtils.parseDateToStr(DateUtils.YYYY_MM, bo.getSearchStartTime()));
        lqw.le(bo.getSearchEndTime() != null, CompanyDrainRecord::getRecordMonth,
            DateUtils.parseDateToStr(DateUtils.YYYY_MM, bo.getSearchEndTime()));
        lqw.orderByDesc(CompanyDrainRecord::getId);
        return lqw;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(CompanyDrainRecordBo bo) {
        CompanyDrainRecord add = BeanUtil.toBean(bo, CompanyDrainRecord.class);
        //填充企业信息
        if (bo.getCompanyId() == null && StringUtils.isNotBlank(bo.getCompanyCreditCode())) {
            Company company = companyMapper.selectOne(
                Wrappers.<Company>query().lambda()
                    .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(Company::getCompanyCreditCode, bo.getCompanyCreditCode())
            );
            if (company != null) {
                add.setCompanyId(company.getId());
                add.setCompanyName(company.getCompanyName());
            } else {
                throw new ServiceException("企业" + bo.getCompanyCreditCode() + "不存在");
            }
        }
        //校验数据
        validEntityBeforeSave(add);

        //判断是否存在数据
        CompanyDrainRecord record = baseMapper.selectOne(
            Wrappers.<CompanyDrainRecord>query().lambda()
                .eq(CompanyDrainRecord::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyDrainRecord::getCompanyId, bo.getCompanyId())
                .eq(CompanyDrainRecord::getRecordMonth, bo.getRecordMonth())
        );
        boolean flag;
        if (record != null) {
            add.setId(record.getId());
            flag = updateById(add);
        } else {
            flag = save(add);
        }

        //计算水平衡
        CompanyWaterBalanceCalculateBo waterBalanceCalculateBo = new CompanyWaterBalanceCalculateBo();
        waterBalanceCalculateBo.setCompanyId(bo.getCompanyId());
        waterBalanceCalculateBo.setRecordMonth(bo.getRecordMonth());
        waterBalanceCalculateBo.setIsAlarm(true);
        companyWaterBalanceService.waterBalanceCalculate(waterBalanceCalculateBo);

        return flag;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(CompanyDrainRecordBo bo) {
        CompanyDrainRecord update = BeanUtil.toBean(bo, CompanyDrainRecord.class);
        validEntityBeforeSave(update);
        boolean flag = updateById(update);

        //计算水平衡
        CompanyWaterBalanceCalculateBo waterBalanceCalculateBo = new CompanyWaterBalanceCalculateBo();
        waterBalanceCalculateBo.setCompanyId(bo.getCompanyId());
        waterBalanceCalculateBo.setRecordMonth(bo.getRecordMonth());
        waterBalanceCalculateBo.setIsAlarm(true);
        companyWaterBalanceService.waterBalanceCalculate(waterBalanceCalculateBo);
        return flag;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyDrainRecord entity) {
        if (entity.getCompanyId() == null) {
            throw new ServiceException("企业不存在");
        }
        if (CompanyDrainSourceEnum.MANUAL.getCode().equals(entity.getDataSource())) {
            //判断企业是否关联设备
            List<DrainDeviceRelation> deviceList = drainDeviceRelationMapper.selectList(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                    .eq(DrainDeviceRelation::getTargetId, entity.getCompanyId())
            );
            if (CollectionUtil.isNotEmpty(deviceList)) {
                Company company = companyMapper.selectById(entity.getCompanyId());
                throw new ServiceException("企业" + company.getCompanyName() + "已关联设备，请先解除设备关联");
            }
        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }

    @Override
    public List<CompanyWaterTrendVo> drainTrend(CompanyDrainRecordBo bo) {
        if (bo.getSearchStartTime() == null) {
            bo.setSearchStartTime(DateUtil.beginOfYear(DateUtil.date()));
        }
        if (bo.getSearchEndTime() == null) {
            bo.setSearchEndTime(DateUtil.endOfYear(DateUtil.date()));
        }
        //获取月份列表
        List<String> monthList = DateUtils.getMonthList(bo.getSearchStartTime(), bo.getSearchEndTime());
        List<CompanyWaterTrendVo> voList = monthList.stream().map(month -> {
            LambdaQueryWrapper<CompanyDrainRecord> lqw = buildQueryWrapper(bo);
            lqw.select(CompanyDrainRecord::getWaterVolume);

            //当月水量
            lqw.eq(CompanyDrainRecord::getRecordMonth, month);
            BigDecimal monthWaterVolume = baseMapper.selectList(lqw).stream()
                .map(record -> record.getWaterVolume())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 去年该月水量
            bo.setSearchStartTime(null);
            bo.setSearchEndTime(null);
            lqw = buildQueryWrapper(bo);
            String lastYearMonth = DateUtils.parseDateToStr(
                DateUtils.YYYY_MM, DateUtil.offsetMonth(DateUtils.parseDate(month), -12));
            lqw.eq(CompanyDrainRecord::getRecordMonth, lastYearMonth);
            BigDecimal lastYearMonthWaterVolume = baseMapper.selectList(lqw).stream()
                .map(record -> record.getWaterVolume())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            //历年该月水量均值
            bo.setSearchStartTime(null);
            bo.setSearchEndTime(null);
            lqw = buildQueryWrapper(bo);
            lqw.likeLeft(CompanyDrainRecord::getRecordMonth, month.substring(4));
            lqw.ne(CompanyDrainRecord::getRecordMonth, month);
            Double monthWaterVolumeAvg = baseMapper.selectList(lqw).stream()
                .mapToDouble(companyUsewaterRecord -> companyUsewaterRecord.getWaterVolume().doubleValue())
                .average().orElse(0);

            CompanyWaterTrendVo vo = new CompanyWaterTrendVo();
            vo.setRecordMonth(month);
            vo.setMonthWaterVolume(monthWaterVolume);
            vo.setLastYearMonthWaterVolume(lastYearMonthWaterVolume);
            vo.setMonthWaterVolumeAvg(BigDecimal.valueOf(monthWaterVolumeAvg).setScale(2, RoundingMode.HALF_UP));
            return vo;
        }).collect(Collectors.toList());

        return voList;
    }
}
