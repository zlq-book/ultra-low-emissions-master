package com.park.biz.service.company.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyEpAcceptanceBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyEpAcceptance;
import com.park.biz.domain.entity.company.CompanyProject;
import com.park.biz.domain.vo.company.CompanyEpAcceptanceVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyEpAcceptanceMapper;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanyProjectMapper;
import com.park.biz.service.company.ICompanyEpAcceptanceService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业环保验收Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyEpAcceptanceServiceImpl
    extends ServicePlusImpl<CompanyEpAcceptanceMapper, CompanyEpAcceptance, CompanyEpAcceptanceVo>
    implements ICompanyEpAcceptanceService {

    private final UserManager userManager;
    private final CompanyManager companyManager;

    private final CompanyMapper companyMapper;
    private final CompanyProjectMapper companyProjectMapper;

    @Override
    public CompanyEpAcceptanceVo queryById(Long id) {
        CompanyEpAcceptanceVo vo = getVoById(id);
        return convertToCompanyEpAcceptanceVo(vo);
    }

    @Override
    public TableDataInfo<CompanyEpAcceptanceVo> queryPageList(CompanyEpAcceptanceBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyEpAcceptance> lqw = buildQueryWrapper(bo);
        Page<CompanyEpAcceptanceVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> {
            companyManager.setCompanyName(vo, vo.getCompanyId());
            convertToCompanyEpAcceptanceVo(vo);
        });
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyEpAcceptanceVo> queryList(CompanyEpAcceptanceBo bo) {
        LambdaQueryWrapper<CompanyEpAcceptance> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private CompanyEpAcceptanceVo convertToCompanyEpAcceptanceVo(CompanyEpAcceptanceVo vo) {
        if (vo == null) {
            return null;
        }
        CompanyProject companyProject = companyProjectMapper.selectById(vo.getProjectId());
        if (companyProject == null) {
            return vo;
        }
        vo.setProjectType(companyProject.getProjectType());
        return vo;
    }

    private LambdaQueryWrapper<CompanyEpAcceptance> buildQueryWrapper(CompanyEpAcceptanceBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyEpAcceptance> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyEpAcceptance::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyEpAcceptance::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyEpAcceptance::getCompanyName, bo.getSearchValue())
                .or().like(CompanyEpAcceptance::getProjectName, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyEpAcceptance::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyEpAcceptance::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getProjectId() != null, CompanyEpAcceptance::getProjectId, bo.getProjectId());
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), CompanyEpAcceptance::getProjectName, bo.getProjectName());
        lqw.eq(bo.getAcceptanceDate() != null, CompanyEpAcceptance::getAcceptanceDate, bo.getAcceptanceDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptanceReportFile()), CompanyEpAcceptance::getAcceptanceReportFile,
            bo.getAcceptanceReportFile());
        lqw.orderByDesc(CompanyEpAcceptance::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyEpAcceptanceBo bo) {
        CompanyEpAcceptance add = BeanUtil.toBean(bo, CompanyEpAcceptance.class);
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
        //填充项目信息
        if (bo.getProjectId() == null && StringUtils.isNotBlank(bo.getProjectName())) {
            CompanyProject companyProject = companyProjectMapper.selectOne(
                Wrappers.<CompanyProject>query().lambda()
                    .eq(CompanyProject::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(CompanyProject::getCompanyId, add.getCompanyId())
                    .eq(CompanyProject::getProjectName, bo.getProjectName())
            );
            if (companyProject != null) {
                add.setProjectId(companyProject.getId());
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
    public Boolean updateByBo(CompanyEpAcceptanceBo bo) {
        CompanyEpAcceptance update = BeanUtil.toBean(bo, CompanyEpAcceptance.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyEpAcceptance entity) {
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
