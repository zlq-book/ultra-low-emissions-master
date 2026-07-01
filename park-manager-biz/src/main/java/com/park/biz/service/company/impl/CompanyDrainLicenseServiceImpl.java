package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyDrainLicenseBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyDrainLicense;
import com.park.biz.domain.vo.company.CompanyDrainLicenseVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyDrainLicenseMapper;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.service.company.ICompanyDrainLicenseService;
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
 * 企业排水许可Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyDrainLicenseServiceImpl
        extends ServicePlusImpl<CompanyDrainLicenseMapper, CompanyDrainLicense, CompanyDrainLicenseVo>
        implements ICompanyDrainLicenseService {

    private final CompanyMapper companyMapper;

    private final UserManager userManager;
    private final CompanyManager companyManager;

    @Override
    public CompanyDrainLicenseVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyDrainLicenseVo> queryPageList(CompanyDrainLicenseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyDrainLicense> lqw = buildQueryWrapper(bo);
        Page<CompanyDrainLicenseVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyDrainLicenseVo> queryList(CompanyDrainLicenseBo bo) {
        LambdaQueryWrapper<CompanyDrainLicense> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyDrainLicense> buildQueryWrapper(CompanyDrainLicenseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyDrainLicense> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyDrainLicense::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyDrainLicense::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyDrainLicense::getCompanyName, bo.getSearchValue())
                .or().like(CompanyDrainLicense::getLicenseNo, bo.getSearchValue())
                .or().like(CompanyDrainLicense::getDrainWhere, bo.getSearchValue())
                .or().like(CompanyDrainLicense::getDrainSize, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyDrainLicense::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyDrainLicense::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getIssuanceDate() != null, CompanyDrainLicense::getIssuanceDate, bo.getIssuanceDate());
        lqw.eq(bo.getValidStartDate() != null, CompanyDrainLicense::getValidStartDate, bo.getValidStartDate());
        lqw.eq(bo.getValidEndDate() != null, CompanyDrainLicense::getValidEndDate, bo.getValidEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDrainWhere()), CompanyDrainLicense::getDrainWhere, bo.getDrainWhere());
        lqw.eq(bo.getDrainSize() != null, CompanyDrainLicense::getDrainSize, bo.getDrainSize());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenseFile()), CompanyDrainLicense::getLicenseFile, bo.getLicenseFile());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeNetworkImg()), CompanyDrainLicense::getPipeNetworkImg,
                bo.getPipeNetworkImg());
        lqw.ge(bo.getSearchStartTime() != null, CompanyDrainLicense::getIssuanceDate, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, CompanyDrainLicense::getIssuanceDate, bo.getSearchEndTime());
        lqw.orderByDesc(CompanyDrainLicense::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyDrainLicenseBo bo) {
        CompanyDrainLicense add = BeanUtil.toBean(bo, CompanyDrainLicense.class);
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
    public Boolean updateByBo(CompanyDrainLicenseBo bo) {
        CompanyDrainLicense update = BeanUtil.toBean(bo, CompanyDrainLicense.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyDrainLicense entity) {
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
