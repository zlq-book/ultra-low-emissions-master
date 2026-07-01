package com.park.biz.service.company.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyProductBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyProduct;
import com.park.biz.domain.vo.company.CompanyProductVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanyProductMapper;
import com.park.biz.service.company.ICompanyProductService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业生产信息Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyProductServiceImpl extends ServicePlusImpl<CompanyProductMapper, CompanyProduct, CompanyProductVo>
    implements ICompanyProductService {

    private final UserManager userManager;
    private final CompanyManager companyManager;

    private final CompanyMapper companyMapper;

    @Override
    public CompanyProductVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyProductVo> queryPageList(CompanyProductBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyProduct> lqw = buildQueryWrapper(bo);
        Page<CompanyProductVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyProductVo> queryList(CompanyProductBo bo) {
        LambdaQueryWrapper<CompanyProduct> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyProduct> buildQueryWrapper(CompanyProductBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyProduct> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyProduct::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyProduct::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyProduct::getCompanyName, bo.getSearchValue())
                .or().like(CompanyProduct::getProductName, bo.getSearchValue())
                .or().like(CompanyProduct::getMaterialName, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyProduct::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyProduct::getCompanyName, bo.getCompanyName());
        lqw.like(StringUtils.isNotBlank(bo.getProductName()), CompanyProduct::getProductName, bo.getProductName());
        lqw.eq(bo.getProductionLineCount() != null, CompanyProduct::getProductionLineCount,
            bo.getProductionLineCount());
        lqw.eq(StringUtils.isNotBlank(bo.getProductionScale()), CompanyProduct::getProductionScale,
            bo.getProductionScale());
        lqw.like(StringUtils.isNotBlank(bo.getMaterialName()), CompanyProduct::getMaterialName, bo.getMaterialName());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowFile()), CompanyProduct::getFlowFile, bo.getFlowFile());
        lqw.orderByDesc(CompanyProduct::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyProductBo bo) {
        CompanyProduct add = BeanUtil.toBean(bo, CompanyProduct.class);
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
    public Boolean updateByBo(CompanyProductBo bo) {
        CompanyProduct update = BeanUtil.toBean(bo, CompanyProduct.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyProduct entity) {
        if (entity.getCompanyId() == null) {
            throw new ServiceException("企业不存在");
        }
        // 做一些数据校验,如唯一约束
        CompanyProduct companyProduct = baseMapper.selectOne(
            Wrappers.<CompanyProduct>query().lambda()
                .eq(CompanyProduct::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyProduct::getCompanyId, entity.getCompanyId())
                .eq(CompanyProduct::getProductName, entity.getProductName())
        );
        if (companyProduct == null) {
            return;
        }
        if (entity.getId() == null) {
            //新增
            throw new ServiceException("产品" + entity.getProductName() + "已存在");
        } else {
            //编辑
            CompanyProduct bean = baseMapper.selectById(entity.getId());
            if (!entity.getProductName().equals(bean.getProductName())) {
                throw new ServiceException("产品" + entity.getProductName() + "已存在");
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
