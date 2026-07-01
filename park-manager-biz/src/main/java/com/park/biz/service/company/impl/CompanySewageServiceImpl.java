package com.park.biz.service.company.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanySewageBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyProduct;
import com.park.biz.domain.entity.company.CompanySewage;
import com.park.biz.domain.vo.company.CompanySewageVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanyProductMapper;
import com.park.biz.mapper.CompanySewageMapper;
import com.park.biz.service.company.ICompanySewageService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业排污信息Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanySewageServiceImpl extends ServicePlusImpl<CompanySewageMapper, CompanySewage, CompanySewageVo>
    implements ICompanySewageService {

    private final UserManager userManager;
    private final CompanyManager companyManager;

    private final CompanyMapper companyMapper;
    private final CompanyProductMapper companyProductMapper;

    @Override
    public CompanySewageVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanySewageVo> queryPageList(CompanySewageBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanySewage> lqw = buildQueryWrapper(bo);
        Page<CompanySewageVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanySewageVo> queryList(CompanySewageBo bo) {
        LambdaQueryWrapper<CompanySewage> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanySewage> buildQueryWrapper(CompanySewageBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanySewage> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanySewage::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanySewage::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanySewage::getCompanyName, bo.getSearchValue())
                .or().like(CompanySewage::getSewageFactor, bo.getSearchValue())
                .or().like(CompanySewage::getProductName, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanySewage::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanySewage::getCompanyName, bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getProductId()), CompanySewage::getProductId, bo.getProductId());
        lqw.like(StringUtils.isNotBlank(bo.getProductName()), CompanySewage::getProductName, bo.getProductName());
        lqw.eq(bo.getEmissionType() != null, CompanySewage::getEmissionType, bo.getEmissionType());
        lqw.eq(bo.getDrainCount() != null, CompanySewage::getDrainCount, bo.getDrainCount());
        lqw.eq(StringUtils.isNotBlank(bo.getSewageFactor()), CompanySewage::getSewageFactor, bo.getSewageFactor());
        lqw.eq(bo.getMonitorWay() != null, CompanySewage::getMonitorWay, bo.getMonitorWay());
        lqw.orderByDesc(CompanySewage::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanySewageBo bo) {
        CompanySewage add = BeanUtil.toBean(bo, CompanySewage.class);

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
        //填充产品信息
        if (StringUtils.isBlank(bo.getProductId()) && StringUtils.isNotBlank(bo.getProductName())) {
            List<String> productIdList = new ArrayList<>();
            for (String productName : StringUtils.split(bo.getProductName(), ",")) {
                CompanyProduct companyProduct = companyProductMapper.selectOne(
                    Wrappers.<CompanyProduct>query().lambda()
                        .eq(CompanyProduct::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(CompanyProduct::getCompanyId, add.getCompanyId())
                        .eq(CompanyProduct::getProductName, productName)
                );
                if (companyProduct != null) {
                    productIdList.add(companyProduct.getId().toString());
                }
            }
            add.setProductId(productIdList.stream().collect(Collectors.joining(",")));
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
    public Boolean updateByBo(CompanySewageBo bo) {
        CompanySewage update = BeanUtil.toBean(bo, CompanySewage.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanySewage entity) {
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
