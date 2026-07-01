package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyTraceabilityBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanySewage;
import com.park.biz.domain.entity.company.CompanyTraceability;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.domain.vo.cockpit.CockpitCompanyTraceabilityVo;
import com.park.biz.domain.vo.company.CompanyTraceabilityVo;
import com.park.biz.domain.vo.drain.DrainSensorVo;
import com.park.biz.mapper.*;
import com.park.biz.service.company.ICompanyTraceabilityService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @ClassName CompanyTraceabilityServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2024/6/7 11:28
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class CompanyTraceabilityServiceImpl extends ServicePlusImpl<CompanyTraceabilityMapper, CompanyTraceability, CompanyTraceabilityVo> implements ICompanyTraceabilityService {

    private final DrainDeviceMapper drainDeviceMapper;
    private final CompanyMapper companyMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;
    private final AlarmInfoMapper alarmInfoMapper;
    private final CompanySewageMapper companySewageMapper;

    @Override
    public Boolean insertByBo(CompanyTraceabilityBo bo) {
        CompanyTraceability add = BeanUtil.toBean(bo, CompanyTraceability.class);
        //校验数据
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if(flag){
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyTraceabilityBo bo) {
        CompanyTraceability update = BeanUtil.toBean(bo, CompanyTraceability.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            for(Long id : ids){
                Long count = baseMapper.selectCount(
                    Wrappers.<CompanyTraceability>query().lambda()
                        .eq(CompanyTraceability::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(CompanyTraceability::getRelationId, id)
                );
                if(count > 0){
                    throw new ServiceException("已经存在关联数据，请先删除关联数据");
                }
            }
        }
        return removeByIds(ids);
    }

    @Override
    public CompanyTraceabilityVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<CompanyTraceabilityVo> queryPageList(CompanyTraceabilityBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyTraceability> lqw = buildQueryWrapper(bo);
        Page<CompanyTraceabilityVo> result = pageVo(pageQuery.build(), lqw);
//        result.getRecords().forEach(vo -> {
//            if(1 == vo.getType()){
//                DrainDevice drainDevice = drainDeviceMapper.selectById(vo.getRelationId());
//                vo.setRelationName(drainDevice.getDeviceName());
//            } else{
//                Company company = companyMapper.selectById(vo.getRelationId());
//                vo.setRelationName(company.getCompanyName());
//            }
//        });
        return TableDataInfo.build(result);
    }

    @Override
    public Map<String, Object> getTraceabilityData(Long deviceId) {
        Map<String, Object> map = new HashMap<>();
        DrainDevice drainDevice = drainDeviceMapper.selectById(deviceId);
        if(drainDevice == null){
            throw new ServiceException("不存在该设备");
        }
        List<AlarmInfoVo> alarmInfoVos = new ArrayList<>();
        List<CompanyTraceabilityVo> companyTraceabilitys = new LinkedList<>();
        List<CompanyTraceabilityVo> companyTraceabilityVos = new LinkedList<>();
        AlarmInfoVo alarm = alarmInfoMapper.getAlarmByDeviceId(deviceId);
        if(null != alarm){
            alarmInfoVos.add(alarm);
        }
        List<CompanyTraceability> list = baseMapper.selectList(
            Wrappers.<CompanyTraceability>query().lambda()
                .eq(CompanyTraceability::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyTraceability::getDeviceId, deviceId)
        );
        int level = 0;
        if(list.size() > 0){
            level = list.get(0).getLevel() - 1;
        }
        CompanyTraceabilityVo companyTraceability = new CompanyTraceabilityVo();
        companyTraceability.setRelationId(deviceId);
        companyTraceability.setLevel(level);
        companyTraceability.setRelationName(drainDevice.getDeviceName());
        companyTraceability.setLat(drainDevice.getLat());
        companyTraceability.setLon(drainDevice.getLon());
        companyTraceability.setIsAlarm(true);
        companyTraceabilitys.add(companyTraceability);
        getAlarm(alarmInfoVos, companyTraceabilitys, deviceId);

        getSuspiciousSection(companyTraceabilitys, companyTraceabilityVos, level, drainDevice.getDeviceName());

        map.put("alarm", alarmInfoVos);
        map.put("traceability", companyTraceabilitys);
        map.put("companyTraceabilityVos", companyTraceabilityVos);
        return map;
    }

    @Override
    public List<CockpitCompanyTraceabilityVo> getCockpitCompany(Long deviceId) {
        List<CockpitCompanyTraceabilityVo> listVo = new ArrayList<>();
        List<CompanyTraceability> list = baseMapper.selectList(
            Wrappers.<CompanyTraceability>query().lambda()
                .eq(CompanyTraceability::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyTraceability::getDeviceId, deviceId)
                .eq(CompanyTraceability::getType, 2)//企业
        );
        for(CompanyTraceability c : list){
            Company company = companyMapper.selectById(c.getRelationId());
            CompanySewage companySewage = companySewageMapper.selectOne(
                Wrappers.<CompanySewage>query().lambda()
                    .eq(CompanySewage::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(CompanySewage::getCompanyId, c.getRelationId())
            );
            Long drainCount = drainDeviceRelationMapper.selectCount(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                    .eq(DrainDeviceRelation::getTargetId, c.getRelationId())
                    .eq(DrainDeviceRelation::getDeviceType, DeviceTypeEnum.DRAIN.getCode())
            );
            Long wellCount = drainDeviceRelationMapper.selectCount(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                    .eq(DrainDeviceRelation::getTargetId, c.getRelationId())
                    .eq(DrainDeviceRelation::getDeviceType, DeviceTypeEnum.WELL.getCode())
            );
            CockpitCompanyTraceabilityVo vo = new CockpitCompanyTraceabilityVo();
            if(company != null){
                vo.setCompanyId(c.getRelationId());
                vo.setCompanyName(company.getCompanyName());
                vo.setIndustryType(company.getIndustryType());
            }
            if(companySewage != null){
                vo.setProductName(companySewage.getProductName());
                vo.setSewageFactor(companySewage.getSewageFactor());
            }
            vo.setIsDrain(drainCount > 0 ? true : false);
            vo.setIsWasteWater(wellCount > 0 ? true : false);
            listVo.add(vo);
        }
        return listVo;
    }

    private void getSuspiciousSection(List<CompanyTraceabilityVo> companyTraceabilitys, List<CompanyTraceabilityVo> companyTraceabilityVos, Integer level, String name) {
//        level = level +1;
//        companyTraceabilitys.indexOf()
        List<CompanyTraceabilityVo> collect = companyTraceabilitys.stream().filter(companyTraceability -> Objects.equals(companyTraceability.getLevel(), level + 1)).collect(Collectors.toList());
        if(collect.size() > 0){
            Boolean flag = false;
            Boolean oneFlag = false;
            for(CompanyTraceabilityVo c : collect){
                if(2 == c.getType() && !flag){//企业
                    flag = true;
                } else if(1 == c.getType() && !oneFlag){
                    oneFlag = true;
                }
            }
            if(flag && !oneFlag){//可疑区间为企业
                Long deviceId = collect.get(0).getDeviceId();
                CompanyTraceabilityVo vo = new CompanyTraceabilityVo();
                vo.setSuspiciousName(name);
                vo.setDeviceId(deviceId);
                companyTraceabilityVos.add(vo);
            }
            for(CompanyTraceabilityVo c : collect){
                if(flag){//关联了企业的才算可疑区间
                    if(1 == c.getType()){
                        String s = c.getRelationName() + "——" + name;
                        CompanyTraceabilityVo vo = new CompanyTraceabilityVo();
                        vo.setSuspiciousName(s);
                        vo.setDeviceId(c.getDeviceId());
                        companyTraceabilityVos.add(vo);
                        getSuspiciousSection(companyTraceabilitys, companyTraceabilityVos, c.getLevel(), c.getRelationName());
                    }
                }
            }
        }
    }

    private void getAlarm(List<AlarmInfoVo> alarmInfoVos, List<CompanyTraceabilityVo> companyTraceabilitys, Long deviceId) {
        List<CompanyTraceabilityVo> list = baseMapper.selectVoList(
            Wrappers.<CompanyTraceability>query().lambda()
                .eq(CompanyTraceability::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyTraceability::getDeviceId, deviceId),
            CompanyTraceabilityVo.class
        );
        for(CompanyTraceabilityVo c : list){
            if(2 == c.getType()){//企业
                Boolean isAlarm = false;
                Company company = companyMapper.selectById(c.getRelationId());
                c.setLat(new BigDecimal(company.getCompanyLatitude()));
                c.setLon(new BigDecimal(company.getCompanyLongitude()));
                List<DrainDeviceRelation> drainDeviceRelations = drainDeviceRelationMapper.selectList(
                    Wrappers.<DrainDeviceRelation>query().lambda()
                        .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                        .eq(DrainDeviceRelation::getTargetId, c.getRelationId())
                );
                for(DrainDeviceRelation d : drainDeviceRelations){
                    AlarmInfoVo alarm = alarmInfoMapper.getAlarmByDeviceId(d.getDeviceId());
                    if(null != alarm){
                        alarmInfoVos.add(alarm);
                        isAlarm = true;
                    }
                }
                c.setIsAlarm(isAlarm);
                companyTraceabilitys.add(c);
            } else{
                Boolean isAlarm = false;
                DrainDevice drainDevice = drainDeviceMapper.selectById(c.getRelationId());
                c.setLat(drainDevice.getLat());
                c.setLon(drainDevice.getLon());
                AlarmInfoVo alarm = alarmInfoMapper.getAlarmByDeviceId(c.getRelationId());
                if(null == alarm){
                    c.setIsAlarm(isAlarm);
                    companyTraceabilitys.add(c);
                    continue;
                } else{
                    alarmInfoVos.add(alarm);
                    isAlarm = true;
                    c.setIsAlarm(isAlarm);
                    companyTraceabilitys.add(c);
                }
                getAlarm(alarmInfoVos, companyTraceabilitys, c.getRelationId());
            }
        }
    }

    private LambdaQueryWrapper<CompanyTraceability> buildQueryWrapper(CompanyTraceabilityBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyTraceability> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getDeviceId() != null, CompanyTraceability::getDeviceId, bo.getDeviceId());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), CompanyTraceability::getDeviceName, bo.getDeviceName());
        lqw.eq(bo.getRelationId() != null, CompanyTraceability::getRelationId, bo.getRelationId());
        lqw.eq(bo.getType() != null, CompanyTraceability::getType, bo.getType());
        lqw.eq(bo.getLevel() != null, CompanyTraceability::getLevel, bo.getLevel());
        lqw.orderByDesc(CompanyTraceability::getId);
        return lqw;
    }

    private void validEntityBeforeSave(CompanyTraceability entity) {
        CompanyTraceability mod = baseMapper.selectOne(
            Wrappers.<CompanyTraceability>query().lambda()
                .eq(CompanyTraceability::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyTraceability::getDeviceId, entity.getDeviceId())
                .eq(CompanyTraceability::getRelationId, entity.getRelationId())
                .eq(CompanyTraceability::getType, entity.getType())
                .eq(CompanyTraceability::getLevel, entity.getLevel())
        );
        if(mod != null && !mod.getId().equals(entity.getId())){
            throw new ServiceException("已经存在相同数据");
        }
    }
}
