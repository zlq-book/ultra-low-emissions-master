package com.park.biz.service.drain.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.*;
import com.park.biz.domain.dto.RainfallMeanGroupDataDto;
import com.park.biz.domain.dto.SensorMeanGroupDataDto;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.*;
import com.park.biz.domain.vo.drain.*;
import com.park.biz.manager.DeviceManager;
import com.park.biz.manager.InfluxDbManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.*;
import com.park.biz.service.drain.IDrainDeviceService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 智慧排水-雨污管网监控-排水设施智慧化感知抽象Service业务层处理
 *
 * @author yz
 * @date 2022-01-05
 */
@Service
@RequiredArgsConstructor
public class DrainDeviceServiceImpl extends ServicePlusImpl<DrainDeviceMapper, DrainDevice, DrainDeviceVo>
    implements IDrainDeviceService {

    private final DeviceManager deviceManager;
    private final InfluxDbManager influxDbManager;
    private final UserManager userManager;

    private final DrainSensorMapper drainSensorMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;
    private final CompanyMapper companyMapper;
    private final DrainIntoRiverArchivesMapper drainIntoRiverArchivesMapper;
    private final DrainPipeNetworkArchivesMapper drainPipeNetworkArchivesMapper;
    private final DrainRainSewageWellArchivesMapper drainRainSewageWellArchivesMapper;
    private final DrainPumpStationArchivesMapper drainPumpStationArchivesMapper;

    @Override
    public DrainDeviceVo queryById(Long id) {
        DrainDeviceVo vo = getVoById(id);
        return deviceManager.mobileConvertToDrainDeviceVo(vo);
    }

    @Override
    public TableDataInfo<DrainDeviceVo> queryPageList(DrainDeviceListBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainDevice> lqw = buildQueryWrapper(bo);
        Page<DrainDeviceVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> deviceManager.convertToDrainDeviceVo(vo));
        return TableDataInfo.build(result);
    }

    /**
     * 降雨量分页列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<DrainDeviceVo> queryRainfallPageList(DrainDeviceListBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainDevice> lqw = buildQueryWrapper(bo);
        Page<DrainDeviceVo> result = pageVo(pageQuery.build(), lqw);
        List<DrainDeviceVo> collect = result.getRecords().stream()
            .filter(s -> s.getDeviceSerial().equals("78DG580X3A23MSQ6"))
            .map(s -> {
                s.setDeviceName("园区降雨量监测点位");
                return s;
            })
            .collect(Collectors.toList());
        collect.forEach(vo -> deviceManager.convertToRainfall(vo));
        return TableDataInfo.build(collect);
    }

    @Override
    public List<DrainDeviceVo> queryList(DrainDeviceListBo bo) {
        LambdaQueryWrapper<DrainDevice> lqw = buildQueryWrapper(bo);
        List<DrainDeviceVo> voList = listVo(lqw);
        voList.forEach(vo -> deviceManager.convertToDrainDeviceVo(vo));
        return voList;
    }

    private LambdaQueryWrapper<DrainDevice> buildQueryWrapper(DrainDeviceListBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DrainDevice> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        if (loginUserCompanyId != null) {
            //查询企业关联设备id
            List<DrainDeviceRelation> deviceList = drainDeviceRelationMapper.selectList(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                    .eq(DrainDeviceRelation::getTargetId, loginUserCompanyId)
            );
            if (deviceList != null && deviceList.size() > 0) {
                List<Long> deviceIdList = deviceList.stream().map(DrainDeviceRelation::getDeviceId)
                    .collect(Collectors.toList());
                lqw.in(DrainDevice::getId, deviceIdList);
            } else {
                //企业下无关联设备不返回数据
                lqw.eq(DrainDevice::getId, -1);
            }
        }

        lqw.in(bo.getIdList() != null, DrainDevice::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(DrainDevice::getDeviceName, bo.getSearchValue())
                .or().like(DrainDevice::getDeviceSerial, bo.getSearchValue())
                .or().like(DrainDevice::getRelationName, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getDeviceType() != null, DrainDevice::getDeviceType, bo.getDeviceType());
        lqw.eq(bo.getDeviceStatus() != null, DrainDevice::getDeviceStatus, bo.getDeviceStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getSensorNames()), DrainDevice::getSensorNames, bo.getSensorNames());
        lqw.like(StringUtils.isNotBlank(bo.getRelationName()), DrainDevice::getRelationName, bo.getRelationName());
        lqw.ge(bo.getSearchStartTime() != null, DrainDevice::getDataReportTime, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, DrainDevice::getDataReportTime, bo.getSearchEndTime());
        return lqw;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void alarmSet(DrainDeviceAlarmSetBo bo) {
        bo.getSensorAlarmSetBoList().forEach(sensorAlarmSetBo -> {
            DrainSensor editDrainSensor = new DrainSensor();
            //对应预警规则1-5，对应等于、小于、大于类型，默认存储在最小值中
            if(sensorAlarmSetBo.getRuleType() >= 1 &&
                sensorAlarmSetBo.getRuleType() <= 5){
                editDrainSensor.setRuleType(sensorAlarmSetBo.getRuleType());
                editDrainSensor.setRule(sensorAlarmSetBo.getRule());
                editDrainSensor.setSensorWarningMinValue(sensorAlarmSetBo.getSensorWarningMinValue());
                //将最大值置为0
                editDrainSensor.setSensorWarningMaxValue(new BigDecimal(0));
                drainSensorMapper.updateById(editDrainSensor);
                //对应预警规则6-9，对应等于、小于、大于类型，默认存储在最小值中
            }else if(sensorAlarmSetBo.getRuleType() >= 6 &&
                sensorAlarmSetBo.getRuleType() <= 9){
                editDrainSensor.setRuleType(sensorAlarmSetBo.getRuleType());
                editDrainSensor.setRule(sensorAlarmSetBo.getRule());
                editDrainSensor.setSensorWarningMinValue(sensorAlarmSetBo.getSensorWarningMinValue());
                editDrainSensor.setSensorWarningMaxValue(sensorAlarmSetBo.getSensorWarningMaxValue());
                drainSensorMapper.updateById(editDrainSensor);
            }
            drainSensorMapper.update(editDrainSensor,
                Wrappers.<DrainSensor>query().lambda()
                    .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainSensor::getDeviceId, bo.getId())
                    .eq(DrainSensor::getSensorName, sensorAlarmSetBo.getSensorName())
            );
        });
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void relation(DrainDeviceRelationBo bo) {
        DrainDevice drainDevice = baseMapper.selectById(bo.getId());
        if (drainDevice == null) {
            throw new ServiceException("设备不存在");
        }

        //清空设备已有关联数据
        drainDeviceRelationMapper.delete(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDeviceId, drainDevice.getId())
        );

        //更新设备关联信息
        List<String> targetNameList = new ArrayList<>();
        if (bo.getRelationTargetList() != null) {
            bo.getRelationTargetList().forEach(targetBo -> {
                if (targetBo.getTargetId() == null) {
                    return;
                }

                Long relationCount = drainDeviceRelationMapper.selectCount(
                    Wrappers.<DrainDeviceRelation>query().lambda()
                        .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(DrainDeviceRelation::getDeviceId, drainDevice.getId())
                        .eq(DrainDeviceRelation::getRelationType, targetBo.getRelationType())
                        .eq(DrainDeviceRelation::getTargetId, targetBo.getTargetId())
                );
                if (relationCount > 0) {
                    return;
                }

                Long targetId = null;
                String targetNo = null;
                String targetName = null;
                //查询关联对象信息
                if (DeviceRelationTypeEnum.COMPANY.getCode().equals(targetBo.getRelationType())) {
                    Company relationModel = companyMapper.selectById(targetBo.getTargetId());
                    if (relationModel == null) {
                        throw new ServiceException("关联对象不存在");
                    }
                    targetId = relationModel.getId();
                    targetNo = relationModel.getCompanyCreditCode();
                    targetName = relationModel.getCompanyName();
                } else if (DeviceRelationTypeEnum.PIPE_ARCHIVE.getCode().equals(targetBo.getRelationType())) {
                    DrainPipeNetworkArchives relationModel = drainPipeNetworkArchivesMapper.selectById(
                        targetBo.getTargetId());
                    if (relationModel == null) {
                        throw new ServiceException("关联对象不存在");
                    }
                    targetId = relationModel.getId();
                    targetNo = relationModel.getPipeSerial();
                    targetName = relationModel.getPipeName();
                } else if (DeviceRelationTypeEnum.RIVER_ARCHIVE.getCode().equals(targetBo.getRelationType())) {
                    DrainIntoRiverArchives relationModel = drainIntoRiverArchivesMapper.selectById(
                        targetBo.getTargetId());
                    if (relationModel == null) {
                        throw new ServiceException("关联对象不存在");
                    }
                    targetId = relationModel.getId();
                    targetNo = relationModel.getDrainSerial();
                    targetName = relationModel.getDrainName();
                } else if (DeviceRelationTypeEnum.RAIN_SEWAGE_WELL_ARCHIVE.getCode()
                    .equals(targetBo.getRelationType())) {
                    DrainRainSewageWellArchives relationModel = drainRainSewageWellArchivesMapper.selectById(
                        targetBo.getTargetId());
                    if (relationModel == null) {
                        throw new ServiceException("关联对象不存在");
                    }
                    targetId = relationModel.getId();
                    targetNo = relationModel.getWellSerial();
                    targetName = relationModel.getWellName();
                } else if (DeviceRelationTypeEnum.PUMP_STATION_ARCHIVE.getCode().equals(targetBo.getRelationType())) {
                    DrainPumpStationArchives relationModel = drainPumpStationArchivesMapper.selectById(
                        targetBo.getTargetId());
                    if (relationModel == null) {
                        throw new ServiceException("关联对象不存在");
                    }
                    targetId = relationModel.getId();
                    targetNo = relationModel.getPumpStationSerial();
                    targetName = relationModel.getPumpStationName();
                }
                //新增设备关联信息
                DrainDeviceRelation drainDeviceRelation = new DrainDeviceRelation();
                drainDeviceRelation.setRelationType(targetBo.getRelationType());
                drainDeviceRelation.setDeviceId(drainDevice.getId());
                drainDeviceRelation.setDeviceType(drainDevice.getDeviceType());
                drainDeviceRelation.setTargetId(targetId);
                drainDeviceRelation.setTargetNo(targetNo);
                drainDeviceRelation.setTargetName(targetName);
                drainDeviceRelationMapper.insert(drainDeviceRelation);

                targetNameList.add(targetName);
            });
        }
        //更新设备信息
        String relationName = targetNameList.stream().collect(Collectors.joining(","));
        DrainDevice editDrainDevice = new DrainDevice();
        editDrainDevice.setId(drainDevice.getId());
        editDrainDevice.setLat(bo.getLat());
        editDrainDevice.setLon(bo.getLon());
        editDrainDevice.setLocationName(bo.getLocationName());
        editDrainDevice.setRelationName(relationName);
        baseMapper.updateById(editDrainDevice);
    }

    /**
     * 校验访问权限
     *
     * @param deviceId
     */
    @Override
    public void checkAllowed(Long deviceId) {
        if (deviceId == null) {
            return;
        }
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        if (loginUserCompanyId == null) {
            return;
        }
        //查询企业关联设备id
        List<DrainDeviceRelation> deviceList = drainDeviceRelationMapper.selectList(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                .eq(DrainDeviceRelation::getTargetId, loginUserCompanyId)
        );

        if (CollectionUtil.isEmpty(deviceList)
            || !deviceList.stream()
            .anyMatch(relation -> relation.getDeviceId().equals(deviceId))) {
            throw new ServiceException("无权访问该数据");
        }
    }

    @Override
    public TableDataInfo<SensorDataVo> deviceReportRecord(SensorDataListBo bo) {
        return influxDbManager.dataList(bo);
    }

    /**
     * 降雨量时序数据
     * @param bo
     * @return
     */
    @Override
    public TableDataInfo<RainfallDataVo> RainfallReportRecord(SensorDataListBo bo) {
        return influxDbManager.rainfallDataList(bo);
    }

    @Override
    public List<SensorDataVo> deviceReportRecordList(SensorDataListBo bo) {
        return influxDbManager.sensorDataList(bo);
    }

    @Override
    public List<SensorMeanGroupDataDto> deviceReportRecordMeanGroup(SensorDataListBo bo) {
        return influxDbManager.meanGroupDataList(bo);
    }

    /**
     * 传感器平均值分组列表（降雨量）
     * @param bo
     * @return
     */
    @Override
    public List<RainfallMeanGroupDataDto> rainfallRecordMeanGroup(SensorDataListBo bo) {
        return influxDbManager.rainfallMeanGroupDataList(bo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void warnSet(DrainDeviceWarnSetBo bo) {
        DrainDevice device = baseMapper.selectById(bo.getId());
        if (device == null) {
            throw new ServiceException("设备不存在");
        }
        bo.getWarnSetContentList().forEach(warnSetContentBo -> {
            //获取传感器
            DrainSensor sensor = drainSensorMapper.selectOne(
                Wrappers.<DrainSensor>query().lambda()
                    .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainSensor::getDeviceId, device.getId())
                    .eq(DrainSensor::getSensorCode, warnSetContentBo.getSensorCode())
            );
            if (sensor == null) {
                return;
            }
            //对应预警规则1-5，对应等于、小于、大于类型，默认存储在最小值中
            if(warnSetContentBo.getRuleType() >= 1 &&
            warnSetContentBo.getRuleType() <= 5){
                DrainSensor editDrainSensor = new DrainSensor();
                editDrainSensor.setId(sensor.getId());
                editDrainSensor.setSensorWarningMinValue(warnSetContentBo.getSensorWarningMinValue());
                //将最大值置为0
                editDrainSensor.setSensorWarningMaxValue(new BigDecimal(0));
                drainSensorMapper.updateById(editDrainSensor);
                //对应预警规则6-9，对应等于、小于、大于类型，默认存储在最小值中
            }else if(warnSetContentBo.getRuleType() >= 6 &&
                warnSetContentBo.getRuleType() <= 9){
                DrainSensor editDrainSensor = new DrainSensor();
                editDrainSensor.setId(sensor.getId());
                editDrainSensor.setSensorWarningMinValue(warnSetContentBo.getSensorWarningMinValue());
                editDrainSensor.setSensorWarningMaxValue(warnSetContentBo.getSensorWarningMaxValue());
                drainSensorMapper.updateById(editDrainSensor);
            }
        });
    }

    /**
     * 更新预警规则 等于小于 类型规则
     * @param drainSensor
     */
    private void editDrainSensorOneValue(DrainSensor drainSensor){

    }

    /**
     * 更新预警规则 等于小于 类型规则
     * @param drainSensor
     */
    private void editDrainSensorMaxTwoValue(DrainSensor drainSensor){

    }

    /**
     * 雨水排放控制参数栏过滤处理（过滤掉 阀门相关数据与降雨量）
     * @param deviceType
     * @return
     */
    @Override
    public List<SensorUnitVo> deviceSensorUnit(Integer deviceType) {
        if (deviceType == null) {
            return Arrays.stream(SensorUnitEnum.values()).map(sensorUnitEnum -> {
                    SensorUnitVo vo = new SensorUnitVo();
                    vo.setSensorCode(sensorUnitEnum.getCode());
                    vo.setSensorName(sensorUnitEnum.getName());
                    vo.setSensorUnit(sensorUnitEnum.getUnit());
                    return vo;
                })
                .collect(Collectors.toList());
        }
        DeviceTypeEnum deviceTypeEnum = DeviceTypeEnum.getByCode(deviceType);
        if (deviceTypeEnum == null || CollectionUtil.isEmpty(deviceTypeEnum.getSensorUnitEnumList())) {
            return null;
        }
        //过滤掉 阀门相关数据与降雨量
        List<SensorUnitEnum> collect = deviceTypeEnum.getSensorUnitEnumList().stream().filter(s ->
            !s.getCode().equals(SensorUnitEnum.VALVE_SWITCH.getCode()) &&
                !s.getCode().equals(SensorUnitEnum.VALVE_STATE.getCode()) &&
                    !s.getCode().equals(SensorUnitEnum.PARK_RAINFALL.getCode()) &&
                        !s.getCode().equals(SensorUnitEnum.VALVE_STATE_OPEN.getCode()) &&
                            !s.getCode().equals(SensorUnitEnum.VALVE_STATE_CLOSED.getCode()) &&
                                !s.getCode().equals(SensorUnitEnum.VALVE_SWITCH_OPEN.getCode()) &&
                                    !s.getCode().equals(SensorUnitEnum.VALVE_SWITCH_CLOSED.getCode())).collect(Collectors.toList());
        return collect.stream()
            .map(sensorUnitEnum -> {
                SensorUnitVo vo = new SensorUnitVo();
                vo.setSensorCode(sensorUnitEnum.getCode());
                vo.setSensorName(sensorUnitEnum.getName());
                vo.setSensorUnit(sensorUnitEnum.getUnit());
                return vo;
            })
            .collect(Collectors.toList());
    }

    /**
     * 降雨量参数栏过滤处理（只保留降雨量）
     * @param deviceType
     * @return
     */
    @Override
    public List<SensorUnitVo> rainfallSensorUnit(Integer deviceType) {
        if (deviceType == null) {
            return Arrays.stream(SensorUnitEnum.values()).map(sensorUnitEnum -> {
                    SensorUnitVo vo = new SensorUnitVo();
                    vo.setSensorCode(sensorUnitEnum.getCode());
                    vo.setSensorName(sensorUnitEnum.getName());
                    vo.setSensorUnit(sensorUnitEnum.getUnit());
                    return vo;
                })
                .collect(Collectors.toList());
        }
        DeviceTypeEnum deviceTypeEnum = DeviceTypeEnum.getByCode(deviceType);
        if (deviceTypeEnum == null || CollectionUtil.isEmpty(deviceTypeEnum.getSensorUnitEnumList())) {
            return null;
        }
        //过滤掉 除降雨量外的所有数据
        List<SensorUnitEnum> collect = deviceTypeEnum.getSensorUnitEnumList().stream().filter(s ->
                s.getCode().equals(SensorUnitEnum.PARK_RAINFALL.getCode())
        ).collect(Collectors.toList());
        return collect.stream()
            .map(sensorUnitEnum -> {
                SensorUnitVo vo = new SensorUnitVo();
                vo.setSensorCode(sensorUnitEnum.getCode());
                if(sensorUnitEnum.getName().equals("园区累计降雨量")){
                    vo.setSensorName("降雨量");
                }
                vo.setSensorUnit(sensorUnitEnum.getUnit());
                return vo;
            })
            .collect(Collectors.toList());
    }

    @Override
    public List<DrainDeviceRelationVo> deviceRelationList(DrainDeviceRelationListBo bo) {
        LambdaQueryWrapper<DrainDeviceRelation> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getRelationType() != null, DrainDeviceRelation::getRelationType, bo.getRelationType());
        lqw.eq(bo.getDeviceId() != null, DrainDeviceRelation::getDeviceId, bo.getDeviceId());
        lqw.eq(bo.getDeviceType() != null, DrainDeviceRelation::getDeviceType, bo.getDeviceType());
        lqw.eq(bo.getTargetId() != null, DrainDeviceRelation::getTargetId, bo.getTargetId());
        return drainDeviceRelationMapper.selectVoList(lqw, DrainDeviceRelationVo.class);
    }

    @Override
    public Map<String, Integer> deviceType() {
        Map<String, Integer> map = new LinkedHashMap<>();
        DeviceTypeEnum[] values = DeviceTypeEnum.values();
        for(DeviceTypeEnum e : values){
            map.put(e.getDesc(),e.getCode());
        }
        return map;
    }

    @Override
    public List<DrainDeviceVo> getListByDeviceType(Integer type) {
        List<DrainDeviceVo> drainDevices = baseMapper.selectVoList(
            Wrappers.<DrainDevice>query().lambda()
                .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDevice::getDeviceType, type)
            ,DrainDeviceVo.class
        );
        return drainDevices;
    }

    @Override
    public List<SensorUnitVo> getSensorByDeviceId(Integer deviceId) {
        List<SensorUnitVo> sensorUnitVos = drainSensorMapper.getSensorUnitList(deviceId);
        return sensorUnitVos;
    }
}
