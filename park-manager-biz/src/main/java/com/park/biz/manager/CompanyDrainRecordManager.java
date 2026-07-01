package com.park.biz.manager;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.bo.company.CompanyDrainRecordBo;
import com.park.biz.domain.bo.drain.SensorDataStatsBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.service.company.ICompanyDrainRecordService;
import com.park.common.enums.CompanyDrainSourceEnum;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.device.SensorUnitEnum;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 企业排水量服务
 * @Author: park
 * @Date: 2022/02/04
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyDrainRecordManager {

    private final DrainDeviceRelationMapper deviceRelationMapper;
    private final CompanyMapper companyMapper;

    private final ICompanyDrainRecordService iCompanyDrainRecordService;
    private final InfluxDbManager influxDbManager;

    /**
     * 定时生成上月设备监测的企业月排水量
     */
    public void generateFirstMonthCompanyDrainRecord() {
        //获取企业信息
        List<DrainDeviceRelation> companyList = deviceRelationMapper.selectList(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                .groupBy(DrainDeviceRelation::getTargetId)
                .select(DrainDeviceRelation::getTargetId)
        );
        //获取上月时间
        Date startTime = DateUtil.beginOfMonth(DateUtil.lastMonth());
        Date endTime = DateUtil.endOfMonth(DateUtil.lastMonth());

        companyList.forEach(info -> {
            //获取企业信息
            Company company = companyMapper.selectById(info.getTargetId());
            if (company == null) {
                return;
            }

            List<DrainDeviceRelation> deviceRelationList = deviceRelationMapper.selectList(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                    .eq(DrainDeviceRelation::getDeviceType, DeviceTypeEnum.WELL.getCode())
                    .eq(DrainDeviceRelation::getTargetId, info.getTargetId())
            );
            if (CollectionUtil.isEmpty(deviceRelationList)){
                return;
            }

            //获取设备id
            List<Long> deviceIdList = deviceRelationList.stream()
                .map(DrainDeviceRelation::getDeviceId)
                .collect(Collectors.toList());
            Double waterVolume = 0.0;
            if (CollectionUtil.isNotEmpty(deviceIdList)) {
                SensorDataStatsBo sumBo = new SensorDataStatsBo();
                sumBo.setDeviceIdList(deviceIdList);
                sumBo.setSearchStartTime(startTime);
                sumBo.setSearchEndTime(endTime);
                sumBo.setSensorCode(SensorUnitEnum.FLOW.getCode());
                waterVolume = influxDbManager.querySum(sumBo);
            }

            //记录企业排水量
            CompanyDrainRecordBo companyDrainRecord = new CompanyDrainRecordBo();
            companyDrainRecord.setCompanyId(company.getId());
            companyDrainRecord.setCompanyName(company.getCompanyName());
            companyDrainRecord.setDataSource(CompanyDrainSourceEnum.MONITOR.getCode());
            companyDrainRecord.setWaterVolume(BigDecimal.valueOf(waterVolume));
            companyDrainRecord.setRecordMonth(DateUtil.format(DateUtil.lastMonth(), "yyyy-MM"));
            iCompanyDrainRecordService.insertByBo(companyDrainRecord);
        });
    }

}
