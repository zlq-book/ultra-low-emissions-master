package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanySewageLicenseBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanySewageLicense;
import com.park.biz.domain.vo.company.CompanySewageLicenseVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanySewageLicenseMapper;
import com.park.biz.service.company.ICompanySewageLicenseService;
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
 * 企业排污许可Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanySewageLicenseServiceImpl
    extends ServicePlusImpl<CompanySewageLicenseMapper, CompanySewageLicense, CompanySewageLicenseVo>
    implements ICompanySewageLicenseService {

    private final UserManager userManager;
    private final CompanyManager companyManager;

    private final CompanyMapper companyMapper;

    @Override
    public CompanySewageLicenseVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanySewageLicenseVo> queryPageList(CompanySewageLicenseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanySewageLicense> lqw = buildQueryWrapper(bo);
        Page<CompanySewageLicenseVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanySewageLicenseVo> queryList(CompanySewageLicenseBo bo) {
        LambdaQueryWrapper<CompanySewageLicense> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanySewageLicense> buildQueryWrapper(CompanySewageLicenseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanySewageLicense> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanySewageLicense::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanySewageLicense::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanySewageLicense::getCompanyName, bo.getSearchValue())
                .or().like(CompanySewageLicense::getLicenseNo, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanySewageLicense::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanySewageLicense::getCompanyName,
            bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenseNo()), CompanySewageLicense::getLicenseNo, bo.getLicenseNo());
        lqw.eq(bo.getIssuanceDate() != null, CompanySewageLicense::getIssuanceDate, bo.getIssuanceDate());
        lqw.eq(bo.getValidStartDate() != null, CompanySewageLicense::getValidStartDate, bo.getValidStartDate());
        lqw.eq(bo.getValidEndDate() != null, CompanySewageLicense::getValidEndDate, bo.getValidEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenseOriginalFile()), CompanySewageLicense::getLicenseOriginalFile,
            bo.getLicenseOriginalFile());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenseCopyFile()), CompanySewageLicense::getLicenseCopyFile,
            bo.getLicenseCopyFile());
        lqw.ge(bo.getSearchStartTime() != null, CompanySewageLicense::getIssuanceDate, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, CompanySewageLicense::getIssuanceDate, bo.getSearchEndTime());
        lqw.orderByDesc(CompanySewageLicense::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanySewageLicenseBo bo) {
        CompanySewageLicense add = BeanUtil.toBean(bo, CompanySewageLicense.class);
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
    public Boolean updateByBo(CompanySewageLicenseBo bo) {
        CompanySewageLicense update = BeanUtil.toBean(bo, CompanySewageLicense.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanySewageLicense entity) {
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
