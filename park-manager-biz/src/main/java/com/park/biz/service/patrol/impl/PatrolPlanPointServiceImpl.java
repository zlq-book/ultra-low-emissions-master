package com.park.biz.service.patrol.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.patrol.PatrolPlanPointBo;
import com.park.biz.domain.entity.patrol.PatrolPlanPoint;
import com.park.biz.mapper.PatrolPlanPointMapper;
import com.park.biz.service.patrol.IPatrolPlanPointService;
import com.park.biz.domain.vo.patrol.PatrolPlanPointVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;

/**
 * 巡检计划点位Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Service
public class PatrolPlanPointServiceImpl
    extends ServicePlusImpl<PatrolPlanPointMapper, PatrolPlanPoint, PatrolPlanPointVo>
    implements IPatrolPlanPointService {

    @Override
    public PatrolPlanPointVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<PatrolPlanPointVo> queryPageList(PatrolPlanPointBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PatrolPlanPoint> lqw = buildQueryWrapper(bo);
        Page<PatrolPlanPointVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<PatrolPlanPointVo> queryList(PatrolPlanPointBo bo) {
        LambdaQueryWrapper<PatrolPlanPoint> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<PatrolPlanPoint> buildQueryWrapper(PatrolPlanPointBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PatrolPlanPoint> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPlanId() != null, PatrolPlanPoint::getPlanId, bo.getPlanId());
        lqw.like(StringUtils.isNotBlank(bo.getPlanName()), PatrolPlanPoint::getPlanName, bo.getPlanName());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanNo()), PatrolPlanPoint::getPlanNo, bo.getPlanNo());
        lqw.eq(bo.getPointId() != null, PatrolPlanPoint::getPointId, bo.getPointId());
        lqw.eq(bo.getPointType() != null, PatrolPlanPoint::getPointType, bo.getPointType());
        return lqw;
    }

    @Override
    public Boolean insertByBo(PatrolPlanPointBo bo) {
        PatrolPlanPoint add = BeanUtil.toBean(bo, PatrolPlanPoint.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(PatrolPlanPointBo bo) {
        PatrolPlanPoint update = BeanUtil.toBean(bo, PatrolPlanPoint.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(PatrolPlanPoint entity) {
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }
}
