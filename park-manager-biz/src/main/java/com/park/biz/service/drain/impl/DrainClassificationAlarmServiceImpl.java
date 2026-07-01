package com.park.biz.service.drain.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.biz.domain.bo.drain.DrainClassificationAlarmBo;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.drain.DrainClassificationAlarm;
import com.park.biz.domain.entity.drain.DrainClassificationProblem;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.vo.drain.DrainClassificationAlarmVo;
import com.park.biz.mapper.AlarmInfoMapper;
import com.park.biz.mapper.DrainClassificationAlarmMapper;
import com.park.biz.mapper.DrainClassificationProblemMapper;
import com.park.biz.service.drain.IDrainClassificationAlarmService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.eventCenter.AlarmInfoState;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * @ClassName DrainClassificationAlarmServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/12 17:26
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class DrainClassificationAlarmServiceImpl extends ServicePlusImpl<DrainClassificationAlarmMapper, DrainClassificationAlarm, DrainClassificationAlarmVo> implements IDrainClassificationAlarmService {

    private final AlarmInfoMapper alarmInfoMapper;
    private final DrainClassificationGradedServiceImpl drainClassificationGradedService;

    @Override
    public TableDataInfo<DrainClassificationAlarmVo> queryPageList(DrainClassificationAlarmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainClassificationAlarm> lqw = buildQueryWrapper(bo);
        Page<DrainClassificationAlarmVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }

    @Override
    public List<DrainClassificationAlarmVo> queryList(DrainClassificationAlarmBo bo) {
        LambdaQueryWrapper<DrainClassificationAlarm> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insertList() {
        List<DrainClassificationAlarm> alarmInfos = alarmInfoMapper.getDrainAlarmData(DeviceTypeEnum.DRAIN.getCode());
        if(alarmInfos.size() > 0){
            baseMapper.insertAll(alarmInfos);
        }
        List<DrainClassificationAlarm> drainClassificationAlarms = baseMapper.selectList(
            Wrappers.<DrainClassificationAlarm>query().lambda()
                .eq(DrainClassificationAlarm::getDelFlag, DelFlagEnum.OK.getCode())
                .in(DrainClassificationAlarm::getState,
                    Arrays.asList(AlarmInfoState.WAIT.getCode(), AlarmInfoState.MISINFORMATION.getCode(), AlarmInfoState.WELL.getCode()))
        );
        for(DrainClassificationAlarm a : drainClassificationAlarms){
            AlarmInfo alarmInfo = alarmInfoMapper.selectById(a.getAlarmId());
            LambdaUpdateWrapper<DrainClassificationAlarm> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper
                .eq(DrainClassificationAlarm::getId, a.getId())
                .set(DrainClassificationAlarm::getState, alarmInfo.getState());
            baseMapper.update(null, updateWrapper);
            if(AlarmInfoState.FINISH.getCode() == alarmInfo.getState()){
//                CompletableFuture.runAsync(() ->
//                    drainClassificationGradedService.updateGradedOne(a.getDrainId())
//                );
                drainClassificationGradedService.updateGradedOne(a.getDrainId());
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirm(DrainClassificationAlarmBo bo) {
        LambdaUpdateWrapper<DrainClassificationAlarm> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper
            .eq(DrainClassificationAlarm::getId, bo.getId())
            .set(DrainClassificationAlarm::getIsConfirm, bo.getIsConfirm());
        baseMapper.update(null, updateWrapper);
//        CompletableFuture.runAsync(() ->
//            drainClassificationGradedService.updateGradedOne(bo.getDrainId())
//        );
        drainClassificationGradedService.updateGradedOne(bo.getDrainId());
    }

    private LambdaQueryWrapper<DrainClassificationAlarm> buildQueryWrapper(DrainClassificationAlarmBo bo) {
        LambdaQueryWrapper<DrainClassificationAlarm> lqw = Wrappers.lambdaQuery();
        lqw.eq(DrainClassificationAlarm::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.eq(bo.getState() != null, DrainClassificationAlarm::getState, bo.getState());
        lqw.like(StringUtils.isNotBlank(bo.getDrainName()), DrainClassificationAlarm::getDrainName, bo.getDrainName());
        lqw.ge(bo.getSearchStartTime() != null, DrainClassificationAlarm::getReportTime, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, DrainClassificationAlarm::getReportTime, bo.getSearchEndTime());
        lqw.orderByDesc(DrainClassificationAlarm::getId);
        return lqw;
    }
}
