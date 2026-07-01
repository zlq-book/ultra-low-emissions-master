package com.park.activiti.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.park.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.dto.PersonWorkStat;
import com.park.activiti.domain.dto.StatHandledDetail;
import com.park.activiti.domain.dto.StatHandledPerson;
import com.park.activiti.mapper.MyStatMapper;
import com.park.activiti.service.StatService;
import com.park.common.enums.DelFlagEnum;
import com.park.system.SysMessages;
import com.park.system.mapper.SysMessagesMapper;
import com.park.system.mapper.SysUserMapper;

/**
 * 统计service实现类
 *
 * @Author: WenWeiJing
 * @Date: 2022/2/4
 */
@Service
public class StatServiceImpl implements StatService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private MyStatMapper myStatMapper;

    @Autowired
    private SysMessagesMapper sysMessagesMapper;

    /**
     * 统计指定月份工作人员情况
     *
     * @param date 月份日期
     * @return
     */
    public PersonWorkStat personWorkStat(Date date) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        Date startTime = calendar.getTime();

        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        Date endTime = calendar.getTime();

        List<StatHandledPerson> statAlarm = myStatMapper.statAlarmHandledInfo(startTime, endTime);
        Map<Long, StatHandledPerson> statAlarmMap = statAlarm.stream()
            .collect(Collectors.toMap(StatHandledPerson::getUserId, a -> a, (k1, k2) -> k1));
        List<StatHandledPerson> statProblem = myStatMapper.statProblemHandledInfo(startTime, endTime);
        Map<Long, StatHandledPerson> statProblemMap = statProblem.stream()
            .collect(Collectors.toMap(StatHandledPerson::getUserId, a -> a, (k1, k2) -> k1));

        List<Long> userIds = statAlarm.stream().map(StatHandledPerson::getUserId).collect(Collectors.toList());
        userIds.addAll(statProblem.stream().map(StatHandledPerson::getUserId).collect(Collectors.toList()));
        userIds = userIds.stream().distinct().collect(Collectors.toList());

        List<StatHandledDetail> statHandledPeople = new ArrayList<>();

//        Integer totalHandledAlarm = 0;
//        Integer totalHandledProblem = 0;
        for (Long userId : userIds) {
            StatHandledDetail statHandledDetail = new StatHandledDetail();
            statHandledDetail.setUserId(userId);
            statHandledDetail.setName(sysUserMapper.selectById(userId).getNickName());

            Integer alarmSize = 0;
            Integer problemSize = 0;

            StatHandledPerson statAlarmPerson = statAlarmMap.get(userId);
            if (statAlarmPerson != null) {
                alarmSize = statAlarmPerson.getTotal();
            }

            StatHandledPerson statProblemPerson = statProblemMap.get(userId);
            if (statProblemPerson != null) {
                problemSize = statProblemPerson.getTotal();
            }

            statHandledDetail.setAlarmSize(alarmSize);
            statHandledDetail.setProblemSize(problemSize);
            statHandledDetail.setTotal(alarmSize+problemSize);
            statHandledPeople.add(statHandledDetail);

//            totalHandledAlarm += alarmSize;
//            totalHandledProblem += problemSize;
        }

        statHandledPeople=statHandledPeople.stream().sorted(Comparator.comparing(StatHandledDetail::getTotal).reversed()).collect(Collectors.toList());
        if(statHandledPeople.size()>10){
            statHandledPeople=statHandledPeople.subList(0,10);
        }


//        Integer alarmNumber = myStatMapper.statAlarmParticipationNumber(startTime, endTime);
//        Integer problemNumber = myStatMapper.statProblemParticipationNumber(startTime, endTime);

        Integer totalHandledAlarm = myStatMapper.statFilingAlarm(startTime, endTime);//完成和忽略
        Integer affirmAlarm = myStatMapper.statAffirmAlarm(startTime, endTime);//完成和忽略
        Integer totalHandledProblem = myStatMapper.statFilingReportInfo(startTime,endTime);//确认数量
        Integer affirmReportInfo = myStatMapper.statAffirmReportInfo(startTime, endTime);//确认数量
        PersonWorkStat personWorkStat = new PersonWorkStat();
        personWorkStat.setTotalPerson(userIds.size());
        personWorkStat.setTotalHandledAlarm(totalHandledAlarm+affirmAlarm);
        personWorkStat.setTotalHandledProblem(totalHandledProblem+affirmReportInfo);
        personWorkStat.setTotalHandled(totalHandledAlarm+affirmAlarm + totalHandledProblem+affirmReportInfo);
        personWorkStat.setStatHandledPerson(statHandledPeople);

        return personWorkStat;
    }

    /**
     * 统计指定月份短信发送条数
     *
     * @param date 月份日期
     * @return
     */
    public Integer msgSize(Date date) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        Date startTime = calendar.getTime();

        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        Date endTime = calendar.getTime();

        Integer size=0;
        List<SysMessages> sysMessages = sysMessagesMapper.selectList(Wrappers.<SysMessages>query().lambda()
            .eq(SysMessages::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(SysMessages::getBusinessType, 1)
            .between(SysMessages::getCreateTime, startTime, endTime));
        for (SysMessages msg:sysMessages) {
            String tel = msg.getTel();
            if(StringUtils.isNotBlank(tel)){
                size+=tel.split(",").length;
            }
        }

        return size;
    }
}
