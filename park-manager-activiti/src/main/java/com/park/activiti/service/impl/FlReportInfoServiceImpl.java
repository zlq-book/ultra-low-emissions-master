package com.park.activiti.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.bo.FlReportInfoBo;
import com.park.activiti.domain.dto.PointInfo;
import com.park.activiti.domain.dto.ProblemStat;
import com.park.activiti.domain.dto.ProblemStatBasic;
import com.park.activiti.domain.vo.FlReportInfoVo;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.activiti.service.IFlReportInfoService;
import com.park.common.constant.SysConfigConstants;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.utils.StringUtils;
import com.park.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

/**
 * 问题上报Service业务层处理
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Service
public class FlReportInfoServiceImpl extends ServicePlusImpl<FlReportInfoMapper, FlReportInfo, FlReportInfoVo> implements IFlReportInfoService {

    @Autowired
    private ISysConfigService configService;

    @Override
    public FlReportInfoVo queryById(Long id){
        return getVoById(id);
    }

    @Override
    public TableDataInfo<FlReportInfoVo> queryPageList(FlReportInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FlReportInfo> lqw = buildQueryWrapper(bo);
        Page<FlReportInfoVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<FlReportInfoVo> queryList(FlReportInfoBo bo) {
        LambdaQueryWrapper<FlReportInfo> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<FlReportInfo> buildQueryWrapper(FlReportInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<FlReportInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getProblemPlace()), FlReportInfo::getProblemPlace, bo.getProblemPlace());
        lqw.eq(bo.getProblemType() != null, FlReportInfo::getProblemType, bo.getProblemType());
        lqw.eq(StringUtils.isNotBlank(bo.getProblemDescribe()), FlReportInfo::getProblemDescribe, bo.getProblemDescribe());
        lqw.eq(StringUtils.isNotBlank(bo.getImage()), FlReportInfo::getImage, bo.getImage());
        lqw.eq(bo.getReportId() != null, FlReportInfo::getReportId, bo.getReportId());
        lqw.eq(bo.getReportTime() != null, FlReportInfo::getReportTime, bo.getReportTime());
        lqw.eq(bo.getAffirmTime() != null, FlReportInfo::getAffirmTime, bo.getAffirmTime());
        lqw.eq(bo.getFilingTime() != null, FlReportInfo::getFilingTime, bo.getFilingTime());
        lqw.eq(bo.getState() != null, FlReportInfo::getState, bo.getState());
        lqw.eq(bo.getTableType() != null, FlReportInfo::getTableType, bo.getTableType());
        lqw.eq(bo.getTableId() != null, FlReportInfo::getTableId, bo.getTableId());
        lqw.eq(bo.getProblemSource() != null, FlReportInfo::getProblemSource, bo.getProblemSource());
        lqw.eq(StringUtils.isNotBlank(bo.getPointSerialNumber()), FlReportInfo::getPointSerialNumber, bo.getPointSerialNumber());
        lqw.like(StringUtils.isNotBlank(bo.getPointName()), FlReportInfo::getPointName, bo.getPointName());
        lqw.eq(StringUtils.isNotBlank(bo.getPointPlace()), FlReportInfo::getPointPlace, bo.getPointPlace());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowId()), FlReportInfo::getFlowId, bo.getFlowId());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowInstanceId()), FlReportInfo::getFlowInstanceId, bo.getFlowInstanceId());
        lqw.eq(bo.getPointLongitude() != null, FlReportInfo::getPointLongitude, bo.getPointLongitude());
        lqw.eq(bo.getPointLatitude() != null, FlReportInfo::getPointLatitude, bo.getPointLatitude());
        lqw.eq(bo.getPointLongitudeEnd() != null, FlReportInfo::getPointLongitudeEnd, bo.getPointLongitudeEnd());
        lqw.eq(bo.getPointLatitudeEnd() != null, FlReportInfo::getPointLatitudeEnd, bo.getPointLatitudeEnd());
        return lqw;
    }

    @Override
    public Boolean insertByBo(FlReportInfoBo bo) {
        FlReportInfo add = BeanUtil.toBean(bo, FlReportInfo.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(FlReportInfoBo bo) {
        FlReportInfo update = BeanUtil.toBean(bo, FlReportInfo.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(FlReportInfo entity){
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }



    /**
     * 问题上报月份统计数据
     * @param date   月份时间
     * @return
     */
    public ProblemStat stat(Date date){

        Integer value = Integer.valueOf(configService.selectConfigByKey(SysConfigConstants.PROBLEM_REPORT_COUNT));

        ProblemStat  problemStat = new ProblemStat();


        ProblemStatBasic stat = stat(date,0, value);

        problemStat.setTotal(stat.getHappenCount());
        problemStat.setFrequentCount(stat.getFrequentCount());
        problemStat.setAffirmCount(stat.getAffirmCount()+stat.getIgnoreSize());//确认问题数量加上忽略数量
        problemStat.setProcessCount(stat.getAffirmCount()+stat.getIgnoreSize());//确认问题数量和处置问题数量一致
        problemStat.setWaitProcessSize(stat.getWaitProcessSize());
        problemStat.setIgnoreSize(stat.getIgnoreSize());
        problemStat.setFinishCount(stat.getFinishCount()+stat.getIgnoreSize());
        problemStat.setAvgHour(stat.getAvgHour());
        problemStat.setPointInfos(stat.getPointInfos());


        ProblemStatBasic lastStat = stat(date,-1, value);
        problemStat.setLastMonthAvgHour(lastStat.getAvgHour());
        problemStat.setLastTotal(lastStat.getHappenCount());
        problemStat.setLastAffirmCount(lastStat.getAffirmCount()+lastStat.getIgnoreSize());//确认问题数量加上忽略数量
        problemStat.setLastProcessCount(lastStat.getAffirmCount()+lastStat.getIgnoreSize());//确认问题数量和处置问题数量一致
        problemStat.setLastWaitProcessSize(lastStat.getWaitProcessSize());
        problemStat.setLastIgnoreSize(lastStat.getIgnoreSize());
        problemStat.setLastFinishCount(lastStat.getFinishCount()+stat.getIgnoreSize());


        return problemStat;
    }


    /**
     * 查询指定月份加x数量月份数据
     * @param date              日期
     * @param addMonth          加x月份
     * @return
     */
    private  List<Date> monthStartAndEnd(Date date, Integer addMonth){
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int month = calendar.get(Calendar.MONTH) + addMonth;
        if(month<0){

            calendar.set(Calendar.YEAR,calendar.get(Calendar.YEAR)-1);
            calendar.set(Calendar.MONTH,11);

        }else{
            calendar.set(Calendar.MONTH,month);
        }

        calendar.set(Calendar.DAY_OF_MONTH,1);
        calendar.set(Calendar.HOUR_OF_DAY,0);
        calendar.set(Calendar.MINUTE,0);
        calendar.set(Calendar.SECOND,0);
        Date startTime = calendar.getTime();

        calendar.set(Calendar.DAY_OF_MONTH,calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        calendar.set(Calendar.HOUR_OF_DAY,23);
        calendar.set(Calendar.MINUTE,59);
        calendar.set(Calendar.SECOND,59);
        Date endTime = calendar.getTime();

        return Arrays.asList(startTime,endTime);
    }


    /**
     * 生成基础统计数据
     * @param date             月份
     * @param addMonth         添加的月份
     * @param value            频报点位值
     * @return
     */
    private ProblemStatBasic stat(Date date, Integer addMonth, Integer value){

        List<Date> dates = monthStartAndEnd(date, addMonth);

        //发现问题
        List<FlReportInfo> flReportInfos = this.list(Wrappers.<FlReportInfo>query().lambda()
            .between(FlReportInfo::getReportTime, dates.get(0), dates.get(1))
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        //确认问题
        long affirmCount= this.count(Wrappers.<FlReportInfo>query().lambda()
            .between(FlReportInfo::getAffirmTime, dates.get(0), dates.get(1))
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        //完成问题
        List<FlReportInfo> finishList = this.list(Wrappers.<FlReportInfo>query().lambda()
            .eq(FlReportInfo::getState, 3L)
            .between(FlReportInfo::getFilingTime, dates.get(0), dates.get(1))
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        //忽略问题
        List<FlReportInfo> ignoreList = this.list(Wrappers.<FlReportInfo>query().lambda()
            .eq(FlReportInfo::getState, 1L)
            .between(FlReportInfo::getFilingTime, dates.get(0), dates.get(1))
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));
        long ignoreSize=ignoreList.size();

        Integer frequentCount = 0;
        Integer waitProcessSize =0;
        int finishCount = finishList.size();
        //总处置时间分钟
        int totalMint= 0;
        Map<String,List<FlReportInfo>> categoryMap = new HashMap<>();
        for (FlReportInfo flReportInfo:flReportInfos) {

            Integer state = flReportInfo.getState().intValue();

            String pointKey = flReportInfo.getPointSerialNumber()+":"+flReportInfo.getPointMark();
            List<FlReportInfo> list = categoryMap.computeIfAbsent(pointKey, k -> new ArrayList<>());
            list.add(flReportInfo);

            if(state==0){
                waitProcessSize++;
            }

        }

        for (FlReportInfo flReportInfo:finishList) {
            long mint = DateUtil.between(flReportInfo.getReportTime(), flReportInfo.getFilingTime(), DateUnit.MINUTE);
            totalMint+=(int)(mint);
        }
        for (FlReportInfo flReportInfo:ignoreList) {
            long mint = DateUtil.between(flReportInfo.getReportTime(), flReportInfo.getFilingTime(), DateUnit.MINUTE);
            totalMint+=(int)(mint);
        }

        //计算平均处理时间
        BigDecimal div = new BigDecimal("0");
        if((finishCount+ignoreSize)!=0){
            div=NumberUtil.div(new BigDecimal(totalMint+""), new BigDecimal((finishCount+ignoreSize)+""));
        }
        BigDecimal hour = NumberUtil.div(div, new BigDecimal("60"), 2);


        Map<String,List<FlReportInfo>> filterMap = new HashMap<>();
        for (String key:categoryMap.keySet()) {

            List<FlReportInfo> list = categoryMap.get(key);
            if(list.size()<=value){
                continue;
            }
            frequentCount++;

            //根据点位进行分类
            for (FlReportInfo  flReportInfo : list) {
                List<FlReportInfo> newList = filterMap.computeIfAbsent(key, k -> new ArrayList<>());
                newList.add(flReportInfo);
            }

        }

        //点位信息集合
        List<PointInfo> pointInfos = new ArrayList<>();
        for (String key:filterMap.keySet()) {

            List<FlReportInfo> list = filterMap.get(key);
            FlReportInfo flReportInfo = list.get(0);

            PointInfo pointInfo = new PointInfo();
            pointInfo.setSerialNumber(flReportInfo.getPointSerialNumber());
            pointInfo.setPlace(flReportInfo.getPointPlace());
            pointInfo.setType(flReportInfo.getPointMark());
            pointInfo.setSize(list.size()+"");
            pointInfos.add(pointInfo);

        }
        pointInfos.sort(Comparator.comparing(PointInfo::getSize).reversed());

        if(pointInfos.size()>10){
            pointInfos=pointInfos.subList(0,10);
        }


        ProblemStatBasic problemStatBasic = new ProblemStatBasic();
        problemStatBasic.setHappenCount(flReportInfos.size());
        problemStatBasic.setFrequentCount(frequentCount);
        problemStatBasic.setAffirmCount((int)affirmCount);
        problemStatBasic.setWaitProcessSize(waitProcessSize);
        problemStatBasic.setIgnoreSize((int)ignoreSize);
        problemStatBasic.setFinishCount(finishCount);
        problemStatBasic.setPointInfos(pointInfos);
        problemStatBasic.setAvgHour(hour);



        return problemStatBasic;
    }

}
