package com.park.biz.service.valve;

import com.park.biz.domain.bo.drain.SensorDataListBo;
import com.park.biz.domain.bo.drain.ValveDataListBo;
import com.park.biz.domain.entity.valve.DrainValve;
import com.park.biz.domain.vo.drain.SensorDataVo;
import com.park.biz.domain.vo.drain.ValveDataVo;
import com.park.biz.third.Upstream.req.AssociatedDeviceDto;
import com.park.biz.third.Upstream.req.ValveMonitorInfoDto;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 智慧排水-阀门设备-阀门变换历史数据service
 *
 * @author whl
 * @date 2023-09-18
 */
public interface IDrainValveService  extends IServicePlus<DrainValve,DrainValve> {
    /**
     * 设备上报记录
     * @param bo
     * @return
     */
    TableDataInfo<DrainValve> deviceReportRecord(ValveDataListBo bo, PageQuery pageQuery);


    //阀门监控信息
    List<ValveMonitorInfoDto> getValveOperationLog();

    //企业关联设备信息
    List<AssociatedDeviceDto> getValverelationInfo();
}
