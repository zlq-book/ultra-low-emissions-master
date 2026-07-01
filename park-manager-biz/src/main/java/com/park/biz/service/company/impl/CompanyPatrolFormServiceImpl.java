package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyPatrolFormBo;
import com.park.biz.domain.entity.company.CompanyPatrolForm;
import com.park.biz.domain.vo.company.CompanyPatrolFormVo;
import com.park.biz.mapper.CompanyPatrolFormMapper;
import com.park.biz.service.company.ICompanyPatrolFormService;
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
 * 企业巡查表单Service业务层处理
 *
 * @author cdl
 * @date 2024-06-04
 */
@Service
@RequiredArgsConstructor
public class CompanyPatrolFormServiceImpl extends ServicePlusImpl<CompanyPatrolFormMapper, CompanyPatrolForm, CompanyPatrolFormVo> implements ICompanyPatrolFormService {

    private final CompanyPatrolFormMapper CompanyPatrolFormMapper;

    @Override
    public CompanyPatrolFormVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public CompanyPatrolFormVo info(Long id) {
        return null;
    }

    @Override
    public TableDataInfo<CompanyPatrolFormVo> queryPageList(CompanyPatrolFormBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyPatrolForm> lqw = buildQueryWrapper(bo);
        Page<CompanyPatrolFormVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyPatrolFormVo> queryList(CompanyPatrolFormBo bo) {
        LambdaQueryWrapper<CompanyPatrolForm> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<CompanyPatrolFormVo> all() {
        LambdaQueryWrapper<CompanyPatrolForm> lqw = Wrappers.lambdaQuery();
        return listVo(lqw);
    }

    @Override
    public Boolean insertByBo(CompanyPatrolFormBo bo) {

        CompanyPatrolForm add = BeanUtil.toBean(bo, CompanyPatrolForm.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyPatrolFormBo bo) {
        CompanyPatrolForm update = BeanUtil.toBean(bo, CompanyPatrolForm.class);
        validEntityBeforeSave(update);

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

    private LambdaQueryWrapper<CompanyPatrolForm> buildQueryWrapper(CompanyPatrolFormBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyPatrolForm> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, CompanyPatrolForm::getId, bo.getIdList());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyPatrolForm::getCompanyName, bo.getCompanyName());
        lqw.eq(null != bo.getCreateTime(), CompanyPatrolForm::getCreateTime, bo.getCreateTime());
        lqw.like(StringUtils.isNotBlank(bo.getCreateBy()), CompanyPatrolForm::getCreateBy, bo.getCreateBy());
        lqw.orderByDesc(CompanyPatrolForm::getId);
        return lqw;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyPatrolForm entity) {

        if (entity.getId() == null) {
        } else {
            //编辑
            CompanyPatrolForm bean = CompanyPatrolFormMapper.selectById(entity.getId());
            if (bean == null) {
                throw new ServiceException("企业评级不存在");
            }
        }
    }

}
