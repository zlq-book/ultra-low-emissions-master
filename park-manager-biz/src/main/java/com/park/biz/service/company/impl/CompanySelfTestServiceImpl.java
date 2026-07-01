package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyEmergencyPlanBo;
import com.park.biz.domain.bo.company.CompanySelfTestBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyEmergencyPlan;
import com.park.biz.domain.entity.company.CompanySelfTest;
import com.park.biz.domain.vo.company.CompanyEmergencyPlanVo;
import com.park.biz.domain.vo.company.CompanySelfTestVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanySelfTestMapper;
import com.park.biz.service.company.ICompanySelfTestService;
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
 * @ClassName CompanySelfTestServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2024/5/17 13:57
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class CompanySelfTestServiceImpl extends ServicePlusImpl<CompanySelfTestMapper, CompanySelfTest, CompanySelfTestVo> implements ICompanySelfTestService {

    private final CompanyMapper companyMapper;
    private final CompanyManager companyManager;
    private final UserManager userManager;

    @Override
    public Boolean insertByBo(CompanySelfTestBo bo) {
        CompanySelfTest add = BeanUtil.toBean(bo, CompanySelfTest.class);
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
    public Boolean updateByBo(CompanySelfTestBo bo) {
        CompanySelfTest update = BeanUtil.toBean(bo, CompanySelfTest.class);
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
    public CompanySelfTestVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanySelfTestVo> queryPageList(CompanySelfTestBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanySelfTest> lqw = buildQueryWrapper(bo);
        Page<CompanySelfTestVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanySelfTestVo> queryList(CompanySelfTestBo bo) {
        LambdaQueryWrapper<CompanySelfTest> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanySelfTest> buildQueryWrapper(CompanySelfTestBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanySelfTest> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanySelfTest::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanySelfTest::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanySelfTest::getCompanyName, bo.getSearchValue()));
        }
        lqw.eq(bo.getCompanyId() != null, CompanySelfTest::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanySelfTest::getCompanyName,
            bo.getCompanyName());
        lqw.eq(bo.getTestYear() != null, CompanySelfTest::getTestYear, bo.getTestYear());
        lqw.eq(bo.getTestQuarter() != null, CompanySelfTest::getTestQuarter, bo.getTestQuarter());
        lqw.eq(StringUtils.isNotBlank(bo.getTestFile()), CompanySelfTest::getTestFile, bo.getTestFile());
        lqw.orderByDesc(CompanySelfTest::getId);
        return lqw;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanySelfTest entity) {
        if (entity.getCompanyId() == null) {
            throw new ServiceException("企业不存在");
        }
    }
}
