package com.park.biz.manager;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.dto.*;
import com.park.biz.domain.dto.WaterQualityDto;
import com.park.biz.domain.dto.epc.EpcCompanyDto;
import com.park.biz.domain.dto.epc.EpcListResult;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyGraded;
import com.park.biz.domain.entity.company.CompanyGradedRules;
import com.park.biz.domain.entity.event.EventStats;
import com.park.biz.domain.entity.event.EventStatsWarnSensor;
import com.park.biz.domain.entity.event.EventStatsWaterQuality;
import com.park.biz.domain.vo.company.*;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.CompanyGradedMapper;
import com.park.biz.mapper.CompanySpecialMapper;
import com.park.biz.mapper.CompanyProblemMapper;
import com.park.biz.mapper.CompanyGradedRulesMapper;
import com.park.biz.service.company.ICompanyGradedService;
import com.park.biz.service.company.ICompanyProblemService;
import com.park.biz.service.company.ICompanyService;
import com.park.biz.service.company.ICompanySpecialService;
import com.park.biz.third.epc.config.EpcConfig;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.JsonUtils;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description: 企业分级情况统计服务
 * @Author: cdl
 * @Date: 2024/06/03
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyGradedManager {

    private final CompanyGradedMapper companyGradedMapper;
    private final CompanySpecialMapper companySpecialMapper;
    private final CompanyGradedRulesMapper companyGradedRulesMapper;
    private final CompanyProblemMapper companyProblemMapper;

    private final ICompanyGradedService iCompanyGradedService;
    private final ICompanyProblemService iCompanyProblemService;
    private final ICompanySpecialService iCompanySpecialService;
    private final ICompanyService iCompanyService;
    private final EpcConfig epcConfig;

    /**
     * 定时计算问题发现得分
     */
    public void countProblemScore() {

        List<CompanyAllVo> voList =iCompanyService.all();
        List<CompanyGradedRules> ruleCList = companyGradedRulesMapper.getByRuleType("C");
        List<CompanyGradedRules> ruleBList = companyGradedRulesMapper.getByRuleType("B");
        List<CompanyGradedRules> ruleAList = companyGradedRulesMapper.getByRuleType("A");
        for(CompanyAllVo vo : voList){
            CompanyGraded graded = new CompanyGraded();
            graded.setCompanyId(vo.getId());
            graded.setCompanyName(vo.getCompanyName());

            //定时计算问题发现得分
            List<CompanyProblemVo> problemList = iCompanyProblemService.queryByCompanyId(vo.getId());
            int problemScore = ruleCList.get(0).getRuleScore() ;//问题发现初始分
            int  problemUnrectifiedNum = 0;//问题发现未整改的问题数
            if(problemList.size()>0){
                for(CompanyProblemVo problem : problemList){
                    if(problem.getRectificationStatus().equals("0")){
                        problemUnrectifiedNum = problemUnrectifiedNum +1;
                    }
                }
                graded.setProblemTotalNum(problemList.size());
                graded.setProblemRectifiedNum(problemList.size()-problemUnrectifiedNum);
                graded.setProblemUnrectifiedNum(problemUnrectifiedNum);
                if(problemScore + problemUnrectifiedNum * ruleCList.get(0).getAddScore()<0){
                    graded.setProblemDiscoveryScore(0);
                }else{
                    graded.setProblemDiscoveryScore(problemScore + problemUnrectifiedNum * ruleCList.get(0).getAddScore());
                }
            }else{
                graded.setProblemTotalNum(0);
                graded.setProblemRectifiedNum(0);
                graded.setProblemUnrectifiedNum(0);;
                graded.setProblemDiscoveryScore(ruleCList.get(0).getRuleScore());
            }

            //定时计算专项整治得分
            List<CompanySpecialVo> specialList = companySpecialMapper.queryByCompanyId(vo.getId());
            int  specialUnrectifiedNum = 0;//专项整治未整改的问题数
            int  specialRectifiedNum = 0;
            if(specialList.size()>0){
                for(CompanySpecialVo speVo : specialList){
                    if(speVo.getRectificationStatus().equals("0")){
                        specialUnrectifiedNum = specialUnrectifiedNum +1;
                    }else{
                        specialRectifiedNum = specialRectifiedNum +1;
                    }
                }
                graded.setSpecialTotalNum(specialList.size());
                graded.setSpecialRectifiedNum(specialRectifiedNum);
                graded.setSpecialUnrectifiedNum(specialUnrectifiedNum);
                for(CompanyGradedRules rule : ruleBList){
                    if((int)((double)specialRectifiedNum/(double)specialList.size()*100)>=rule.getMinReformPercent()){
                        if(rule.getRuleScore()>0){
                            graded.setSpecialRectificationScore(rule.getRuleScore());
                            break;
                        }else{
                            if(specialRectifiedNum*rule.getAddScore()>rule.getMaxScore()){
                                graded.setSpecialRectificationScore(rule.getMaxScore());
                            }else{
                                graded.setSpecialRectificationScore(specialRectifiedNum*rule.getAddScore());
                            }
                            break;
                        }
                    }
                }
            }else{
                graded.setSpecialTotalNum(0);
                graded.setSpecialRectifiedNum(0);
                graded.setSpecialUnrectifiedNum(0);
                graded.setSpecialRectificationScore(100-ruleCList.get(0).getRuleScore());
            }

            graded.setTotalScore(graded.getProblemDiscoveryScore()+graded.getSpecialRectificationScore());

            //定时计算企业分级情况
            for(CompanyGradedRules rule : ruleAList){
                 if(graded.getTotalScore()>=rule.getRuleScore()){
                    graded.setRatingLevel(rule.getMinReformPercent());
                    break;
                }
            }

            CompanyGraded companyGraded = iCompanyGradedService.queryByCompanyId(vo.getId());
            if(null!=companyGraded){
                companyGraded.setIsHistroy("1");
                if(companyGraded.getRatingLevel()==graded.getRatingLevel()){
                    Duration du = Duration.between(LocalDateTime.ofInstant(companyGraded.getCreateTime().toInstant(), ZoneId.systemDefault()),LocalDateTime.now());
                    String timeStr = companyGraded.getLastedTime();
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
                companyGradedMapper.updateById(companyGraded);
            }else {
                graded.setCreateTime(new Date());
                graded.setLastedTime("0天0小时");
            }
            graded.setIsHistroy("0");
            iCompanyGradedService.save(graded);
        }
    }
}
