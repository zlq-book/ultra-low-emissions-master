package com.park.biz.service.drain.impl;

import cn.hutool.core.collection.ListUtil;
import com.park.biz.domain.bo.drain.DeviceTotalFlowDataBo;
import com.park.biz.domain.entity.drain.DeviceFlowStatistics;
import com.park.biz.domain.vo.drain.DeviceFlowStatisticsChartVo;
import com.park.biz.domain.vo.drain.DeviceFlowStatisticsVo;
import com.park.biz.mapper.DeviceFlowStatisticsMapper;
import com.park.biz.service.drain.IDeviceFlowStatisticsService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author whl
 * @date 2024-12-05
 */

@Service
@RequiredArgsConstructor
public class DeviceFlowStatisticsServiceImpl extends ServicePlusImpl<DeviceFlowStatisticsMapper, DeviceFlowStatistics, DeviceFlowStatistics>
    implements IDeviceFlowStatisticsService {
    /**
     * 流量统计分页
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<DeviceFlowStatisticsVo> queryPageList(DeviceTotalFlowDataBo bo, PageQuery pageQuery) {
        //获取最新数据月份
        String recordMonth = bo.getRecordMonth();
        if (StringUtils.isBlank(recordMonth)) {
            // 获取当前日期
            LocalDate currentDate = LocalDate.now();
            // 定义格式化器
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
            // 格式化日期为字符串
            recordMonth = currentDate.format(formatter);
        }
        List<DeviceFlowStatisticsVo> flowStatisticsVoList = baseMapper.selectMonthlyFlowStatistics(recordMonth,bo.getCompanyId());
        List<DeviceFlowStatisticsVo> list = ListUtil.sub(flowStatisticsVoList,
            (pageQuery.getPageNum() - 1) * pageQuery.getPageSize(),
            pageQuery.getPageNum() * pageQuery.getPageSize());
        return TableDataInfo.build(list, Long.valueOf(flowStatisticsVoList.size()));
    }

    @Override
    public TableDataInfo<DeviceFlowStatisticsVo> selectFlowStatisticsByDeviceAndTimeRange(DeviceTotalFlowDataBo bo, PageQuery pageQuery) {
        //获取最新数据月份
        String startRecordMonth = bo.getStartRecordMonth();
        String endRecordMonth = bo.getEndRecordMonth();
        if (StringUtils.isBlank(startRecordMonth) && StringUtils.isBlank(endRecordMonth)) {
            // 获取当前日期
            LocalDate currentDate = LocalDate.now();
            // 定义格式化器
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
            // 格式化日期为字符串
            endRecordMonth = currentDate.format(formatter);
            // 设置开始月份为当前时间前10个月
            LocalDate tenMonthsAgo = currentDate.minusMonths(10);
            startRecordMonth = tenMonthsAgo.format(formatter);
        }
        List<DeviceFlowStatisticsVo> flowStatisticsVoList = baseMapper.selectFlowStatisticsByDeviceAndTimeRange(bo.getDeviceId(),startRecordMonth,endRecordMonth);
        List<DeviceFlowStatisticsVo> list = ListUtil.sub(flowStatisticsVoList,
            (pageQuery.getPageNum() - 1) * pageQuery.getPageSize(),
            pageQuery.getPageNum() * pageQuery.getPageSize());
        return TableDataInfo.build(list, Long.valueOf(flowStatisticsVoList.size()));
    }

    @Override
    public DeviceFlowStatisticsChartVo selectFlowStatisticsByDeviceAndTimeRangeChart(DeviceTotalFlowDataBo bo, PageQuery pageQuery) {
        //获取最新数据月份
        String startRecordMonth = bo.getStartRecordMonth();
        String endRecordMonth = bo.getEndRecordMonth();
        if (StringUtils.isBlank(startRecordMonth) && StringUtils.isBlank(endRecordMonth)) {
            // 获取当前日期
            LocalDate currentDate = LocalDate.now();
            // 定义格式化器
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
            // 格式化日期为字符串
            endRecordMonth = currentDate.format(formatter);
            // 设置开始月份为当前时间前10个月
            LocalDate tenMonthsAgo = currentDate.minusMonths(10);
            startRecordMonth = tenMonthsAgo.format(formatter);
        }
        List<DeviceFlowStatisticsVo> flowStatisticsVoList = baseMapper.selectFlowStatisticsByDeviceAndTimeRange(bo.getDeviceId(),startRecordMonth,endRecordMonth);
        DeviceFlowStatisticsChartVo chartVo = new DeviceFlowStatisticsChartVo();
        ArrayList<BigDecimal> totalRate = new ArrayList<>();
        ArrayList<String> recordMonth = new ArrayList<>();
        new ArrayList<>();
        if (!flowStatisticsVoList.isEmpty()){
            flowStatisticsVoList.forEach(flow ->{
                if (flow.getTotalRate() != null){
                    totalRate.add(flow.getTotalRate());
                }
                if (flow.getRecordMonth() != null){
                    recordMonth.add(flow.getRecordMonth());
                }
            });
        }
        chartVo.setTotalRate(totalRate);
        chartVo.setRecordMonth(recordMonth);
        return chartVo;
    }
}
