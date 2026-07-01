package com.park.activiti.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.park.activiti.domain.WorkflowFormdata;
import com.park.activiti.domain.bo.WorkflowFormdataBo;
import com.park.activiti.domain.vo.WorkflowFormdataVo;
import com.park.activiti.mapper.WorkflowFormdataMapper;
import com.park.activiti.service.IWorkflowFormdataService;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;
import org.springframework.stereotype.Service;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.common.utils.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 动态单Service业务层处理
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Service
public class WorkflowFormdataServiceImpl extends ServicePlusImpl<WorkflowFormdataMapper, WorkflowFormdata, WorkflowFormdataVo> implements IWorkflowFormdataService {

    @Override
    public WorkflowFormdataVo queryById(Long id){
        return getVoById(id);
    }

    @Override
    public TableDataInfo<WorkflowFormdataVo> queryPageList(WorkflowFormdataBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WorkflowFormdata> lqw = buildQueryWrapper(bo);
        Page<WorkflowFormdataVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<WorkflowFormdataVo> queryList(WorkflowFormdataBo bo) {
        LambdaQueryWrapper<WorkflowFormdata> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<WorkflowFormdata> buildQueryWrapper(WorkflowFormdataBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WorkflowFormdata> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessKey()), WorkflowFormdata::getBusinessKey, bo.getBusinessKey());
        lqw.eq(StringUtils.isNotBlank(bo.getFormKey()), WorkflowFormdata::getFormKey, bo.getFormKey());
        lqw.eq(StringUtils.isNotBlank(bo.getControlId()), WorkflowFormdata::getControlId, bo.getControlId());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), WorkflowFormdata::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowInstanceId()), WorkflowFormdata::getFlowInstanceId, bo.getFlowInstanceId());
        lqw.like(StringUtils.isNotBlank(bo.getControlName()), WorkflowFormdata::getControlName, bo.getControlName());
        lqw.eq(StringUtils.isNotBlank(bo.getControlValue()), WorkflowFormdata::getControlValue, bo.getControlValue());
        lqw.eq(StringUtils.isNotBlank(bo.getControlShowValue()), WorkflowFormdata::getControlShowValue, bo.getControlShowValue());
        lqw.like(StringUtils.isNotBlank(bo.getTaskNodeName()), WorkflowFormdata::getTaskNodeName, bo.getTaskNodeName());
        lqw.like(StringUtils.isNotBlank(bo.getCreateName()), WorkflowFormdata::getCreateName, bo.getCreateName());
        lqw.eq(StringUtils.isNotBlank(bo.getBatchNo()), WorkflowFormdata::getBatchNo, bo.getBatchNo());
        return lqw;
    }

    @Override
    public Boolean insertByBo(WorkflowFormdataBo bo) {
        WorkflowFormdata add = BeanUtil.toBean(bo, WorkflowFormdata.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(WorkflowFormdataBo bo) {
        WorkflowFormdata update = BeanUtil.toBean(bo, WorkflowFormdata.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(WorkflowFormdata entity){
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }
}
