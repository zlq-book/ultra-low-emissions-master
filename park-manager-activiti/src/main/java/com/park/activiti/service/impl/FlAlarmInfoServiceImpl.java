package com.park.activiti.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.bo.FlAlarmInfoBo;
import com.park.activiti.domain.dto.AlarmStat;
import com.park.activiti.domain.dto.AlarmStatBasic;
import com.park.activiti.domain.dto.AlarmStatChart;
import com.park.activiti.domain.dto.PointInfo;
import com.park.activiti.domain.vo.ActivitiNameType;
import com.park.activiti.domain.vo.ActivitiNameValue;
import com.park.activiti.domain.vo.FlAlarmInfoVo;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.service.IFlAlarmInfoService;
import com.park.common.constant.SysConfigConstants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.eventCenter.FlAlarmInfoOrReportInfoState;
import com.park.common.utils.StringUtils;
import com.park.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

/**
 * 告警信息Service业务层处理
 *
 * @author ruoyi
 * @date 2022-01-18
 */
@Service
public class FlAlarmInfoServiceImpl extends ServicePlusImpl<FlAlarmInfoMapper, FlAlarmInfo, FlAlarmInfoVo> implements IFlAlarmInfoService {

    @Autowired
    private ISysConfigService configService;

    @Override
    public FlAlarmInfoVo queryById(Long id){
        return getVoById(id);
    }

    @Override
    public TableDataInfo<FlAlarmInfoVo> queryPageList(FlAlarmInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FlAlarmInfo> lqw = buildQueryWrapper(bo);
        lqw.ge(bo.getSearchStartTime()!=null, FlAlarmInfo::getReportTime,bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime()!=null,FlAlarmInfo::getReportTime,bo.getSearchEndTime());
        Page<FlAlarmInfoVo> result = pageVo(pageQuery.build(), lqw);

        for (FlAlarmInfoVo record:result.getRecords()) {
            record.setDeviceTypeStr(record.getPointMark());
            record.setHandleStr(FlAlarmInfoOrReportInfoState.getByCode(record.getState().intValue()).getDesc());
        }


        return TableDataInfo.build(result);
    }

    @Override
    public List<FlAlarmInfoVo> queryList(FlAlarmInfoBo bo) {
        LambdaQueryWrapper<FlAlarmInfo> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<FlAlarmInfo> buildQueryWrapper(FlAlarmInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<FlAlarmInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getAlarmContent()), FlAlarmInfo::getAlarmContent, bo.getAlarmContent());
        lqw.eq(bo.getDeviceId() != null, FlAlarmInfo::getDeviceId, bo.getDeviceId());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), FlAlarmInfo::getDeviceName, bo.getDeviceName());
        lqw.eq(StringUtils.isNotBlank(bo.getSerialNumber()), FlAlarmInfo::getSerialNumber, bo.getSerialNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getDevicePlace()), FlAlarmInfo::getDevicePlace, bo.getDevicePlace());
        lqw.eq(StringUtils.isNotBlank(bo.getSensor()), FlAlarmInfo::getSensor, bo.getSensor());
        lqw.eq(StringUtils.isNotBlank(bo.getAlarmData()), FlAlarmInfo::getAlarmData, bo.getAlarmData());
        lqw.eq(bo.getAlarmSize() != null, FlAlarmInfo::getAlarmSize, bo.getAlarmSize());
        lqw.eq(bo.getReportTime() != null, FlAlarmInfo::getReportTime, bo.getReportTime());
        lqw.eq(bo.getAffirmTime() != null, FlAlarmInfo::getAffirmTime, bo.getAffirmTime());
        lqw.eq(bo.getFilingTime() != null, FlAlarmInfo::getFilingTime, bo.getFilingTime());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowInstanceId()), FlAlarmInfo::getFlowInstanceId, bo.getFlowInstanceId());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowId()), FlAlarmInfo::getFlowId, bo.getFlowId());
        lqw.eq(bo.getState() != null, FlAlarmInfo::getState, bo.getState());
        lqw.eq(StringUtils.isNotBlank(bo.getPointSerialNumber()), FlAlarmInfo::getPointSerialNumber, bo.getPointSerialNumber());
        lqw.like(StringUtils.isNotBlank(bo.getPointName()), FlAlarmInfo::getPointName, bo.getPointName());
        lqw.eq(StringUtils.isNotBlank(bo.getPointPlace()), FlAlarmInfo::getPointPlace, bo.getPointPlace());
        lqw.eq(bo.getPointLongitude() != null, FlAlarmInfo::getPointLongitude, bo.getPointLongitude());
        lqw.eq(bo.getPointLatitude() != null, FlAlarmInfo::getPointLatitude, bo.getPointLatitude());
        lqw.eq(bo.getPointLongitudeEnd() != null, FlAlarmInfo::getPointLongitudeEnd, bo.getPointLongitudeEnd());
        lqw.eq(bo.getPointLatitudeEnd() != null, FlAlarmInfo::getPointLatitudeEnd, bo.getPointLatitudeEnd());
        return lqw;
    }

    @Override
    public Boolean insertByBo(FlAlarmInfoBo bo) {
        FlAlarmInfo add = BeanUtil.toBean(bo, FlAlarmInfo.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(FlAlarmInfoBo bo) {
        FlAlarmInfo update = BeanUtil.toBean(bo, FlAlarmInfo.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(FlAlarmInfo entity){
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
     * 设备告警月份统计数据
     * @param date   月份时间
     * @return
     */
    public  AlarmStat stat(Date date){


        Integer value = Integer.valueOf(configService.selectConfigByKey(SysConfigConstants.ALARM_COUNT));

        AlarmStat alarmStat = new AlarmStat();

        AlarmStatBasic stat = stat(date,0, value);

        alarmStat.setTotal(stat.getHappenCount());
        alarmStat.setFrequentCount(stat.getFrequentCount());
        alarmStat.setAffirmCount(stat.getAffirmCount()+stat.getIgnoreSize());//确认问题数量加上忽略数量
        alarmStat.setFinishCount(stat.getFinishCount()+stat.getIgnoreSize());
        alarmStat.setAvgHour(stat.getAvgHour());

        Map<String, Integer> sensorSizeMap = stat.getSensorSizeMap();

        List<AlarmStatChart>  alarmStatCharts = new ArrayList<>();
        for (String key:sensorSizeMap.keySet()) {

            AlarmStatChart alarmStatChart = new AlarmStatChart();
            alarmStatChart.setName(key);
            alarmStatChart.setValue(sensorSizeMap.get(key));
            alarmStatChart.setLastValue(0);
            alarmStatCharts.add(alarmStatChart);

        }
        alarmStat.setAlarmStatChart(alarmStatCharts);
        alarmStat.setPointInfos(stat.getPointInfos());


        //上月数据
        AlarmStatBasic lastStat = stat(date,-1, value);
        alarmStat.setLastMonthAvgHour(stat.getAvgHour());

        Map<String, Integer> lastSensorSizeMap = lastStat.getSensorSizeMap();
        //设置图标上月数据
        for (String key:lastSensorSizeMap.keySet()) {

            Integer integer = lastSensorSizeMap.get(key);

            Boolean isAdd=false;
            for (AlarmStatChart  alarmStatChart:alarmStatCharts) {
                if(alarmStatChart.getName().equals(key)){
                    alarmStatChart.setLastValue(integer);
                }
                isAdd=true;
            }

            if(!isAdd){
                AlarmStatChart alarmStatChart = new AlarmStatChart();
                alarmStatChart.setName(key);
                alarmStatChart.setValue(0);
                alarmStatChart.setLastValue(integer);
                alarmStatCharts.add(alarmStatChart);
            }
        }




        return alarmStat;
    }


    /**
     * 获取指定月份开始时间和结束时间
     * @param date              日期
     * @param addMonth          加x月份
     * @return
     */
    private  List<Date> monthStartAndEnd(Date date,Integer addMonth){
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


        //查询数据
//        List<FlAlarmInfo> flAlarmInfos = this.list(Wrappers.<FlAlarmInfo>query().lambda()
//            .between(FlAlarmInfo::getReportTime, startTime, endTime)
//            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        return Arrays.asList(startTime,endTime);
    }


    /**
     * 生成基础统计数据
     * @param date
     * @param addMonth
     * @param value
     * @return
     */
    private AlarmStatBasic stat(Date date,Integer addMonth, Integer value){

        List<Date> dates = monthStartAndEnd(date, addMonth);
        //发生告警
        List<FlAlarmInfo> flAlarmInfos = this.list(Wrappers.<FlAlarmInfo>query().lambda()
            .between(FlAlarmInfo::getReportTime, dates.get(0), dates.get(1))
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        //确认告警
        long affirmCount = this.count(Wrappers.<FlAlarmInfo>query().lambda()
            .between(FlAlarmInfo::getAffirmTime, dates.get(0), dates.get(1))
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));


        //忽略告警
        List<FlAlarmInfo> ignoreList = this.list(Wrappers.<FlAlarmInfo>query().lambda()
            .eq(FlAlarmInfo::getState, 1L)
            .between(FlAlarmInfo::getReportTime, dates.get(0), dates.get(1))
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));
        int ignoreSize=ignoreList.size();

        //完成告警
        List<FlAlarmInfo> finishList = this.list(Wrappers.<FlAlarmInfo>query().lambda()
            .eq(FlAlarmInfo::getState,3L)
            .between(FlAlarmInfo::getFilingTime, dates.get(0), dates.get(1))
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        Integer frequentCount = 0;
        Integer finishCount = finishList.size();
        //总处置时间分钟
        int totalMint= 0;
        Map<String,List<FlAlarmInfo>> categoryMap = new HashMap<>();
        Map<String,Integer> sensorSizeMap = new HashMap<>();
        for (FlAlarmInfo flAlarmInfo:flAlarmInfos) {

            String pointKey = flAlarmInfo.getPointSerialNumber()+":"+flAlarmInfo.getPointMark();
            List<FlAlarmInfo> list = categoryMap.computeIfAbsent(pointKey, k -> new ArrayList<>());

            list.add(flAlarmInfo);

            String sensor = flAlarmInfo.getSensor();
            Integer integer = sensorSizeMap.get(sensor);
            if(integer==null){
                integer=0;
            }
            integer++;
            sensorSizeMap.put(sensor,integer);

        }

        for (FlAlarmInfo flAlarmInfo:finishList) {
            long mint = DateUtil.between(flAlarmInfo.getReportTime(), flAlarmInfo.getFilingTime(), DateUnit.MINUTE);
            totalMint+=(int)(mint);
        }
        for (FlAlarmInfo flAlarmInfo:ignoreList) {
            long mint = DateUtil.between(flAlarmInfo.getReportTime(), flAlarmInfo.getFilingTime(), DateUnit.MINUTE);
            totalMint+=(int)(mint);
        }

        //计算平均处理时间
        BigDecimal div = new BigDecimal("0");
        if((finishCount+ignoreSize)!=0){
            div=NumberUtil.div(new BigDecimal(totalMint+""), new BigDecimal((finishCount+ignoreSize)+""));
        }
        BigDecimal hour = NumberUtil.div(div, new BigDecimal("60"), 2);


        Map<String,List<FlAlarmInfo>> filterMap = new HashMap<>();
        for (String key:categoryMap.keySet()) {

            List<FlAlarmInfo> list = categoryMap.get(key);
            if(list.size()<=value){
                continue;
            }
            frequentCount++;

            //根据点位进行分类
            for (FlAlarmInfo  flAlarmInfo:list) {
                List<FlAlarmInfo> newList = filterMap.computeIfAbsent(key, k -> new ArrayList<>());
                newList.add(flAlarmInfo);
            }

        }

        //点位信息集合
        List<PointInfo> pointInfos = new ArrayList<>();
        for (String key:filterMap.keySet()) {

            List<FlAlarmInfo> list = filterMap.get(key);
            FlAlarmInfo flAlarmInfo = list.get(0);

            PointInfo pointInfo = new PointInfo();
            pointInfo.setSerialNumber(flAlarmInfo.getSerialNumber());
            pointInfo.setPlace(flAlarmInfo.getPointPlace());
            pointInfo.setType(flAlarmInfo.getPointMark());
            pointInfo.setSize(list.size()+"");
            pointInfos.add(pointInfo);

        }
        pointInfos.sort(Comparator.comparing(PointInfo::getSize).reversed());
        if(pointInfos.size()>10){
            pointInfos=pointInfos.subList(0,10);
        }


        AlarmStatBasic alarmReportStatBasic = new AlarmStatBasic();
        alarmReportStatBasic.setHappenCount(flAlarmInfos.size());
        alarmReportStatBasic.setAffirmCount((int)affirmCount);
        alarmReportStatBasic.setFrequentCount(frequentCount);
        alarmReportStatBasic.setFinishCount(finishCount);
        alarmReportStatBasic.setIgnoreSize((int)ignoreSize);
        alarmReportStatBasic.setPointInfos(pointInfos);
        alarmReportStatBasic.setSensorSizeMap(sensorSizeMap);
        alarmReportStatBasic.setAvgHour(hour);



        return alarmReportStatBasic;
    }


    /**
     * 告警类别统计
     * @param type  1:7天，2:30天，3:90天
     * @return
     */
     public AjaxResult<List<ActivitiNameType>> alarmStat(Integer type){

         Calendar instance = Calendar.getInstance();
         Date start;
         instance.set(Calendar.MILLISECOND,999);
         Date end=instance.getTime();

         int size;
         //设置开始时间为当天0点0分0秒
         instance.set(Calendar.HOUR_OF_DAY,0);
         instance.set(Calendar.MINUTE,0);
         instance.set(Calendar.SECOND,0);
         instance.set(Calendar.MILLISECOND,0);
         //根据类型设置开始时间
         if(type==1){
             instance.add(Calendar.DAY_OF_YEAR,-6);
             start=instance.getTime();
             size=7;
         }else if(type==2){
             instance.add(Calendar.DAY_OF_YEAR,-29);
             start=instance.getTime();
             size=30;
         }else{
             instance.add(Calendar.DAY_OF_YEAR,-89);
             start=instance.getTime();
             size=90;
         }

         LambdaQueryWrapper<FlAlarmInfo> lqw = Wrappers.lambdaQuery();

         /**
          * (reportTime >= start AND reportTime <= end) OR
          * (reportTime <= start AND lastReportTime >= end) OR
          * (endTime >= start AND endTime <= end)
          */
         lqw.or(queryWrapper->
                queryWrapper.ge(FlAlarmInfo::getReportTime,start)
                            .le(FlAlarmInfo::getReportTime,end))
             .or(queryWrapper->
                 queryWrapper.le(FlAlarmInfo::getReportTime,start)
                     .ge(FlAlarmInfo::getLastReportTime,end))
             .or(queryWrapper->
                 queryWrapper.ge(FlAlarmInfo::getLastReportTime,start)
                     .le(FlAlarmInfo::getLastReportTime,end));

         //查询和统计时间有交集的流程数据
         List<FlAlarmInfo> flAlarmInfos = this.baseMapper.selectList(lqw);

         instance.setTime(end);

         List<ActivitiNameValue> gwgjList = new ArrayList<>();
         List<ActivitiNameValue> pkgjList = new ArrayList<>();
         List<ActivitiNameValue> hdgjList = new ArrayList<>();

         String  fomart = "MM.dd";

         //按统计天数遍历
         for (int i=0;i<size;i++){

             if(i!=0){
                 instance.add(Calendar.DAY_OF_YEAR,-1);
             }

             instance.set(Calendar.HOUR_OF_DAY,0);
             instance.set(Calendar.MINUTE,0);
             instance.set(Calendar.SECOND,0);
             Date day_start=instance.getTime();

             instance.set(Calendar.HOUR_OF_DAY,23);
             instance.set(Calendar.MINUTE,59);
             instance.set(Calendar.SECOND,59);
             Date day_end=instance.getTime();

             String format = DateUtil.format(day_start, fomart);

             Integer gwgjSize=0;
             Integer pkgjSize=0;
             Integer hdgjSize=0;
             for (FlAlarmInfo flAlarmInfo:flAlarmInfos) {

                 //和这天有交集
                 if(dateIntersection(flAlarmInfo,day_start,day_end)){

                     //官网
                     if(PointTypeEnum.YSGW_MONITOR.getCode().equals(flAlarmInfo.getPointType()) ||
                         PointTypeEnum.WSGW_MONITOR.getCode().equals(flAlarmInfo.getPointType())){
                         gwgjSize++;
                     }

                     //排口
                     if(PointTypeEnum.YPK_SYSTEM.getCode().equals(flAlarmInfo.getPointType())){
                         pkgjSize++;
                     }

                     //河道
                     if(PointTypeEnum.HDSZ_MONITOR.getCode().equals(flAlarmInfo.getPointType()) ){
                         hdgjSize++;
                     }

                 }
             }


             gwgjList.add(new ActivitiNameValue(format,new BigDecimal(gwgjSize)));
             pkgjList.add(new ActivitiNameValue(format,new BigDecimal(pkgjSize)));
             hdgjList.add(new ActivitiNameValue(format,new BigDecimal(hdgjSize)));

         }

         List<ActivitiNameType> result = new ArrayList<>();

         ActivitiNameType gwName = new ActivitiNameType();
         gwName.setName("官网告警");
         gwName.setData(gwgjList);

         ActivitiNameType pkName = new ActivitiNameType();
         pkName.setName("排口告警");
         pkName.setData(pkgjList);

         ActivitiNameType hdName = new ActivitiNameType();
         hdName.setName("河道告警");
         hdName.setData(hdgjList);
         result.add(gwName);
         result.add(pkName);
         result.add(hdName);

         return AjaxResult.success(result);

     }


    /**
     * 和设备告警开始时间结束时间取交集
     * @param flAlarmInfo
     * @param start
     * @param end
     * @return
     */
     private boolean dateIntersection(FlAlarmInfo flAlarmInfo,Date start,Date end){

         /**
          * (reportTime >= start AND reportTime <= end) OR
          * (reportTime <= start AND lastReportTime >= end) OR
          * (endTime >= start AND endTime <= end)
          */
         long aStart = flAlarmInfo.getReportTime().getTime()/1000;
         long aEnd = flAlarmInfo.getLastReportTime().getTime()/1000;
         long bStart = start.getTime()/1000;
         long bEnd = end.getTime()/1000;
         if( (aStart >= bStart  &&  aStart <= bEnd) ||
             (aStart <= bStart  &&  aEnd >= bEnd) ||
             (aEnd >= bStart && aEnd <= bEnd) ){
                return  true;
         }

         return false;
     }

//    /**
//     * 添加设备告警记录次数
//     * @param alarmId   告警信息id
//     * @param add       添加次数
//     */
//    public void addAlarmSize(Integer alarmId,Integer add){
//
//        FlAlarmInfo flAlarmInfo = this.baseMapper.selectById(alarmId);
//        Long size=flAlarmInfo.getAlarmSize()+add;
//        flAlarmInfo.setAlarmSize(size);
//        this.baseMapper.updateById(flAlarmInfo);
//
////        List<FlAlarmUserHandle> alarmUserHandles = flAlarmUserHandleMapper.selectList(Wrappers.<FlAlarmUserHandle>query().lambda()
////            .eq(FlAlarmUserHandle::getAlarmId, alarmId)
////            .eq(FlAlarmUserHandle::getDelFlag, DelFlagEnum.OK.getCode()));
////        for (FlAlarmUserHandle  flAlarmUserHandle:alarmUserHandles) {
////            flAlarmUserHandle.setAlarmSize(size);
////            flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
////        }
//
//
//    }

}
