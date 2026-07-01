package com.park.biz.service.company.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyEpFacilityBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyEpFacility;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.company.CompanyEpFacilityVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyEpFacilityMapper;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.company.ICompanyEpFacilityService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.patrol.PatrolTaskPointStatusEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业环保设施Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyEpFacilityServiceImpl
    extends ServicePlusImpl<CompanyEpFacilityMapper, CompanyEpFacility, CompanyEpFacilityVo>
    implements ICompanyEpFacilityService {

    private final UserManager userManager;
    private final CompanyManager companyManager;

    private final CompanyMapper companyMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;

    @Override
    public CompanyEpFacilityVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyEpFacilityVo> queryPageList(CompanyEpFacilityBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyEpFacility> lqw = buildQueryWrapper(bo);
        Page<CompanyEpFacilityVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyEpFacilityVo> queryList(CompanyEpFacilityBo bo) {
        LambdaQueryWrapper<CompanyEpFacility> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyEpFacility> buildQueryWrapper(CompanyEpFacilityBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyEpFacility> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyEpFacility::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyEpFacility::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyEpFacility::getCompanyName, bo.getSearchValue())
                .or().like(CompanyEpFacility::getFacilityName, bo.getSearchValue())
                .or().like(CompanyEpFacility::getFacilityLocation, bo.getSearchValue())
                .or().like(CompanyEpFacility::getPollutant, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyEpFacility::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyEpFacility::getCompanyName, bo.getCompanyName());
        lqw.like(StringUtils.isNotBlank(bo.getFacilityName()), CompanyEpFacility::getFacilityName,
            bo.getFacilityName());
        lqw.eq(bo.getFacilityType() != null, CompanyEpFacility::getFacilityType, bo.getFacilityType());
        lqw.eq(StringUtils.isNotBlank(bo.getFacilityLocation()), CompanyEpFacility::getFacilityLocation,
            bo.getFacilityLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getPollutant()), CompanyEpFacility::getPollutant, bo.getPollutant());
        lqw.orderByDesc(CompanyEpFacility::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyEpFacilityBo bo) {
        CompanyEpFacility add = BeanUtil.toBean(bo, CompanyEpFacility.class);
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
    public Boolean updateByBo(CompanyEpFacilityBo bo) {
        CompanyEpFacility update = BeanUtil.toBean(bo, CompanyEpFacility.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyEpFacility entity) {
        if (entity.getCompanyId() == null) {
            throw new ServiceException("企业不存在");
        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            ids.forEach(id -> {
                // 判断该点位数据是否存在存在进行中的巡检任务点位
                List<PatrolTaskPoint> patrolTaskPointList = patrolTaskPointMapper.selectList(
                    Wrappers.<PatrolTaskPoint>query().lambda()
                        .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(PatrolTaskPoint::getPointId, id)
                        .eq(PatrolTaskPoint::getPointType, PointTypeEnum.EP_FACILITY.getCode())
                        .in(PatrolTaskPoint::getPatrolTaskPointStatus,
                            Arrays.asList(PatrolTaskPointStatusEnum.NOT_PATROL.getCode(),
                                PatrolTaskPointStatusEnum.IN_PATROL.getCode()))
                );
                if (CollectionUtil.isNotEmpty(patrolTaskPointList)) {
                    throw new ServiceException("该点位存在进行中的巡检任务");
                }
            });
        }
        return removeByIds(ids);
    }
}
