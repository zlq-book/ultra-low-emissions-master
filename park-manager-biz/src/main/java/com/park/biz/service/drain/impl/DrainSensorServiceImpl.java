package com.park.biz.service.drain.impl;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.DrainSensorBo;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.domain.vo.drain.DrainSensorVo;
import com.park.biz.mapper.DrainSensorMapper;
import com.park.biz.service.drain.IDrainSensorService;
import com.park.common.constant.SysConfigConstants;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.service.ConfigService;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.utils.StringUtils;
import com.park.system.domain.SysConfig;
import com.park.system.domain.bo.SysConfigBathEditBo;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 智慧排水-传感器-排水设施智慧化感知抽象Service业务层处理
 *
 * @author yz
 * @date 2022-01-05
 */
@Service
@RequiredArgsConstructor
public class DrainSensorServiceImpl extends ServicePlusImpl<DrainSensorMapper, DrainSensor, DrainSensorVo>
    implements IDrainSensorService {

    private final ConfigService configService;

    @Override
    public DrainSensorVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<DrainSensorVo> queryPageList(DrainSensorBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainSensor> lqw = buildQueryWrapper(bo);
        Page<DrainSensorVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<DrainSensorVo> queryList(DrainSensorBo bo) {
        LambdaQueryWrapper<DrainSensor> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<DrainSensor> buildQueryWrapper(DrainSensorBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DrainSensor> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getSensorName()), DrainSensor::getSensorName, bo.getSensorName());
        lqw.eq(bo.getSensorLatestValue() != null, DrainSensor::getSensorLatestValue, bo.getSensorLatestValue());
        lqw.eq(StringUtils.isNotBlank(bo.getSensorUnit()), DrainSensor::getSensorUnit, bo.getSensorUnit());
        return lqw;
    }

    @Override
    public Boolean insertByBo(DrainSensorBo bo) {
        DrainSensor add = BeanUtil.toBean(bo, DrainSensor.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DrainSensorBo bo) {
        DrainSensor update = BeanUtil.toBean(bo, DrainSensor.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(DrainSensor entity) {
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdateWarnValue(SysConfigBathEditBo req) {
        for (SysConfig sysConfig : req.getSysConfigList()) {
            if (StringUtils.isBlank(sysConfig.getConfigValue())) {
                continue;
            }
            //获取修改前数据
            String oldValue = configService.getConfigValue(sysConfig.getConfigKey());
            if (StringUtils.isBlank(oldValue)) {
                continue;
            }

            String sensorCode = null;

            //获取设备类型
            Integer deviceType = null;
            if (sysConfig.getConfigKey().contains(
                SysConfigConstants.ALARM_SETTING_RAIN_PIPELINE_MONITORING_PREFIX)) {
                deviceType = DeviceTypeEnum.PIPE.getCode();
                sensorCode = sysConfig.getConfigKey().replace(
                    SysConfigConstants.ALARM_SETTING_RAIN_PIPELINE_MONITORING_PREFIX, ""
                );
            } else if (sysConfig.getConfigKey().contains(
                SysConfigConstants.ALARM_SETTING_RAIN_DRAIN_CONTROL_PREFIX)) {
                deviceType = DeviceTypeEnum.DRAIN.getCode();
                sensorCode = sysConfig.getConfigKey().replace(
                    SysConfigConstants.ALARM_SETTING_RAIN_DRAIN_CONTROL_PREFIX, ""
                );
            } else if (sysConfig.getConfigKey().contains(
                SysConfigConstants.ALARM_SETTING_SEWER_PIPELINE_MONITORING_PREFIX)) {
                deviceType = DeviceTypeEnum.WELL.getCode();
                sensorCode = sysConfig.getConfigKey().replace(
                    SysConfigConstants.ALARM_SETTING_SEWER_PIPELINE_MONITORING_PREFIX, ""
                );
            } else if (sysConfig.getConfigKey().contains(
                SysConfigConstants.ALARM_SETTING_WATER_QUALITY_MONITORING_PREFIX)) {
                deviceType = DeviceTypeEnum.PUMP_STATION.getCode();
                sensorCode = sysConfig.getConfigKey().replace(
                    SysConfigConstants.ALARM_SETTING_WATER_QUALITY_MONITORING_PREFIX, ""
                );
            } else if (sysConfig.getConfigKey().contains(
                SysConfigConstants.ALARM_SETTING_FSBPK_PREFIX)) {
                deviceType = DeviceTypeEnum.WASTEWATER_STANDARD_OUTLET.getCode();
                sensorCode = sysConfig.getConfigKey().replace(
                    SysConfigConstants.ALARM_SETTING_FSBPK_PREFIX, ""
                );
            } else {
                continue;
            }
            //判断是最大值还是最小值
            if (sysConfig.getConfigKey().contains(SysConfigConstants.ALARM_SETTING_MIN_SUFFIX)) {
                sensorCode = sensorCode.replace(
                    SysConfigConstants.ALARM_SETTING_MIN_SUFFIX, ""
                );
                baseMapper.updateWarnMinValueByDeviceTyoeAndValue(deviceType, sensorCode,
                    new BigDecimal(oldValue), new BigDecimal(sysConfig.getConfigValue()));
            } else {
                sensorCode = sensorCode.replace(
                    SysConfigConstants.ALARM_SETTING_MAX_SUFFIX, ""
                );
                baseMapper.updateWarnMaxValueByDeviceTyoeAndValue(deviceType, sensorCode,
                    new BigDecimal(oldValue), new BigDecimal(sysConfig.getConfigValue()));
            }
        }
    }
}
