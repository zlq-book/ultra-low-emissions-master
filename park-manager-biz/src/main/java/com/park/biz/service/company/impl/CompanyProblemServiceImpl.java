package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyProblemBo;
import com.park.biz.domain.entity.company.CompanyProblem;
import com.park.biz.domain.entity.company.CompanyRectificationRecords;
import com.park.biz.domain.vo.company.CompanyProblemVo;
import com.park.biz.mapper.CompanyProblemMapper;
import com.park.biz.mapper.CompanyRectificationRecordsMapper;
import com.park.biz.service.company.ICompanyProblemService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.exception.ServiceException;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 企业分级Service业务层处理
 *
 * @author cdl
 * @date 2024-05-24
 */
@Service
@RequiredArgsConstructor
public class CompanyProblemServiceImpl extends ServicePlusImpl<CompanyProblemMapper, CompanyProblem, CompanyProblemVo> implements ICompanyProblemService {

    private final CompanyProblemMapper companyProblemMapper;
    private final CompanyRectificationRecordsMapper companyRectificationRecordsMapper;
    private final SysUserMapper sysUserMapper;

    @Override
    public CompanyProblemVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public CompanyProblemVo info(Long id) {
        return null;
    }

    @Override
    public TableDataInfo<CompanyProblemVo> queryPageList(CompanyProblemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyProblem> lqw = buildQueryWrapper(bo);
        Page<CompanyProblemVo> result = pageVo(pageQuery.build(), lqw);
        for(CompanyProblemVo vo : result.getRecords()){
            SysUser user = sysUserMapper.selectUserByUserName(vo.getInspector());
            if(null != user){
                vo.setInspector(user.getNickName());
            }
        }
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyProblemVo> queryList(CompanyProblemBo bo) {
        LambdaQueryWrapper<CompanyProblem> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<CompanyProblemVo> all() {
        LambdaQueryWrapper<CompanyProblem> lqw = Wrappers.lambdaQuery();
        return listVo(lqw);
    }

    @Override
    public Boolean insertByBo(CompanyProblemBo bo) {

        CompanyProblem add = BeanUtil.toBean(bo, CompanyProblem.class);
        validEntityBeforeSave(add);
        add.setInspector(sysUserMapper.selectUserById(SecurityUtils.getUserId()).getNickName());
        add.setInspectionTime(new Date());
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyProblemBo bo) {
        CompanyProblem update = BeanUtil.toBean(bo, CompanyProblem.class);
        validEntityBeforeSave(update);
        if(null != bo.getActualRectificationTime() || null != bo.getPicAfterRectification() || null != bo.getRectificationMeasures()){
            CompanyRectificationRecords record = new CompanyRectificationRecords();
            record.setProblemId(update.getId());
            record.setRectificationMeasures(update.getRectificationMeasures());
            record.setRectificationTime(update.getActualRectificationTime());
            record.setRectificationPic(update.getPicAfterRectification());
            record.setRectificationStatus(update.getRectificationStatus());
            companyRectificationRecordsMapper.insert(record);
            update.setHasRecords("1");
        }

        return updateById(update);
    }


    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
        }
        for (Long id : ids){

        }

        return removeByIds(ids);
    }

    @Override
    public List<CompanyProblemVo> queryByCompanyId(Long id) {
        return companyProblemMapper.queryByCompanyId(id);
    }

    private LambdaQueryWrapper<CompanyProblem> buildQueryWrapper(CompanyProblemBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyProblem> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, CompanyProblem::getId, bo.getIdList());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyProblem::getCompanyName, bo.getCompanyName());
        lqw.like(StringUtils.isNotBlank(bo.getRectificationStatus()), CompanyProblem::getRectificationStatus, bo.getRectificationStatus());
//        lqw.eq(null!=bo.getPlannedRectificationTime(), CompanyProblem::getPlannedRectificationTime, bo.getPlannedRectificationTime());
//        lqw.eq(null!=bo.getActualRectificationTime(), CompanyProblem::getActualRectificationTime, bo.getActualRectificationTime());
        lqw.between(params.get("beginPlanTime") != null && params.get("endPlanTime") != null,
            CompanyProblem::getPlannedRectificationTime, params.get("beginPlanTime"), params.get("endPlanTime"));
        lqw.between(params.get("beginActualTime") != null && params.get("endActualTime") != null,
            CompanyProblem::getActualRectificationTime, params.get("beginActualTime"), params.get("endActualTime"));
        lqw.between(params.get("beginInspectionTime") != null && params.get("endInspectionTime") != null,
            CompanyProblem::getInspectionTime, params.get("beginInspectionTime"), params.get("endInspectionTime"));
        lqw.like(StringUtils.isNotBlank(bo.getProblemDescription()), CompanyProblem::getProblemDescription, bo.getProblemDescription());
        lqw.orderByDesc(CompanyProblem::getId);
        return lqw;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyProblem entity) {

        if (entity.getId() == null) {
        } else {
            //编辑
            CompanyProblem bean = companyProblemMapper.selectById(entity.getId());
            if (bean == null) {
                throw new ServiceException("企业评级不存在");
            }
        }
    }

}
