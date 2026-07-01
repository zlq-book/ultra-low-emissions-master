package com.park.biz.service.drain;

import com.park.biz.domain.bo.drain.*;
import com.park.biz.domain.dto.RainfallMeanGroupDataDto;
import com.park.biz.domain.dto.SensorMeanGroupDataDto;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.vo.drain.*;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.List;
import java.util.Map;

/**
 * 智慧排水-雨污管网监控-排水设施智慧化感知抽象Service接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface IDrainDeviceService extends IServicePlus<DrainDevice, DrainDeviceVo> {
	/**
	 * 查询单个
	 * @return
	 */
	DrainDeviceVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<DrainDeviceVo> queryPageList(DrainDeviceListBo bo, PageQuery pageQuery);

    /**
     * 查询降雨量列表（对列表数据过滤处理）
     */
    TableDataInfo<DrainDeviceVo> queryRainfallPageList(DrainDeviceListBo bo, PageQuery pageQuery);
	/**
	 * 查询列表
	 */
	List<DrainDeviceVo> queryList(DrainDeviceListBo bo);

    /**
     * 设备报警设置
     * @param bo
     */
    void alarmSet(DrainDeviceAlarmSetBo bo);

    /**
     * 设备关联
     * @param bo
     */
    void relation(DrainDeviceRelationBo bo);

    /**
     * 校验访问权限
     *
     * @param deviceId
     */
    public void checkAllowed(Long deviceId);

    /**
     * 设备上报记录
     * @param bo
     * @return
     */
    TableDataInfo<SensorDataVo> deviceReportRecord(SensorDataListBo bo);

    /**
     * 设备上报记录(降雨量)
     * @param bo
     * @return
     */
    TableDataInfo<RainfallDataVo> RainfallReportRecord(SensorDataListBo bo);

    /**
     * 设备上报记录
     * @param bo
     * @return
     */
    List<SensorDataVo> deviceReportRecordList(SensorDataListBo bo);

    /**
     * 设备上报记录(平均值分组)
     * @param bo
     * @return
     */
    List<SensorMeanGroupDataDto> deviceReportRecordMeanGroup(SensorDataListBo bo);

    /**
     * 设备上报记录(平均值分组)(降雨量)
     * @param bo
     * @return
     */
    List<RainfallMeanGroupDataDto> rainfallRecordMeanGroup(SensorDataListBo bo);
    /**
     * 预警设置
     * @param bo
     */
    void warnSet(DrainDeviceWarnSetBo bo);

    /**
     * 根据设备类型获取设备传感器单位
     * @param deviceType
     * @return
     */
    List<SensorUnitVo> deviceSensorUnit(Integer deviceType);

    /**
     * 获取降雨量监测传感器单位（过滤处理）
     * @param deviceType
     * @return
     */
    List<SensorUnitVo> rainfallSensorUnit(Integer deviceType);

    /**
     * 设备关联列表
     * @return
     */
    List<DrainDeviceRelationVo> deviceRelationList(DrainDeviceRelationListBo bo);

    /*
     * 获取设备类型
     * @author fanxq
     * @return java.util.Map<java.lang.String,java.lang.Integer>
     * @exception
     * @date 2023/10/10 10:28
     */
    Map<String, Integer> deviceType();

    /*
     * 根据设备类型查询设备
     * @author fanxq
     * @param type
     * @return java.util.Map<java.lang.String,java.lang.Object>
     * @exception
     * @date 2023/10/10 10:55
     */
    List<DrainDeviceVo> getListByDeviceType(Integer type);

    List<SensorUnitVo> getSensorByDeviceId(Integer deviceId);
}
