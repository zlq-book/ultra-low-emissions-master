package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyWaterBalanceRecordBo;
import com.park.biz.domain.entity.company.CompanyWaterBalanceRecord;
import com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo;
import com.park.biz.mapper.CompanyWaterBalanceRecordMapper;
import com.park.biz.service.company.ICompanyWaterBalanceRecordService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.utils.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 企业水平衡记录Service业务层处理
 *
 * @author yz
 * @date 2022-04-05
 */
@Service
public class CompanyWaterBalanceRecordServiceImpl
    extends ServicePlusImpl<CompanyWaterBalanceRecordMapper, CompanyWaterBalanceRecord, CompanyWaterBalanceRecordVo>
    implements ICompanyWaterBalanceRecordService {

    @Override
    public CompanyWaterBalanceRecordVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyWaterBalanceRecordVo> queryPageList(CompanyWaterBalanceRecordBo bo,
        PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyWaterBalanceRecord> lqw = buildQueryWrapper(bo);
        Page<CompanyWaterBalanceRecordVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyWaterBalanceRecordVo> queryList(CompanyWaterBalanceRecordBo bo) {
        LambdaQueryWrapper<CompanyWaterBalanceRecord> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyWaterBalanceRecord> buildQueryWrapper(CompanyWaterBalanceRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyWaterBalanceRecord> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getCompanyId() != null, CompanyWaterBalanceRecord::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyWaterBalanceRecord::getCompanyName,
            bo.getCompanyName());
        lqw.likeRight(StringUtils.isNotBlank(bo.getYear()), CompanyWaterBalanceRecord::getRecordMonth,
            bo.getYear());
        lqw.eq(StringUtils.isNotBlank(bo.getRecordMonth()), CompanyWaterBalanceRecord::getRecordMonth,
            bo.getRecordMonth());
        lqw.eq(bo.getUseVolume() != null, CompanyWaterBalanceRecord::getUseVolume, bo.getUseVolume());
        lqw.eq(bo.getDrainVolume() != null, CompanyWaterBalanceRecord::getDrainVolume, bo.getDrainVolume());
        lqw.eq(bo.getBalanceCalculate() != null, CompanyWaterBalanceRecord::getBalanceCalculate,
            bo.getBalanceCalculate());
        lqw.eq(bo.getIsError() != null, CompanyWaterBalanceRecord::getIsError, bo.getIsError());
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyWaterBalanceRecordBo bo) {
        CompanyWaterBalanceRecord add = BeanUtil.toBean(bo, CompanyWaterBalanceRecord.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyWaterBalanceRecordBo bo) {
        CompanyWaterBalanceRecord update = BeanUtil.toBean(bo, CompanyWaterBalanceRecord.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyWaterBalanceRecord entity) {
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }

    @Override
    public TableDataInfo<CompanyWaterBalanceRecordVo> selectPageCompanyWaterBalanceRecordList(CompanyWaterBalanceRecordBo bo, PageQuery pageQuery) {
        CompanyWaterBalanceRecord balanceRecord = BeanUtil.toBean(bo, CompanyWaterBalanceRecord.class);
        Page<CompanyWaterBalanceRecordVo> page = baseMapper.selectPageCompanyWaterBalanceRecordList(pageQuery.build(),balanceRecord);
        return TableDataInfo.build(page);
    }

    @Override
    public List<CompanyWaterBalanceRecordVo> queryCompanyWaterBalanceRecordList(CompanyWaterBalanceRecordBo bo) {
        CompanyWaterBalanceRecord balanceRecord = BeanUtil.toBean(bo, CompanyWaterBalanceRecord.class);
        List<CompanyWaterBalanceRecordVo> list = baseMapper.selectPageCompanyWaterBalanceRecordList(balanceRecord);
        return list;
    }
}
