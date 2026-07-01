package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanySpecialBo;
import com.park.biz.domain.entity.company.CompanyProblem;
import com.park.biz.domain.entity.company.CompanyRectificationRecords;
import com.park.biz.domain.entity.company.CompanySpecial;
import com.park.biz.domain.vo.company.CompanySpecialVo;
import com.park.biz.mapper.CompanyRectificationRecordsMapper;
import com.park.biz.mapper.CompanySpecialMapper;
import com.park.biz.service.company.ICompanySpecialService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 企业分级Service业务层处理
 *
 * @author cdl
 * @date 2024-05-24
 */
@Service
@RequiredArgsConstructor
public class CompanySpecialServiceImpl extends ServicePlusImpl<CompanySpecialMapper, CompanySpecial, CompanySpecialVo> implements ICompanySpecialService {

    private final CompanySpecialMapper companySpecialMapper;
    private final CompanyRectificationRecordsMapper companyRectificationRecordsMapper;

    @Override
    public CompanySpecialVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public CompanySpecialVo info(Long id) {
        return null;
    }

    @Override
    public TableDataInfo<CompanySpecialVo> queryPageList(CompanySpecialBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanySpecial> lqw = buildQueryWrapper(bo);
        Page<CompanySpecialVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanySpecialVo> queryList(CompanySpecialBo bo) {
        LambdaQueryWrapper<CompanySpecial> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<CompanySpecialVo> all() {
        LambdaQueryWrapper<CompanySpecial> lqw = Wrappers.lambdaQuery();
        return listVo(lqw);
    }

    @Override
    public Boolean insertByBo(CompanySpecialBo bo) {

        CompanySpecial add = BeanUtil.toBean(bo, CompanySpecial.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanySpecialBo bo) {
        CompanySpecial update = BeanUtil.toBean(bo, CompanySpecial.class);
        validEntityBeforeSave(update);
        if(null != bo.getActualRectificationTime() || null != bo.getPicAfterRectification() || null != bo.getRectificationMeasures()){
            CompanyRectificationRecords record = new CompanyRectificationRecords();
            record.setSpecialId(update.getId());
            record.setRectificationMeasures(update.getRectificationMeasures());
            record.setRectificationTime(update.getActualRectificationTime());
            record.setRectificationPic(update.getPicAfterRectification());
            record.setRectificationStatus(update.getRectificationStatus());
            companyRectificationRecordsMapper.insert(record);
            update.setHasRecords("1");
        }

        return updateById(update);
    }


    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
        }
        for (Long id : ids){

        }

        return removeByIds(ids);
    }

    private LambdaQueryWrapper<CompanySpecial> buildQueryWrapper(CompanySpecialBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanySpecial> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, CompanySpecial::getId, bo.getIdList());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanySpecial::getCompanyName, bo.getCompanyName());
        lqw.like(StringUtils.isNotBlank(bo.getRectificationStatus()), CompanySpecial::getRectificationStatus, bo.getRectificationStatus());
//        lqw.eq(null!=bo.getPlannedRectificationTime(), CompanySpecial::getPlannedRectificationTime, bo.getPlannedRectificationTime());
//        lqw.eq(null!=bo.getActualRectificationTime(), CompanySpecial::getActualRectificationTime, bo.getActualRectificationTime());
        lqw.between(params.get("beginPlanTime") != null && params.get("endPlanTime") != null,
            CompanySpecial::getPlannedRectificationTime, params.get("beginPlanTime"), params.get("endPlanTime"));
        lqw.between(params.get("beginActualTime") != null && params.get("endActualTime") != null,
            CompanySpecial::getActualRectificationTime, params.get("beginActualTime"), params.get("endActualTime"));
        lqw.like(StringUtils.isNotBlank(bo.getProblemDescription()), CompanySpecial::getProblemDescription, bo.getProblemDescription());
        lqw.orderByDesc(CompanySpecial::getId);
        return lqw;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanySpecial entity) {

        if (entity.getId() == null) {
        } else {
            //编辑
            CompanySpecial bean = companySpecialMapper.selectById(entity.getId());
            if (bean == null) {
                throw new ServiceException("企业评级不存在");
            }
        }
    }

}
