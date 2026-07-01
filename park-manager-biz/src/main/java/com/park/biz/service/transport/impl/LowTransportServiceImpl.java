package com.park.biz.service.transport.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.transport.LowTransportBo;
import com.park.biz.domain.entity.transport.LowTransport;
import com.park.biz.domain.entity.transport.dbsjcj;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.transport.LowTransportVo;
import com.park.biz.mapper.DbsjcjMapper;
import com.park.biz.mapper.LowTransportMapper;
import com.park.biz.service.transport.ILowTransportService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @ClassName LowTransportServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 10:00
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class LowTransportServiceImpl extends ServicePlusImpl<LowTransportMapper, LowTransport, LowTransportVo> implements ILowTransportService {

    private final DbsjcjMapper dbsjcjMapper;

    @Override
    public Boolean matchInsert(LowTransportBo bo) {
        boolean flag = false;
        LowTransport add = BeanUtil.toBean(bo, LowTransport.class);
        validEntityBeforeSave(add);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime originalTime = LocalDateTime.parse(add.getEnterFactoryTime(), formatter);
        LocalDateTime newTime = originalTime.plus(30, ChronoUnit.MINUTES);
        String endTime = newTime.format(formatter);
        dbsjcj data = dbsjcjMapper.getData(add.getEnterFactoryTime(), endTime, add.getLicensePlate());
        if(data != null){
            add.setGoodsName(data.get类型());
            add.setTransportVolume(new BigDecimal(data.get净重()));
        }
        flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean insertByBo(LowTransportBo bo) {
        LowTransport add = BeanUtil.toBean(bo, LowTransport.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(LowTransportBo bo) {
        LowTransport update = BeanUtil.toBean(bo, LowTransport.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }

    @Override
    public TableDataInfo<LowTransportVo> queryPageList(LowTransportBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<LowTransport> lqw = buildQueryWrapper(bo);
        Page<LowTransportVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<LowTransportVo> queryList(LowTransportBo bo) {
        LambdaQueryWrapper<LowTransport> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public LowTransportVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public Map<String, Integer> getCount(String type) {
        Map<String, Integer> resultMap = new LinkedHashMap<>();
        Integer todayCount = baseMapper.getTodayCount();//今日车辆
        Integer trashCount = baseMapper.getTrashCount(type);//垃圾车辆
        Integer materialCount = baseMapper.getMaterialCount(type);//原辅材料车辆
        Integer byProductCount = baseMapper.getByProductCount(type);//副产物车辆
        Integer licenseColorCount = baseMapper.getLicenseColorCount(type);//新能源车辆
        Integer emissionStandardCount = baseMapper.getEmissionStandardCount(type);//国六车辆
        resultMap.put("todayCount", todayCount);
        resultMap.put("trashCount", trashCount);
        resultMap.put("materialCount", materialCount);
        resultMap.put("byProductCount", byProductCount);
        resultMap.put("licenseColorCount", licenseColorCount);
        resultMap.put("emissionStandardCount", emissionStandardCount);
        return resultMap;
    }

    @Override
    public Map<String, Integer> getCountByTime(String startTime, String endTime) {
        Map<String, Integer> resultMap = new LinkedHashMap<>();
        Integer todayCount = baseMapper.getTodayCount();//今日车辆
        Integer trashCount = baseMapper.getTrashCountByTime(startTime, endTime);//垃圾车辆
        Integer materialCount = baseMapper.getMaterialCountByTime(startTime, endTime);//原辅材料车辆
        Integer byProductCount = baseMapper.getByProductCountByTime(startTime, endTime);//副产物车辆
        Integer licenseColorCount = baseMapper.getLicenseColorCountByTime(startTime, endTime);//新能源车辆
        Integer emissionStandardCount = baseMapper.getEmissionStandardCountByTime(startTime, endTime);//国六车辆
        resultMap.put("todayCount", todayCount);
        resultMap.put("trashCount", trashCount);
        resultMap.put("materialCount", materialCount);
        resultMap.put("byProductCount", byProductCount);
        resultMap.put("licenseColorCount", licenseColorCount);
        resultMap.put("emissionStandardCount", emissionStandardCount);
        return resultMap;
    }

    @Override
    public List<NameValue> getCleanTransportData(String type) {
        List<NameValue> cleanTransportData = baseMapper.getCleanTransportData(type);
        String[] standardCategories = {"国六", "零排放", "国五及以下", "未登记", "其他"};
        if(null != cleanTransportData){
            for(String name : standardCategories){
                boolean flag = cleanTransportData.stream().anyMatch(item -> name.equals(item.getName()));
                if(!flag){
                    cleanTransportData.add(new NameValue(name,new BigDecimal(0)));
                }
            }
        }
        List<NameValue> filteredList = cleanTransportData.stream()
            .filter(obj -> !"其他".equals(obj.getName()))
            .collect(Collectors.toList());
        return filteredList;
    }

    @Override
    public List<NameValue> getCleanTransportDataByTime(String startTime, String endTime) {
        List<NameValue> cleanTransportData = baseMapper.getCleanTransportDataByTime(startTime,endTime);
        String[] standardCategories = {"国六", "零排放", "国五及以下", "未登记", "其他"};
        if(null != cleanTransportData){
            for(String name : standardCategories){
                boolean flag = cleanTransportData.stream().anyMatch(item -> name.equals(item.getName()));
                if(!flag){
                    cleanTransportData.add(new NameValue(name,new BigDecimal(0)));
                }
            }
        }
        List<NameValue> filteredList = cleanTransportData.stream()
            .filter(obj -> !"其他".equals(obj.getName()))
            .collect(Collectors.toList());
        return filteredList;
    }

    @Override
    public List<NameValue> getTransportVolumeSum(String type) {
        List<NameValue> transportVolumeSum = baseMapper.getTransportVolumeSum(type);
        return transportVolumeSum;
    }

    @Override
    public List<NameValue> getTransportVolumeSumByTime(String startTime, String endTime) {
        List<NameValue> transportVolumeSumByTime = baseMapper.getTransportVolumeSumByTime(startTime, endTime);
        return transportVolumeSumByTime;
    }

    @Override
    public List<NameValue> getTransportVolumeSumEmission(String type) {
        List<NameValue> transportVolumeSumEmission = baseMapper.getTransportVolumeSumEmission(type);
        return transportVolumeSumEmission;
    }

    @Override
    public List<NameValue> getTransportVolumeSumEmissionByTime(String startTime, String endTime) {
        List<NameValue> transportVolumeSumEmissionByTime = baseMapper.getTransportVolumeSumEmissionByTime(startTime, endTime);
        return transportVolumeSumEmissionByTime;
    }

    private LambdaQueryWrapper<LowTransport> buildQueryWrapper(LowTransportBo bo) {
        LambdaQueryWrapper<LowTransport> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
          lqw.eq(bo.getEmissionStandard() != null, LowTransport::getEmissionStandard, bo.getEmissionStandard());
         lqw.like(StringUtils.isNotBlank(bo.getLicensePlate()), LowTransport::getLicensePlate, bo.getLicensePlate());
        lqw.eq(bo.getGoodsName() != null, LowTransport::getGoodsName, bo.getGoodsName());
        if (bo.getSearchStartTime() != null && bo.getSearchEndTime() != null) {
            lqw.and(wrapper -> wrapper
                    .ge(LowTransport::getEnterFactoryTime, bo.getSearchStartTime())
                    .le(LowTransport::getEnterFactoryTime, bo.getSearchEndTime())
                     .or()
                    .ge(LowTransport::getLeaveFactoryTime, bo.getSearchStartTime())
                    .le(LowTransport::getLeaveFactoryTime, bo.getSearchEndTime())
            );
        } else if (bo.getSearchStartTime() != null) {
            lqw.and(wrapper -> wrapper
                    .ge(LowTransport::getEnterFactoryTime, bo.getSearchStartTime())
                    .or()
                    .ge(LowTransport::getLeaveFactoryTime, bo.getSearchStartTime())
            );
        } else if (bo.getSearchEndTime() != null) {
            lqw.and(wrapper -> wrapper
                    .le(LowTransport::getEnterFactoryTime, bo.getSearchEndTime())
                    .or()
                    .le(LowTransport::getLeaveFactoryTime, bo.getSearchEndTime())
            );
        }
        lqw.orderByAsc(LowTransport::getId);
        return lqw;
    }

    private void validEntityBeforeSave(LowTransport entity) {
        LowTransport mod;
        if(null != entity.getEnterFactoryTime() && null != entity.getLeaveFactoryTime()){
            mod = baseMapper.selectOne(
                Wrappers.<LowTransport>query().lambda()
                    .eq(LowTransport::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(LowTransport::getLicensePlate, entity.getLicensePlate())
                    .eq(LowTransport::getEnterFactoryTime, entity.getEnterFactoryTime())
                    .eq(LowTransport::getLeaveFactoryTime, entity.getLeaveFactoryTime())
            );
        }else {
            mod = baseMapper.selectOne(
                Wrappers.<LowTransport>query().lambda()
                    .eq(LowTransport::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(LowTransport::getLicensePlate, entity.getLicensePlate())
                    .eq(LowTransport::getEnterFactoryTime, entity.getEnterFactoryTime())
            );
        }

        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同数据");
        }
    }
}
