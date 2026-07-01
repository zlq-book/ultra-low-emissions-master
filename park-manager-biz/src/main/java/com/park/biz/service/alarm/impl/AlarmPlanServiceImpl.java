package com.park.biz.service.alarm.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.alarm.AlarmPlanBo;
import com.park.biz.domain.bo.alarm.AlarmPlanDetailBo;
import com.park.biz.domain.entity.alarm.AlarmPlan;
import com.park.biz.domain.entity.alarm.AlarmPlanDetail;
import com.park.biz.domain.vo.alarm.AlarmPlanVo;
import com.park.biz.mapper.AlarmPlanDetailMapper;
import com.park.biz.mapper.AlarmPlanMapper;
import com.park.biz.service.alarm.IAlarmPlanService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * @ClassName AlarmPlanServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2023/10/7 14:20
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class AlarmPlanServiceImpl extends ServicePlusImpl<AlarmPlanMapper, AlarmPlan, AlarmPlanVo> implements IAlarmPlanService {

    private final AlarmPlanDetailMapper alarmPlanDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(AlarmPlanBo bo) {
        AlarmPlan add = BeanUtil.toBean(bo, AlarmPlan.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        List<AlarmPlanDetail> details = new ArrayList<>();
        String groupName = "";
        String uuid = "";
        for (AlarmPlanDetailBo detail : bo.getPlanDetailBoList()) {
            if (!groupName.equals(detail.getGroupName())) {
                groupName = detail.getGroupName();
                uuid = UUID.randomUUID().toString();
            }
            detail.setPlanId(add.getId());
            detail.setUuid(uuid);
            details.add(BeanUtil.toBean(detail, AlarmPlanDetail.class));
        }
        alarmPlanDetailMapper.insertAll(details);
        return flag;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(AlarmPlanBo bo) {
        AlarmPlan update = BeanUtil.toBean(bo, AlarmPlan.class);
        validEntityBeforeSave(update);
        boolean flag = updateById(update);
        alarmPlanDetailMapper.delete(
            Wrappers.<AlarmPlanDetail>query().lambda()
                .eq(AlarmPlanDetail::getPlanId, update.getId())
        );
        List<AlarmPlanDetail> details = new ArrayList<>();
        String groupName = "";
        String uuid = "";
        for (AlarmPlanDetailBo detail : bo.getPlanDetailBoList()) {
            if (!groupName.equals(detail.getGroupName())) {
                groupName = detail.getGroupName();
                uuid = UUID.randomUUID().toString();
            }
            detail.setPlanId(update.getId());
            detail.setUuid(uuid);
            details.add(BeanUtil.toBean(detail, AlarmPlanDetail.class));
        }
        alarmPlanDetailMapper.insertAll(details);
        return flag;
    }

    @Override
    public TableDataInfo<AlarmPlanVo> queryPageList(AlarmPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmPlan> lqw = buildQueryWrapper(bo);
        Page<AlarmPlanVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        ids.forEach(id -> {
            alarmPlanDetailMapper.delete(
                Wrappers.<AlarmPlanDetail>query().lambda()
                    .eq(AlarmPlanDetail::getPlanId, id)
            );
        });
        return removeByIds(ids);
    }

    @Override
    public AlarmPlanVo queryById(Long id) {
        AlarmPlanVo vo = getVoById(id);
        if (vo == null) {
            return null;
        }
        List<AlarmPlanDetailBo> alarmPlanDetailVoList = alarmPlanDetailMapper.selectVoList(
            Wrappers.<AlarmPlanDetail>query().lambda()
                .eq(AlarmPlanDetail::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(AlarmPlanDetail::getPlanId, vo.getId())
            , AlarmPlanDetailBo.class
        );
        vo.setPlanDetailBoList(alarmPlanDetailVoList);
        return vo;
    }

    private LambdaQueryWrapper<AlarmPlan> buildQueryWrapper(AlarmPlanBo bo) {
        LambdaQueryWrapper<AlarmPlan> lqw = Wrappers.lambdaQuery();
        lqw.eq(AlarmPlan::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.like(StringUtils.isNotBlank(bo.getPlanName()), AlarmPlan::getPlanName, bo.getPlanName());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), AlarmPlan::getDeviceName, bo.getDeviceName());
        lqw.eq(bo.getDeviceType() != null, AlarmPlan::getDeviceType, bo.getDeviceType());
        lqw.orderByDesc(AlarmPlan::getId);
        return lqw;
    }

    private void validEntityBeforeSave(AlarmPlan entity) {
        AlarmPlan mod = baseMapper.selectOne(
            Wrappers.<AlarmPlan>query().lambda()
                .eq(AlarmPlan::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(AlarmPlan::getPlanName, entity.getPlanName())
                .eq(AlarmPlan::getDeviceId, entity.getDeviceId())
        );
        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同数据");
        }
    }
}
