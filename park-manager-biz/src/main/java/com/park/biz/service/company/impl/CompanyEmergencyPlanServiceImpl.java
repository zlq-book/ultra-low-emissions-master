package com.park.biz.service.company.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyEmergencyPlanBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyEmergencyPlan;
import com.park.biz.domain.vo.company.CompanyEmergencyPlanVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyEmergencyPlanMapper;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.service.company.ICompanyEmergencyPlanService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业应急预案Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyEmergencyPlanServiceImpl
        extends ServicePlusImpl<CompanyEmergencyPlanMapper, CompanyEmergencyPlan, CompanyEmergencyPlanVo>
        implements ICompanyEmergencyPlanService {

    private final CompanyMapper companyMapper;

    private final UserManager userManager;
    private final CompanyManager companyManager;

    @Override
    public CompanyEmergencyPlanVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyEmergencyPlanVo> queryPageList(CompanyEmergencyPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyEmergencyPlan> lqw = buildQueryWrapper(bo);
        Page<CompanyEmergencyPlanVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyEmergencyPlanVo> queryList(CompanyEmergencyPlanBo bo) {
        LambdaQueryWrapper<CompanyEmergencyPlan> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyEmergencyPlan> buildQueryWrapper(CompanyEmergencyPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyEmergencyPlan> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyEmergencyPlan::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyEmergencyPlan::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyEmergencyPlan::getCompanyName, bo.getSearchValue())
                .or().like(CompanyEmergencyPlan::getPlanNo, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyEmergencyPlan::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyEmergencyPlan::getCompanyName,
                bo.getCompanyName());
        lqw.eq(bo.getPlanDate() != null, CompanyEmergencyPlan::getPlanDate, bo.getPlanDate());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanNo()), CompanyEmergencyPlan::getPlanNo, bo.getPlanNo());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanFile()), CompanyEmergencyPlan::getPlanFile, bo.getPlanFile());
        lqw.orderByDesc(CompanyEmergencyPlan::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyEmergencyPlanBo bo) {
        CompanyEmergencyPlan add = BeanUtil.toBean(bo, CompanyEmergencyPlan.class);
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
            }
        }
        //校验数据
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyEmergencyPlanBo bo) {
        CompanyEmergencyPlan update = BeanUtil.toBean(bo, CompanyEmergencyPlan.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyEmergencyPlan entity) {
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
}
