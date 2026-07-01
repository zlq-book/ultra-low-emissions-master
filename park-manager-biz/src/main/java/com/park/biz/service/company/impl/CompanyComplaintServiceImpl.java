package com.park.biz.service.company.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyComplaintBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyComplaint;
import com.park.biz.domain.vo.company.CompanyComplaintVo;
import com.park.biz.manager.CompanyManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyComplaintMapper;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.service.company.ICompanyComplaintService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 企业信访投诉Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyComplaintServiceImpl
    extends ServicePlusImpl<CompanyComplaintMapper, CompanyComplaint, CompanyComplaintVo>
    implements ICompanyComplaintService {

    private final CompanyMapper companyMapper;

    private final UserManager userManager;
    private final CompanyManager companyManager;

    @Override
    public CompanyComplaintVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyComplaintVo> queryPageList(CompanyComplaintBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyComplaint> lqw = buildQueryWrapper(bo);
        Page<CompanyComplaintVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> companyManager.setCompanyName(vo, vo.getCompanyId()));
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyComplaintVo> queryList(CompanyComplaintBo bo) {
        LambdaQueryWrapper<CompanyComplaint> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<CompanyComplaint> buildQueryWrapper(CompanyComplaintBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyComplaint> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, CompanyComplaint::getCompanyId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, CompanyComplaint::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(CompanyComplaint::getCompanyName, bo.getSearchValue())
                .or().like(CompanyComplaint::getPollutionType, bo.getSearchValue())
                .or().like(CompanyComplaint::getComplaintContent, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getCompanyId() != null, CompanyComplaint::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyComplaint::getCompanyName, bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getPollutionType()), CompanyComplaint::getPollutionType,
            bo.getPollutionType());
        lqw.eq(bo.getPetitionDate() != null, CompanyComplaint::getPetitionDate, bo.getPetitionDate());
        lqw.eq(bo.getIsReply() != null, CompanyComplaint::getIsReply, bo.getIsReply());
        lqw.orderByDesc(CompanyComplaint::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(CompanyComplaintBo bo) {
        CompanyComplaint add = BeanUtil.toBean(bo, CompanyComplaint.class);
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
    public Boolean updateByBo(CompanyComplaintBo bo) {
        CompanyComplaint update = BeanUtil.toBean(bo, CompanyComplaint.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyComplaint entity) {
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
