package com.park.biz.service.valve.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.ValveDataListBo;
import com.park.biz.domain.entity.valve.DrainValve;
import com.park.biz.mapper.DrainValveMapper;
import com.park.biz.service.valve.IDrainValveService;
import com.park.biz.third.Upstream.req.AssociatedDeviceDto;
import com.park.biz.third.Upstream.req.ValveMonitorInfoDto;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 智慧排水-阀门设备-阀门变换历史数据service业务层处理
 *
 * @author yz
 * @date 2022-01-05
 */
@Service
@RequiredArgsConstructor
public class DrainValveServiceImpl  extends ServicePlusImpl<DrainValveMapper, DrainValve, DrainValve>
    implements IDrainValveService {
    @Override
    public TableDataInfo<DrainValve> deviceReportRecord(ValveDataListBo bo, PageQuery pageQuery) {
        QueryWrapper<DrainValve> wrapper = new QueryWrapper<>();
        if(bo.getStatsDateType().equals(2)){
            wrapper.eq("device_id",bo.getDeviceId())
                .between("create_time",bo.getSearchStartTime(),bo.getSearchEndTime());
        }else{
            wrapper.eq("device_id",bo.getDeviceId())
                .eq("switcher",bo.getStatsDateType())
                .between("create_time",bo.getSearchStartTime(),bo.getSearchEndTime());
        }
        Page<DrainValve> result = pageVo(pageQuery.build(), wrapper);
        return TableDataInfo.build(result);
    }

    @Override
    public List<ValveMonitorInfoDto> getValveOperationLog() {
        return baseMapper.getValveOperationLog();
    }

    @Override
    public List<AssociatedDeviceDto> getValverelationInfo() {
        return baseMapper.getValverelationInfo();
    }
}
