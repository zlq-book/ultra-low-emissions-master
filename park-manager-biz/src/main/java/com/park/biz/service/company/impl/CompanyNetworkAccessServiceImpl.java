package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyNetworkAccessBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyNetworkAccess;
import com.park.biz.domain.vo.company.CompanyNetworkAccessVo;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanyNetworkAccessMapper;
import com.park.biz.service.company.ICompanyNetworkAccessService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * @ClassName CompanyNetworkAccessServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2024/7/11 10:46
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class CompanyNetworkAccessServiceImpl extends ServicePlusImpl<CompanyNetworkAccessMapper, CompanyNetworkAccess, CompanyNetworkAccessVo> implements ICompanyNetworkAccessService {
    private final UserManager userManager;
    private final CompanyMapper companyMapper;

    @Override
    public Boolean insertByBo(CompanyNetworkAccessBo bo) {
        CompanyNetworkAccess add = BeanUtil.toBean(bo, CompanyNetworkAccess.class);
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
    public Boolean updateByBo(CompanyNetworkAccessBo bo) {
        CompanyNetworkAccess update = BeanUtil.toBean(bo, CompanyNetworkAccess.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }

    @Override
    public CompanyNetworkAccessVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyNetworkAccessVo> queryPageList(CompanyNetworkAccessBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyNetworkAccess> lqw = buildQueryWrapper(bo);
        Page<CompanyNetworkAccessVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyNetworkAccessVo> queryList(CompanyNetworkAccessBo bo) {
        LambdaQueryWrapper<CompanyNetworkAccess> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyNetworkAccess> buildQueryWrapper(CompanyNetworkAccessBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyNetworkAccess> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyNetworkAccess::getCompanyId, loginUserCompanyId);
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyNetworkAccess::getCompanyName, bo.getSearchValue())
                .or().like(CompanyNetworkAccess::getLicenseNo, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyNetworkAccess::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyNetworkAccess::getCompanyName,
            bo.getCompanyName());
        lqw.ge(bo.getSearchStartTime() != null, CompanyNetworkAccess::getIssuanceDate, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, CompanyNetworkAccess::getIssuanceDate, bo.getSearchEndTime());
        lqw.orderByDesc(CompanyNetworkAccess::getId);
        return lqw;
    }

    private void validEntityBeforeSave(CompanyNetworkAccess entity) {
        if (entity.getCompanyId() == null) {
            throw new ServiceException("企业id不能为空");
        }
        CompanyNetworkAccess mod = baseMapper.selectOne(
            Wrappers.<CompanyNetworkAccess>query().lambda()
                .eq(CompanyNetworkAccess::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyNetworkAccess::getCompanyId,entity.getCompanyId())
                .eq(CompanyNetworkAccess::getLicenseNo,entity.getLicenseNo())
        );
        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("该企业已存在入网证数据");
        }
    }
}
