package com.park.biz.service.drain.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.DrainClassificationGradedBo;
import com.park.biz.domain.entity.drain.DrainClassificationAlarm;
import com.park.biz.domain.entity.drain.DrainClassificationGraded;
import com.park.biz.domain.entity.drain.DrainClassificationProblem;
import com.park.biz.domain.entity.drain.DrainRectificationRecords;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.drain.DrainClassificationGradedLevelNumVo;
import com.park.biz.domain.vo.drain.DrainClassificationGradedVo;
import com.park.biz.mapper.DrainClassificationAlarmMapper;
import com.park.biz.mapper.DrainClassificationGradedMapper;
import com.park.biz.mapper.DrainClassificationProblemMapper;
import com.park.biz.mapper.DrainRectificationRecordsMapper;
import com.park.biz.service.drain.IDrainClassificationGradedService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.shaoxing.DrainClassificationTypeEnum;
import com.park.common.enums.device.shaoxing.DrainProblemTypeEnum;
import com.park.common.enums.device.shaoxing.DrainScoreEnum;
import com.park.common.enums.eventCenter.AlarmInfoState;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/**
 * @ClassName DrainClassificationGradedServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/18 10:19
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class DrainClassificationGradedServiceImpl extends ServicePlusImpl<DrainClassificationGradedMapper, DrainClassificationGraded, DrainClassificationGradedVo> implements IDrainClassificationGradedService {

    private final DrainClassificationProblemMapper drainClassificationProblemMapper;
    private final DrainClassificationAlarmMapper drainClassificationAlarmMapper;
    private final DrainRectificationRecordsMapper drainRectificationRecordsMapper;

    @Override
    public Boolean insertByBo(DrainClassificationGradedBo bo) {
        DrainClassificationGraded add = BeanUtil.toBean(bo, DrainClassificationGraded.class);
        add.setRatingLevel(3);
        add.setTotalScore(100);
        add.setIsVetoIndicators(0);
        add.setProblemDiscoveryScore(DrainScoreEnum.PROBLEM_SCORE.getCode());
        add.setIntelligentMonitorScore(DrainScoreEnum.INTELLIGENT_SCORE.getCode());
        add.setStandardizedConstructionScore(DrainScoreEnum.STANDARD_SCORE.getCode());
        add.setLastedTime("0天0小时");
        add.setIsHistroy(0);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        return flag;
    }

    @Override
    public List<DrainClassificationGradedVo> queryList(DrainClassificationGradedBo bo) {
        LambdaQueryWrapper<DrainClassificationGraded> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public TableDataInfo<DrainClassificationGradedVo> queryPageList(DrainClassificationGradedBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainClassificationGraded> lqw = buildQueryWrapper(bo);
        Page<DrainClassificationGradedVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGraded() {
        List<DrainClassificationGraded> list = baseMapper.selectList(
            Wrappers.<DrainClassificationGraded>query().lambda()
                .eq(DrainClassificationGraded::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationGraded::getIsHistroy, 0)
        );
        for(DrainClassificationGraded g : list){
            updateGradedOne(g.getDrainId());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
//    @Async
    public void updateGradedOne(Long drainId){
        DrainClassificationGraded graded = new DrainClassificationGraded();
        List<DrainClassificationGraded> gs = baseMapper.selectList(
            Wrappers.<DrainClassificationGraded>query().lambda()
                .eq(DrainClassificationGraded::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationGraded::getIsHistroy, 0)
                .eq(DrainClassificationGraded::getDrainId, drainId)
                .orderByDesc(DrainClassificationGraded::getId)
        );
        DrainClassificationGraded g = gs.get(0);
        Integer problemScore = DrainScoreEnum.PROBLEM_SCORE.getCode();
        Integer standardScore = DrainScoreEnum.STANDARD_SCORE.getCode();
        Integer intelligentScore = DrainScoreEnum.INTELLIGENT_SCORE.getCode();
        //否决指标
        List<DrainClassificationProblem> indexList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.INDEX.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
        );

        //问题发现-上级整治任务
        List<DrainClassificationProblem> superiorList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.PROBLEM.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
                .eq(DrainClassificationProblem::getProblemType, DrainProblemTypeEnum.SUPERIOR_RECTIFICATION_TASK.getCode())
                .orderByAsc(DrainClassificationProblem::getPlannedRectificationTime)
        );
        if(superiorList.size() > 0){
            problemScore = problemScore - 15;
            if(superiorList.get(0).getPlannedRectificationTime().compareTo(new Date()) < 0){
                problemScore = problemScore - 15;
            }
        }
        //问题发现-河湖长日常巡查
        List<DrainClassificationProblem> riverList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.PROBLEM.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
                .eq(DrainClassificationProblem::getProblemType, DrainProblemTypeEnum.RIVER_LAKE_DAILY_PATROLS.getCode())
                .orderByAsc(DrainClassificationProblem::getPlannedRectificationTime)
        );
        if(riverList.size() > 0){
            problemScore = problemScore - 15;
            if(riverList.get(0).getPlannedRectificationTime().compareTo(new Date()) < 0){
                problemScore = problemScore - 15;
            }
        }
        //标识牌破损
        List<DrainClassificationProblem> damagedList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.STANDARD.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
                .eq(DrainClassificationProblem::getProblemType, DrainProblemTypeEnum.DAMAGED_SIGNAGE.getCode())
                .orderByAsc(DrainClassificationProblem::getPlannedRectificationTime)
        );
        if(damagedList.size() > 0){
            standardScore = standardScore - 5;
        }
        //标识牌信息缺失
        List<DrainClassificationProblem> missingList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.STANDARD.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
                .eq(DrainClassificationProblem::getProblemType, DrainProblemTypeEnum.MISSING_SIGNAGE_INFORMATION.getCode())
                .orderByAsc(DrainClassificationProblem::getPlannedRectificationTime)
        );
        if(missingList.size() > 0){
            standardScore = standardScore - 5;
        }
        //标识标牌未设置
        List<DrainClassificationProblem> notSetList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.STANDARD.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
                .eq(DrainClassificationProblem::getProblemType, DrainProblemTypeEnum.IDENTIFICATION_NOT_SET_UP.getCode())
                .orderByAsc(DrainClassificationProblem::getPlannedRectificationTime)
        );
        if(notSetList.size() > 0){
            standardScore = standardScore - 5;
        }
        //排口未备案
        List<DrainClassificationProblem> notRegisteredList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.STANDARD.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
                .eq(DrainClassificationProblem::getProblemType, DrainProblemTypeEnum.DRAIN_NOT_REGISTERED.getCode())
                .orderByAsc(DrainClassificationProblem::getPlannedRectificationTime)
        );
        if(notRegisteredList.size() > 0){
            standardScore = standardScore - 10;
        }
        //排口档案信息不全
        List<DrainClassificationProblem> incompleteInformationList = drainClassificationProblemMapper.selectList(
            Wrappers.<DrainClassificationProblem>query().lambda()
                .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationProblem::getType, DrainClassificationTypeEnum.STANDARD.getCode())
                .eq(DrainClassificationProblem::getIsComplete, 0)
                .eq(DrainClassificationProblem::getDrainId, drainId)
                .eq(DrainClassificationProblem::getProblemType, DrainProblemTypeEnum.DRAIN_INCOMPLETE_INFORMATION.getCode())
                .orderByAsc(DrainClassificationProblem::getPlannedRectificationTime)
        );
        if(incompleteInformationList.size() > 0){
            standardScore = standardScore - 5;
        }
        //智能监控
        List<DrainClassificationAlarm> alarmList = drainClassificationAlarmMapper.selectList(
            Wrappers.<DrainClassificationAlarm>query().lambda()
                .eq(DrainClassificationAlarm::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationAlarm::getIsConfirm, 1)
                .eq(DrainClassificationAlarm::getDrainId, drainId)
                .ne(DrainClassificationAlarm::getState, AlarmInfoState.FINISH.getCode())
                .orderByAsc(DrainClassificationAlarm::getReportTime)
        );
        if(alarmList.size() > 0){
            intelligentScore = intelligentScore - 10;
        }

        //
        Integer total = problemScore + standardScore + intelligentScore;
        graded.setProblemDiscoveryScore(problemScore);
        graded.setStandardizedConstructionScore(standardScore);
        graded.setIntelligentMonitorScore(intelligentScore);
        graded.setTotalScore(total);
        graded.setDrainId(g.getDrainId());
        graded.setDrainSerial(g.getDrainSerial());
        graded.setDrainName(g.getDrainName());
        if(indexList.size() > 0){//存着否决指标
            graded.setIsVetoIndicators(1);
            graded.setRatingLevel(1);
        }else{
            graded.setIsVetoIndicators(0);
            Integer level;
            if(total >= 80){
                level = 3;
            }else if(total >= 60){
                level = 2;
            }else{
                level = 1;
            }
            graded.setRatingLevel(level);
        }
        graded.setIsHistroy(0);
        if(graded.getRatingLevel() == g.getRatingLevel()){
            Duration du = Duration.between(LocalDateTime.ofInstant(g.getCreateTime().toInstant(), ZoneId.systemDefault()),LocalDateTime.now());
            String timeStr = g.getLastedTime();
            if(!"0天0小时".equals(timeStr) ) {
                long dayStr = Long.valueOf(timeStr.substring(0, timeStr.indexOf("天"))) + du.toHours() / 24;
                long hourStr = Long.valueOf(timeStr.substring(timeStr.indexOf("天")+1, timeStr.indexOf("小"))) + du.toHours() % 24;
                if (hourStr >= 24) {
                    dayStr = dayStr + 1l;
                    hourStr = hourStr - 24l;
                }
                graded.setLastedTime(dayStr + "天" + hourStr + "小时");
            }else{
                graded.setLastedTime(du.toHours() / 24+"天"+du.toHours() % 24+"小时");
            }
        }else {
            graded.setLastedTime("0天0小时");
        }
        LambdaUpdateWrapper<DrainClassificationGraded> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper
            .eq(DrainClassificationGraded::getDrainId, drainId)
            .set(DrainClassificationGraded::getIsHistroy, 1);
        baseMapper.update(null, updateWrapper);
        baseMapper.insert(graded);
    }

    @Override
    public TableDataInfo<DrainClassificationGradedVo> selectPageDrainClassificationGradedList(DrainClassificationGradedBo bo, PageQuery pageQuery) {
        Page<DrainClassificationGradedVo> page = baseMapper.selectPageDrainClassificationGradedList(pageQuery.build(),bo);
        return TableDataInfo.build(page);
    }

    @Override
    public List<DrainClassificationGradedVo> selectDrainClassificationGradedList(DrainClassificationGradedBo bo) {
        return baseMapper.selectPageDrainClassificationGradedList(bo);
    }

    @Override
    public List<DrainClassificationGradedVo> getGradedList30(Long drainId) {
        return baseMapper.getGradedList30(drainId);
    }

    @Override
    public List<DrainClassificationGradedVo> getGradedList7(Long drainId) {
        return baseMapper.getGradedList7(drainId);
    }

    @Override
    public List<DrainClassificationGradedLevelNumVo> getDrainGradedNums() {
        Long count = baseMapper.selectCount(
            Wrappers.<DrainClassificationGraded>query().lambda()
                .eq(DrainClassificationGraded::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationGraded::getIsHistroy, 0)
        );
        List<DrainClassificationGradedLevelNumVo> drainGradedNums = baseMapper.getDrainGradedNums();
        if(drainGradedNums.size() > 0){
            drainGradedNums.get(0).setDrainNum(count.intValue());
        }
        return drainGradedNums;
    }

    @Override
    public List<NameValue> getscore(Long id) {
        List<NameValue> list = new LinkedList<>();
        DrainClassificationGraded graded = baseMapper.selectById(id);
        list.add(new NameValue("problem_score",new BigDecimal(graded.getProblemDiscoveryScore())));
        list.add(new NameValue("problem_total_score",new BigDecimal(DrainScoreEnum.PROBLEM_SCORE.getCode())));
        list.add(new NameValue("standard_score",new BigDecimal(graded.getStandardizedConstructionScore())));
        list.add(new NameValue("standard_total_score",new BigDecimal(DrainScoreEnum.STANDARD_SCORE.getCode())));
        list.add(new NameValue("intelligent_score",new BigDecimal(graded.getIntelligentMonitorScore())));
        list.add(new NameValue("intelligent_total_score",new BigDecimal(DrainScoreEnum.INTELLIGENT_SCORE.getCode())));
        return list;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        ids.forEach(id -> {
            List<DrainClassificationProblem> problems = drainClassificationProblemMapper.selectList(
                Wrappers.<DrainClassificationProblem>query().lambda()
                    .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainClassificationProblem::getDrainId, id)
            );
            for(DrainClassificationProblem p : problems){
                drainRectificationRecordsMapper.delete(
                    Wrappers.<DrainRectificationRecords>query().lambda()
                        .eq(DrainRectificationRecords::getDrainProblemId, p.getId())
                );
            }
            drainClassificationProblemMapper.delete(
                Wrappers.<DrainClassificationProblem>query().lambda()
                    .eq(DrainClassificationProblem::getDrainId, id)
            );
            drainClassificationAlarmMapper.delete(
                Wrappers.<DrainClassificationAlarm>query().lambda()
                    .eq(DrainClassificationAlarm::getDrainId, id)
            );
            baseMapper.delete(
                Wrappers.<DrainClassificationGraded>query().lambda()
                    .eq(DrainClassificationGraded::getDrainId, id)
            );
        });
        return true;
    }

    private LambdaQueryWrapper<DrainClassificationGraded> buildQueryWrapper(DrainClassificationGradedBo bo) {
        LambdaQueryWrapper<DrainClassificationGraded> lqw = Wrappers.lambdaQuery();
        lqw.eq(DrainClassificationGraded::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.eq(bo.getIsHistroy() != null, DrainClassificationGraded::getIsHistroy, bo.getIsHistroy());
        lqw.eq(bo.getRatingLevel() != null, DrainClassificationGraded::getRatingLevel, bo.getRatingLevel());
        lqw.like(StringUtils.isNotBlank(bo.getDrainName()), DrainClassificationGraded::getDrainName, bo.getDrainName());
        lqw.orderByDesc(DrainClassificationGraded::getRatingLevel).orderByDesc(DrainClassificationGraded::getId);
        return lqw;
    }

    private void validEntityBeforeSave(DrainClassificationGraded entity) {
        DrainClassificationGraded mod = baseMapper.selectOne(
            Wrappers.<DrainClassificationGraded>query().lambda()
                .eq(DrainClassificationGraded::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainClassificationGraded::getDrainId, entity.getDrainId())
        );
        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同排口");
        }
    }
}
