package com.park.biz.service.company.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyProjectBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyProject;
import com.park.biz.domain.vo.company.CompanyProjectVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanyProjectMapper;
import com.park.biz.service.company.ICompanyProjectService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业建设项目Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyProjectServiceImpl extends ServicePlusImpl<CompanyProjectMapper, CompanyProject, CompanyProjectVo>
    implements ICompanyProjectService {

    private final UserManager userManager;
    private final CompanyManager companyManager;

    private final CompanyMapper companyMapper;

    @Override
    public CompanyProjectVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyProjectVo> queryPageList(CompanyProjectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyProject> lqw = buildQueryWrapper(bo);
        Page<CompanyProjectVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyProjectVo> queryList(CompanyProjectBo bo) {
        LambdaQueryWrapper<CompanyProject> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyProject> buildQueryWrapper(CompanyProjectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyProject> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyProject::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyProject::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyProject::getCompanyName, bo.getSearchValue())
                .or().like(CompanyProject::getProjectName, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyProject::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyProject::getCompanyName, bo.getCompanyName());
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), CompanyProject::getProjectName, bo.getProjectName());
        lqw.eq(bo.getProjectType() != null, CompanyProject::getProjectType, bo.getProjectType());
        lqw.eq(bo.getStartDate() != null, CompanyProject::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, CompanyProject::getEndDate, bo.getEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getProductionArea()), CompanyProject::getProductionArea,
            bo.getProductionArea());
        lqw.eq(StringUtils.isNotBlank(bo.getApproveUnit()), CompanyProject::getApproveUnit, bo.getApproveUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getHpReportFile()), CompanyProject::getHpReportFile, bo.getHpReportFile());
        lqw.eq(StringUtils.isNotBlank(bo.getHpApprovalFile()), CompanyProject::getHpApprovalFile,
            bo.getHpApprovalFile());
        lqw.eq(bo.getHpAcceptanceResult() != null, CompanyProject::getHpAcceptanceResult, bo.getHpAcceptanceResult());
        lqw.eq(StringUtils.isNotBlank(bo.getApprovalNo()), CompanyProject::getApprovalNo, bo.getApprovalNo());
        lqw.ge(bo.getSearchStartTime() != null, CompanyProject::getApprovalDate, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, CompanyProject::getApprovalDate, bo.getSearchEndTime());
        lqw.orderByDesc(CompanyProject::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyProjectBo bo) {
        CompanyProject add = BeanUtil.toBean(bo, CompanyProject.class);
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
    public Boolean updateByBo(CompanyProjectBo bo) {
        CompanyProject update = BeanUtil.toBean(bo, CompanyProject.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyProject entity) {
        if (entity.getCompanyId() == null) {
            throw new ServiceException("企业不存在");
        }
        // 做一些数据校验,如唯一约束
        CompanyProject companyProject = baseMapper.selectOne(
            Wrappers.<CompanyProject>query().lambda()
                .eq(CompanyProject::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyProject::getCompanyId, entity.getCompanyId())
                .eq(CompanyProject::getProjectName, entity.getProjectName())
        );
        if (companyProject == null) {
            return;
        }
        if (entity.getId() == null) {
            //新增
            throw new ServiceException("项目" + entity.getProjectName() + "已存在");
        } else {
            //编辑
            CompanyProject bean = baseMapper.selectById(entity.getId());
            if (!entity.getProjectName().equals(bean.getProjectName())) {
                throw new ServiceException("项目" + entity.getProjectName() + "已存在");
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
}
