package com.park.biz.service.patrol.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.bo.patrol.MobilePatrolTaskPointBo;
import com.park.biz.domain.bo.patrol.PatrolTaskPointBo;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.alarm.IAlarmInfoService;
import com.park.biz.service.patrol.IPatrolTaskPointService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 巡检任务点位Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Service
public class PatrolTaskPointServiceImpl
    extends ServicePlusImpl<PatrolTaskPointMapper, PatrolTaskPoint, PatrolTaskPointVo>
    implements IPatrolTaskPointService {

    @Autowired
    private IAlarmInfoService iAlarmInfoService;


    @Override
    public PatrolTaskPointVo queryById(Long id) {
        PatrolTaskPointVo pointVo = getVoById(id);
        if(StringUtils.isNotEmpty(pointVo)){
            LambdaQueryWrapper<AlarmInfo> wrapper = Wrappers.lambdaQuery();
            wrapper.eq(pointVo.getId()!=null,AlarmInfo::getTaskPointId,pointVo.getId())
                .orderByDesc(AlarmInfo::getCreateTime)
                .last("limit 1");
            AlarmInfo voOne = iAlarmInfoService.getOne(wrapper);
            if(StringUtils.isNotEmpty(voOne)){
                pointVo.setAlarmContent(voOne.getAlarmContent());
                pointVo.setAlarmName(voOne.getAlarmName());
                pointVo.setAlarmImg(voOne.getAlarmData());
                pointVo.setAlarmLocation(voOne.getDevicePlace());
            }
        }
        return pointVo;
    }

    @Override
    public TableDataInfo<PatrolTaskPointVo> queryPageList(PatrolTaskPointBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PatrolTaskPoint> lqw = buildQueryWrapper(bo);
        Page<PatrolTaskPointVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<PatrolTaskPointVo> queryList(PatrolTaskPointBo bo) {
        LambdaQueryWrapper<PatrolTaskPoint> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<PatrolTaskPoint> buildQueryWrapper(PatrolTaskPointBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PatrolTaskPoint> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPlanId() != null, PatrolTaskPoint::getPlanId, bo.getPlanId());
        lqw.like(StringUtils.isNotBlank(bo.getPlanName()), PatrolTaskPoint::getPlanName, bo.getPlanName());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanNo()), PatrolTaskPoint::getPlanNo, bo.getPlanNo());
        lqw.eq(bo.getTaskId() != null, PatrolTaskPoint::getTaskId, bo.getTaskId());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), PatrolTaskPoint::getTaskName, bo.getTaskName());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskNo()), PatrolTaskPoint::getTaskNo, bo.getTaskNo());
        lqw.eq(bo.getPointId() != null, PatrolTaskPoint::getPointId, bo.getPointId());
        lqw.eq(bo.getPointType() != null, PatrolTaskPoint::getPointType, bo.getPointType());
        lqw.eq(bo.getStartDate() != null, PatrolTaskPoint::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, PatrolTaskPoint::getEndDate, bo.getEndDate());
        lqw.eq(bo.getTaskType() != null, PatrolTaskPoint::getTaskType, bo.getTaskType());
        lqw.eq(bo.getCompanyId() != null, PatrolTaskPoint::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), PatrolTaskPoint::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getPrincipalId() != null, PatrolTaskPoint::getPrincipalId, bo.getPrincipalId());
        lqw.like(StringUtils.isNotBlank(bo.getPrincipalName()), PatrolTaskPoint::getPrincipalName,
            bo.getPrincipalName());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorIds()), PatrolTaskPoint::getExecutorIds, bo.getExecutorIds());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorNames()), PatrolTaskPoint::getExecutorNames, bo.getExecutorNames());
        lqw.eq(bo.getRealExecutorId() != null, PatrolTaskPoint::getRealExecutorId, bo.getRealExecutorId());
        lqw.like(StringUtils.isNotBlank(bo.getRealExecutorName()), PatrolTaskPoint::getRealExecutorName,
            bo.getRealExecutorName());
        lqw.eq(bo.getPatrolStatus() != null, PatrolTaskPoint::getPatrolStatus, bo.getPatrolStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getPatrolRemark()), PatrolTaskPoint::getPatrolRemark, bo.getPatrolRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getPatrolImg()), PatrolTaskPoint::getPatrolImg, bo.getPatrolImg());
        lqw.eq(bo.getPatrolTime() != null, PatrolTaskPoint::getPatrolTime, bo.getPatrolTime());
        return lqw;
    }

    @Override
    public Boolean insertByBo(PatrolTaskPointBo bo) {
        PatrolTaskPoint add = BeanUtil.toBean(bo, PatrolTaskPoint.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(PatrolTaskPointBo bo) {
        PatrolTaskPoint update = BeanUtil.toBean(bo, PatrolTaskPoint.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    @Override
    public Boolean mobileUpdateByBo(MobilePatrolTaskPointBo bo) {
        //判断点位信息是否异常
        if (bo.getPatrolStatus().equals(1)){
            //正常
            PatrolTaskPoint update = BeanUtil.toBean(bo, PatrolTaskPoint.class);
            update.setPatrolTaskPointStatus(3);
            update.setPatrolTime(DateUtil.date(System.currentTimeMillis()));
            validEntityBeforeSave(update);
            return updateById(update);
        }else if(bo.getPatrolStatus().equals(2)){
            //异常
            PatrolTaskPoint update = BeanUtil.toBean(bo, PatrolTaskPoint.class);
            validEntityBeforeSave(update);
            update.setPatrolTime(DateUtil.date(System.currentTimeMillis()));
            update.setPatrolTaskPointStatus(3);
            boolean flag1 = updateById(update);
            boolean flag2 = false;
            if(flag1){
                AlarmInfoBo alarmInfoBo = new AlarmInfoBo();
                alarmInfoBo.setTaskPointId(update.getId());
                alarmInfoBo.setAlarmName(bo.getAlarmName());
                alarmInfoBo.setDevicePlace(bo.getAlarmLocation());
                alarmInfoBo.setAlarmData(bo.getAlarmImg());
                alarmInfoBo.setAlarmContent(bo.getAlarmContent());
                alarmInfoBo.setState(1L);
                alarmInfoBo.setPointType(2);
                flag2 = iAlarmInfoService.busInsertByBo(alarmInfoBo);
            }
            return flag1 && flag2;
        }
        return false;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(PatrolTaskPoint entity) {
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
