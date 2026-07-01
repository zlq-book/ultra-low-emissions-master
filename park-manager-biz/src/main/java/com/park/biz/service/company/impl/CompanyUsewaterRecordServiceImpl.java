package com.park.biz.service.company.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyUsewaterRecordBo;
import com.park.biz.domain.bo.company.CompanyWaterBalanceCalculateBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyUsewaterRecord;
import com.park.biz.domain.vo.company.CompanyUsewaterRecordVo;
import com.park.biz.domain.vo.company.CompanyWaterTrendVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanyUsewaterRecordMapper;
import com.park.biz.service.company.ICompanyUsewaterRecordService;
import com.park.biz.service.company.ICompanyWaterBalanceService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.DateUtils;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业用水量Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyUsewaterRecordServiceImpl
    extends ServicePlusImpl<CompanyUsewaterRecordMapper, CompanyUsewaterRecord, CompanyUsewaterRecordVo>
    implements ICompanyUsewaterRecordService {

    private final UserManager userManager;
    private final CompanyManager companyManager;
    private final ICompanyWaterBalanceService companyWaterBalanceService;

    private final CompanyMapper companyMapper;

    @Override
    public CompanyUsewaterRecordVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyUsewaterRecordVo> queryPageList(CompanyUsewaterRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyUsewaterRecord> lqw = buildQueryWrapper(bo);
        Page<CompanyUsewaterRecordVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyUsewaterRecordVo> queryList(CompanyUsewaterRecordBo bo) {
        LambdaQueryWrapper<CompanyUsewaterRecord> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyUsewaterRecord> buildQueryWrapper(CompanyUsewaterRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyUsewaterRecord> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyUsewaterRecord::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyUsewaterRecord::getId, bo.getIdList());
        lqw.eq(CompanyUsewaterRecord::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.eq(bo.getCompanyId() != null, CompanyUsewaterRecord::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyUsewaterRecord::getCompanyName,
            bo.getCompanyName());
        lqw.eq(bo.getWaterSource() != null, CompanyUsewaterRecord::getWaterSource, bo.getWaterSource());
        lqw.eq(StringUtils.isNotBlank(bo.getRecordMonth()), CompanyUsewaterRecord::getRecordMonth, bo.getRecordMonth());
        lqw.ge(bo.getWaterVolumeMin() != null, CompanyUsewaterRecord::getWaterVolume, bo.getWaterVolumeMin());
        lqw.le(bo.getWaterVolumeMax() != null, CompanyUsewaterRecord::getWaterVolume, bo.getWaterVolumeMax());
        lqw.ge(bo.getSearchStartTime() != null, CompanyUsewaterRecord::getRecordMonth,
            DateUtils.parseDateToStr(DateUtils.YYYY_MM, bo.getSearchStartTime()));
        lqw.le(bo.getSearchEndTime() != null, CompanyUsewaterRecord::getRecordMonth,
            DateUtils.parseDateToStr(DateUtils.YYYY_MM, bo.getSearchEndTime()));
        lqw.orderByDesc(CompanyUsewaterRecord::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyUsewaterRecordBo bo) {
        CompanyUsewaterRecord add = BeanUtil.toBean(bo, CompanyUsewaterRecord.class);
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
        CompanyUsewaterRecord record = baseMapper.selectOne(
            Wrappers.<CompanyUsewaterRecord>query().lambda()
                .eq(CompanyUsewaterRecord::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyUsewaterRecord::getCompanyId, bo.getCompanyId())
                .eq(CompanyUsewaterRecord::getRecordMonth, bo.getRecordMonth())
                .eq(CompanyUsewaterRecord::getWaterSource, bo.getWaterSource())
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
    public Boolean updateByBo(CompanyUsewaterRecordBo bo) {
        CompanyUsewaterRecord update = BeanUtil.toBean(bo, CompanyUsewaterRecord.class);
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
    private void validEntityBeforeSave(CompanyUsewaterRecord entity) {
        if (entity.getCompanyId() == null) {
            throw new ServiceException("企业不存在");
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
    public List<CompanyWaterTrendVo> useWaterTrend(CompanyUsewaterRecordBo bo) {
        if (bo.getSearchStartTime() == null) {
            bo.setSearchStartTime(DateUtil.beginOfYear(DateUtil.date()));
        }
        if (bo.getSearchEndTime() == null) {
            bo.setSearchEndTime(DateUtil.endOfYear(DateUtil.date()));
        }
        //获取月份列表
        List<String> monthList = DateUtils.getMonthList(bo.getSearchStartTime(), bo.getSearchEndTime());
        List<CompanyWaterTrendVo> voList = monthList.stream().map(month -> {
            LambdaQueryWrapper<CompanyUsewaterRecord> lqw = buildQueryWrapper(bo);
            lqw.select(CompanyUsewaterRecord::getWaterVolume);

            //当月水量
            lqw.eq(CompanyUsewaterRecord::getRecordMonth, month);
            BigDecimal monthWaterVolume = baseMapper.selectList(lqw).stream()
                .map(record -> record.getWaterVolume())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 去年该月水量
            bo.setSearchStartTime(null);
            bo.setSearchEndTime(null);
            lqw = buildQueryWrapper(bo);
            String lastYearMonth = DateUtils.parseDateToStr(
                DateUtils.YYYY_MM, DateUtil.offsetMonth(DateUtils.parseDate(month), -12));
            lqw.eq(CompanyUsewaterRecord::getRecordMonth, lastYearMonth);
            BigDecimal lastYearMonthWaterVolume = baseMapper.selectList(lqw).stream()
                .map(record -> record.getWaterVolume())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            //历年该月水量均值
            bo.setSearchStartTime(null);
            bo.setSearchEndTime(null);
            lqw = buildQueryWrapper(bo);
            lqw.likeLeft(CompanyUsewaterRecord::getRecordMonth, month.substring(4));
            lqw.ne(CompanyUsewaterRecord::getRecordMonth, month);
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
