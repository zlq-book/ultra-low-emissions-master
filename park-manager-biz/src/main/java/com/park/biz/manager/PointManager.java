package com.park.biz.manager;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyArea;
import com.park.biz.domain.entity.company.CompanyEpFacility;
import com.park.biz.domain.entity.drain.*;
import com.park.biz.domain.entity.patrol.PatrolCompany;
import com.park.biz.domain.vo.PointInfoVo;
import com.park.biz.domain.vo.PointVo;
import com.park.biz.domain.vo.company.CompanyEpFacilityVo;
import com.park.biz.domain.vo.company.CompanyVo;
import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.biz.domain.vo.drain.DrainPipeNetworkArchivesVo;
import com.park.biz.domain.vo.drain.DrainPumpStationArchivesVo;
import com.park.biz.domain.vo.drain.DrainRainSewageWellArchivesVo;
import com.park.biz.mapper.*;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.YesNoEnum;
import com.park.common.enums.device.DeviceStatusEnum;
import com.park.common.enums.device.PipeTypeEnum;
import com.park.common.enums.device.WellTypeEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.BeanCopyUtils;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @Description: 点位服务
 * @Author: park
 * @Date: 2022/1/27
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PointManager {

    private final DeviceManager deviceManager;

    private final CompanyMapper companyMapper;
    private final CompanyEpFacilityMapper companyEpFacilityMapper;
    private final DrainPipeNetworkArchivesMapper drainPipeNetworkArchivesMapper;
    private final DrainIntoRiverArchivesMapper drainIntoRiverArchivesMapper;
    private final DrainRainSewageWellArchivesMapper drainRainSewageWellArchivesMapper;
    private final DrainPumpStationArchivesMapper drainPumpStationArchivesMapper;
    private final DrainDeviceMapper drainDeviceMapper;
    private final PatrolCompanyMapper patrolCompanyMapper;
    private final CompanyAreaMapper companyAreaMapper;

    public PointVo convertToPointVo(Company point) {
        if (point == null) {
            return null;
        }
        PointVo vo = new PointVo();
        vo.setPointId(point.getId());
        vo.setPointType(PointTypeEnum.COMPANY.getCode());
        vo.setPointNo(point.getCompanyCreditCode());
        vo.setPointName(point.getCompanyName());
        vo.setPointLocation(point.getCompanyPosition());
        vo.setPointLongitude(StringUtils.isNotBlank(point.getCompanyLongitude()) ?
            new BigDecimal(point.getCompanyLongitude()) : null);
        vo.setPointLatitude(StringUtils.isNotBlank(point.getCompanyLatitude()) ?
            new BigDecimal(point.getCompanyLatitude()) : null);
        return vo;
    }

    public PointVo convertToPointVo(CompanyArea point) {
        if (point == null) {
            return null;
        }
        PointVo vo = new PointVo();
        vo.setPointId(point.getId());
        vo.setPointType(PointTypeEnum.COMPANY.getCode());
        vo.setPointNo(point.getAreaName());
        vo.setPointName(point.getAreaName());
        vo.setPointLocation(point.getAreaRange());
        return vo;
    }

    public PointVo convertToPointVo(CompanyEpFacility point) {
        if (point == null) {
            return null;
        }
        PointVo vo = new PointVo();
        vo.setPointId(point.getId());
        vo.setPointType(PointTypeEnum.EP_FACILITY.getCode());
        vo.setPointNo(point.getFacilityName());
        vo.setPointName(point.getFacilityName());
        vo.setPointLocation(point.getFacilityLocation());
        vo.setPointLongitude(point.getFacilityLongitude());
        vo.setPointLatitude(point.getFacilityLatitude());
        return vo;
    }

    public PointVo convertToPointVo(DrainPipeNetworkArchives point) {
        if (point == null) {
            return null;
        }
        PointVo pointVo = new PointVo();
        pointVo.setPointId(point.getId());
        if (PipeTypeEnum.WATER.getCode().equals(point.getPipeType())) {
            pointVo.setPointType(PointTypeEnum.GW_WATER_ARCHIVE.getCode());
        } else {
            pointVo.setPointType(PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode());
        }
        pointVo.setPointNo(point.getPipeSerial());
        pointVo.setPointName(point.getPipeName());
        pointVo.setPointLocation(point.getLocationName());
        pointVo.setPointLongitude(point.getLon());
        pointVo.setPointLatitude(point.getLat());
        pointVo.setPointLongitudeEnd(point.getLonEnd());
        pointVo.setPointLatitudeEnd(point.getLatEnd());
        return pointVo;
    }

    public PointVo convertToPointVo(DrainIntoRiverArchives point) {
        if (point == null) {
            return null;
        }
        PointVo pointVo = new PointVo();
        pointVo.setPointId(point.getId());
        pointVo.setPointType(PointTypeEnum.RHPK_ARCHIVE.getCode());
        pointVo.setPointNo(point.getDrainSerial());
        pointVo.setPointName(point.getDrainName());
        pointVo.setPointLocation(point.getDrainLocation());
        pointVo.setPointLongitude(point.getLon());
        pointVo.setPointLatitude(point.getLat());
        return pointVo;
    }

    public PointVo convertToPointVo(DrainRainSewageWellArchives point) {
        if (point == null) {
            return null;
        }
        PointVo pointVo = new PointVo();
        pointVo.setPointId(point.getId());
        if (WellTypeEnum.WATER.getCode().equals(point.getWellType())) {
            pointVo.setPointType(PointTypeEnum.YWJ_RAINWATER_ARCHIVE.getCode());
        } else {
            pointVo.setPointType(PointTypeEnum.YWJ_SEWAGE_ARCHIVE.getCode());
        }
        pointVo.setPointNo(point.getWellSerial());
        pointVo.setPointName(point.getWellName());
        pointVo.setPointLocation(point.getLocationName());
        pointVo.setPointLongitude(point.getLon());
        pointVo.setPointLatitude(point.getLat());
        return pointVo;
    }

    public PointVo convertToPointVo(DrainPumpStationArchives point) {
        if (point == null) {
            return null;
        }
        PointVo pointVo = new PointVo();
        pointVo.setPointId(point.getId());
        pointVo.setPointType(PointTypeEnum.BZ_ARCHIVE.getCode());
        pointVo.setPointNo(point.getPumpStationSerial());
        pointVo.setPointName(point.getPumpStationName());
        pointVo.setPointLocation(point.getLocationName());
        pointVo.setPointLongitude(point.getLon());
        pointVo.setPointLatitude(point.getLat());
        return pointVo;
    }

    public PointVo convertToPointVo(DrainDevice point) {
        if (point == null) {
            return null;
        }
        Integer pointType = PointTypeEnum.getPointTypeByDeviceType(point.getDeviceType());
        PointVo pointVo = new PointVo();
        pointVo.setPointId(point.getId());
        pointVo.setPointType(pointType);
        pointVo.setPointNo(point.getDeviceSerial());
        pointVo.setPointName(point.getDeviceName());
        pointVo.setPointLocation(point.getLocationName());
        pointVo.setPointLongitude(point.getLon());
        pointVo.setPointLatitude(point.getLat());
        if (DeviceStatusEnum.ALARM.getCode().equals(point.getDeviceStatus())) {
            pointVo.setPointIsAlarm(YesNoEnum.YES.getCode());
        } else {
            pointVo.setPointIsAlarm(YesNoEnum.NO.getCode());
        }
        return pointVo;
    }

    /**
     * 点位列表
     */
    public List<PointVo> pointListForMany(String pointTypeStr) {
        List<PointVo> voList = new ArrayList<>();
        if (StringUtils.isBlank(pointTypeStr)) {
            return voList;
        }
        List<Integer> pointTypeList = Stream.of(pointTypeStr.split(","))
            .map(type -> Integer.valueOf(type))
            .collect(Collectors.toList());
        if (pointTypeList == null || pointTypeList.size() == 0) {
            return voList;
        }
        pointTypeList.forEach(pointType -> voList.addAll(pointList(pointType)));
        return voList;
    }

    /**
     * 点位列表（分页筛选）
     */
    public TableDataInfo<PointVo> pointPageList(Integer pointType, String searchValue, Long patrolCompanyId,
        PageQuery pageQuery) {
        if (pointType == null) {
            return TableDataInfo.build();
        }
        //获取巡检公司信息
        PatrolCompany patrolCompany = patrolCompanyMapper.selectById(patrolCompanyId);
        if (patrolCompany == null) {
            throw new ServiceException("请选择有效巡检公司");
        }

        if (PointTypeEnum.EP_FACILITY.getCode().equals(pointType)) {
            Page<CompanyEpFacility> page =
                companyEpFacilityMapper.selectPage(pageQuery.build(),
                    Wrappers.<CompanyEpFacility>query().lambda()
                        .eq(CompanyEpFacility::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(CompanyEpFacility::getCompanyId, patrolCompany.getCompanyId())
                        .isNotNull(CompanyEpFacility::getFacilityLatitude)
                        .isNotNull(CompanyEpFacility::getFacilityLongitude)
                        .like(StringUtils.isNotBlank(searchValue), CompanyEpFacility::getCompanyName,
                            searchValue)
                );
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());
        } else if (PointTypeEnum.GW_WATER_ARCHIVE.getCode().equals(pointType)) {
            Page<DrainPipeNetworkArchives> page =
                drainPipeNetworkArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainPipeNetworkArchives>query().lambda()
                        .isNotNull(DrainPipeNetworkArchives::getLat)
                        .isNotNull(DrainPipeNetworkArchives::getLon)
                        .eq(DrainPipeNetworkArchives::getPipeType, PipeTypeEnum.WATER.getCode())
                        .like(StringUtils.isNotBlank(searchValue), DrainPipeNetworkArchives::getPipeName,
                            searchValue)
                        .or().like(StringUtils.isNotBlank(searchValue), DrainPipeNetworkArchives::getPipeSerial,
                            searchValue));
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());
        } else if (PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode().equals(pointType)) {
            Page<DrainPipeNetworkArchives> page =
                drainPipeNetworkArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainPipeNetworkArchives>query().lambda()
                        .isNotNull(DrainPipeNetworkArchives::getLat)
                        .isNotNull(DrainPipeNetworkArchives::getLon)
                        .eq(DrainPipeNetworkArchives::getPipeType, PipeTypeEnum.SEWAGE.getCode())
                        .like(StringUtils.isNotBlank(searchValue), DrainPipeNetworkArchives::getPipeName,
                            searchValue)
                        .or().like(StringUtils.isNotBlank(searchValue), DrainPipeNetworkArchives::getPipeSerial,
                            searchValue));
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());
        } else if (PointTypeEnum.RHPK_ARCHIVE.getCode().equals(pointType)) {
            Page<DrainIntoRiverArchives> page =
                drainIntoRiverArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainIntoRiverArchives>query().lambda()
                        .isNotNull(DrainIntoRiverArchives::getLat)
                        .isNotNull(DrainIntoRiverArchives::getLon)
                        .like(StringUtils.isNotBlank(searchValue), DrainIntoRiverArchives::getDrainName,
                            searchValue)
                        .or().like(StringUtils.isNotBlank(searchValue), DrainIntoRiverArchives::getDrainSerial,
                            searchValue));
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());
        } else if (PointTypeEnum.YWJ_RAINWATER_ARCHIVE.getCode().equals(pointType)) {
            Page<DrainRainSewageWellArchives> page =
                drainRainSewageWellArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainRainSewageWellArchives>query().lambda()
                        .isNotNull(DrainRainSewageWellArchives::getLat)
                        .isNotNull(DrainRainSewageWellArchives::getLon)
                        .eq(DrainRainSewageWellArchives::getWellType, WellTypeEnum.WATER.getCode())
                        .like(StringUtils.isNotBlank(searchValue), DrainRainSewageWellArchives::getWellName,
                            searchValue)
                        .or().like(StringUtils.isNotBlank(searchValue), DrainRainSewageWellArchives::getWellSerial,
                            searchValue));
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());

        } else if (PointTypeEnum.YWJ_SEWAGE_ARCHIVE.getCode().equals(pointType)) {
            Page<DrainRainSewageWellArchives> page =
                drainRainSewageWellArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainRainSewageWellArchives>query().lambda()
                        .isNotNull(DrainRainSewageWellArchives::getLat)
                        .isNotNull(DrainRainSewageWellArchives::getLon)
                        .eq(DrainRainSewageWellArchives::getWellType, WellTypeEnum.SEWAGE.getCode())
                        .like(StringUtils.isNotBlank(searchValue), DrainRainSewageWellArchives::getWellName,
                            searchValue)
                        .or().like(StringUtils.isNotBlank(searchValue), DrainRainSewageWellArchives::getWellSerial,
                            searchValue));
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());

        } else if (PointTypeEnum.BZ_ARCHIVE.getCode().equals(pointType)) {
            Page<DrainPumpStationArchives> page =
                drainPumpStationArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainPumpStationArchives>query().lambda()
                        .isNotNull(DrainPumpStationArchives::getLat)
                        .isNotNull(DrainPumpStationArchives::getLon)
                        .like(StringUtils.isNotBlank(searchValue), DrainPumpStationArchives::getPumpStationName,
                            searchValue)
                        .or()
                        .like(StringUtils.isNotBlank(searchValue), DrainPumpStationArchives::getPumpStationSerial,
                            searchValue));
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());
        } else {
            Integer deviceType = PointTypeEnum.getDeviceTypeByPointType(pointType);
            Page<DrainDevice> page =
                drainDeviceMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainDevice>query().lambda()
                        .isNotNull(DrainDevice::getLat)
                        .isNotNull(DrainDevice::getLon)
                        .eq(deviceType != null, DrainDevice::getDeviceType, deviceType)
                        .like(StringUtils.isNotBlank(searchValue), DrainDevice::getDeviceName, searchValue)
                        .or()
                        .like(StringUtils.isNotBlank(searchValue), DrainDevice::getDeviceSerial, searchValue)
                );
            List<PointVo> pointVoList = page.getRecords().stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return TableDataInfo.build(pointVoList, page.getTotal());
        }
    }

    /**
     * 点位列表
     */
    public List<PointVo> pointList(Integer pointType) {
        if (pointType == null) {
            return new ArrayList<>();
        }
        //        List<PointVo> cacheList = RedisUtils.getCacheList(Constants.POINT_LIST_KEY + pointType);
        //        if (CollectionUtil.isNotEmpty(cacheList)) {
        //            return cacheList;
        //        }
        if (PointTypeEnum.COMPANY.getCode().equals(pointType)) {
            List<PointVo> pointList = companyMapper.selectList(
                    Wrappers.<Company>query().lambda()
                        .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                        .isNotNull(Company::getCompanyLatitude)
                        .isNotNull(Company::getCompanyLongitude)
                ).stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
//            List<PointVo> pointList = companyAreaMapper.selectList(
//                Wrappers.<CompanyArea>query().lambda()
//            ).stream().map(point -> convertToPointVo(point)).collect(Collectors.toList());
            return pointList;
        } else if (PointTypeEnum.GW_WATER_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList =
                drainPipeNetworkArchivesMapper.selectPointList(PipeTypeEnum.WATER.getCode());
            return pointList;
        } else if (PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList =
                drainPipeNetworkArchivesMapper.selectPointList(PipeTypeEnum.SEWAGE.getCode());
            return pointList;
        } else if (PointTypeEnum.GW_LIFE_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList =
                drainPipeNetworkArchivesMapper.selectPointList(PipeTypeEnum.LIFE.getCode());
            return pointList;
        } else if (PointTypeEnum.GW_PRETREATMENT_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList =
                drainPipeNetworkArchivesMapper.selectPointList(PipeTypeEnum.PRETREATMENT.getCode());
            return pointList;
        } else if (PointTypeEnum.RHPK_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList = drainIntoRiverArchivesMapper.selectPointList();
            return pointList;
        } else if (PointTypeEnum.YWJ_RAINWATER_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList =
                drainRainSewageWellArchivesMapper.selectPointList(WellTypeEnum.WATER.getCode());
            return pointList;
        } else if (PointTypeEnum.YWJ_SEWAGE_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList =
                drainRainSewageWellArchivesMapper.selectPointList(WellTypeEnum.SEWAGE.getCode());
            return pointList;
        } else if (PointTypeEnum.YWJ_SEWAGE_LIFE_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList =
                drainRainSewageWellArchivesMapper.selectPointList(WellTypeEnum.SEWAGELIFE.getCode());
            return pointList;
        } else if (PointTypeEnum.BZ_ARCHIVE.getCode().equals(pointType)) {
            List<PointVo> pointList = drainPumpStationArchivesMapper.selectPointList();
            return pointList;
        } else {
            Integer deviceType = PointTypeEnum.getDeviceTypeByPointType(pointType);
            List<PointVo> pointList = drainDeviceMapper.selectList(
                    Wrappers.<DrainDevice>query().lambda()
                        .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(deviceType != null, DrainDevice::getDeviceType, deviceType)
                        .isNotNull(DrainDevice::getLat)
                        .isNotNull(DrainDevice::getLon)
                ).stream()
                .map(point -> convertToPointVo(point))
                .collect(Collectors.toList());
            return pointList;
        }
        //        RedisUtils.setCacheList(Constants.POINT_LIST_KEY + pointType, voList);
        //        RedisUtils.expire(Constants.POINT_LIST_KEY + pointType, 30 * 60);
    }

    /**
     * 点位详情
     *
     * @param pointId
     * @param pointType
     * @return
     */
    public PointInfoVo pointInfo(Long pointId, Integer pointType) {
        PointInfoVo vo = new PointInfoVo();

        PointVo pointVo = new PointVo();
        if (PointTypeEnum.COMPANY.getCode().equals(pointType)) {
            Company point = companyMapper.selectById(pointId);
            pointVo = convertToPointVo(point);
            vo.setCompanyVo(BeanCopyUtils.copy(point, CompanyVo.class));
        } else if (PointTypeEnum.EP_FACILITY.getCode().equals(pointType)) {
            CompanyEpFacility point = companyEpFacilityMapper.selectById(pointId);
            pointVo = convertToPointVo(point);
            vo.setCompanyEpFacilityVo(BeanCopyUtils.copy(point, CompanyEpFacilityVo.class));
        } else if (PointTypeEnum.GW_WATER_ARCHIVE.getCode().equals(pointType)
            || PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode().equals(pointType)) {
            DrainPipeNetworkArchives point = drainPipeNetworkArchivesMapper.selectById(pointId);
            pointVo = convertToPointVo(point);
            vo.setDrainPipeNetworkArchivesVo(BeanCopyUtils.copy(point, DrainPipeNetworkArchivesVo.class));
        } else if (PointTypeEnum.RHPK_ARCHIVE.getCode().equals(pointType)) {
            DrainIntoRiverArchives point = drainIntoRiverArchivesMapper.selectById(pointId);
            pointVo = convertToPointVo(point);
            DrainIntoRiverArchivesVo drainIntoRiverArchivesVo = BeanCopyUtils.copy(point,
                DrainIntoRiverArchivesVo.class);
            if (drainIntoRiverArchivesVo.getDrainCompanyId() != null) {
                Company company = companyMapper.selectById(drainIntoRiverArchivesVo.getDrainCompanyId());
                if (company != null) {
                    drainIntoRiverArchivesVo.setDrainCompany(company.getCompanyName());
                }
            }
            vo.setDrainIntoRiverArchivesVo(drainIntoRiverArchivesVo);
        } else if (PointTypeEnum.YWJ_RAINWATER_ARCHIVE.getCode().equals(pointType)
            || PointTypeEnum.YWJ_SEWAGE_ARCHIVE.getCode().equals(pointType)
            || PointTypeEnum.YWJ_SEWAGE_LIFE_ARCHIVE.getCode().equals(pointType)) {
            DrainRainSewageWellArchives point = drainRainSewageWellArchivesMapper.selectById(pointId);
            pointVo = convertToPointVo(point);
            vo.setDrainRainSewageWellArchivesVo(BeanCopyUtils.copy(point, DrainRainSewageWellArchivesVo.class));
        } else if (PointTypeEnum.BZ_ARCHIVE.getCode().equals(pointType)) {
            DrainPumpStationArchives point = drainPumpStationArchivesMapper.selectById(pointId);
            pointVo = convertToPointVo(point);
            vo.setDrainPumpStationArchivesVo(BeanCopyUtils.copy(point, DrainPumpStationArchivesVo.class));
        } else {
            DrainDevice point = drainDeviceMapper.selectById(pointId);
            pointVo = convertToPointVo(point);
            vo.setDrainDeviceVo(deviceManager.convertToDrainDeviceVo(point));
        }

        vo.setPointId(pointVo.getPointId());
        vo.setPointType(pointVo.getPointType());
        vo.setPointNo(pointVo.getPointNo());
        vo.setPointName(pointVo.getPointName());
        vo.setPointLocation(pointVo.getPointLocation());
        vo.setPointLongitude(pointVo.getPointLongitude());
        vo.setPointLatitude(pointVo.getPointLatitude());
        vo.setPointLongitudeEnd(pointVo.getPointLongitudeEnd());
        vo.setPointLatitudeEnd(pointVo.getPointLatitudeEnd());
        vo.setPointIsAlarm(pointVo.getPointIsAlarm());

        return vo;
    }

    /**
     * 点位详情
     *
     * @return
     */
    public PointInfoVo pointInfo(String pointNo, Integer pointType) {
        PointInfoVo vo = new PointInfoVo();

        PointVo pointVo = new PointVo();
        if (PointTypeEnum.GW_WATER_ARCHIVE.getCode().equals(pointType)
            || PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode().equals(pointType)) {
            DrainPipeNetworkArchives point = drainPipeNetworkArchivesMapper.selectOne(
                Wrappers.<DrainPipeNetworkArchives>query().lambda()
                    .eq(DrainPipeNetworkArchives::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainPipeNetworkArchives::getPipeSerial, pointNo)
            );
            pointVo = convertToPointVo(point);
            vo.setDrainPipeNetworkArchivesVo(BeanCopyUtils.copy(point, DrainPipeNetworkArchivesVo.class));
        } else if (PointTypeEnum.RHPK_ARCHIVE.getCode().equals(pointType)) {
            DrainIntoRiverArchives point = drainIntoRiverArchivesMapper.selectOne(
                Wrappers.<DrainIntoRiverArchives>query().lambda()
                    .eq(DrainIntoRiverArchives::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainIntoRiverArchives::getDrainSerial, pointNo)
            );
            pointVo = convertToPointVo(point);
            DrainIntoRiverArchivesVo drainIntoRiverArchivesVo = BeanCopyUtils.copy(point,
                DrainIntoRiverArchivesVo.class);
            if (drainIntoRiverArchivesVo.getDrainCompanyId() != null) {
                Company company = companyMapper.selectById(drainIntoRiverArchivesVo.getDrainCompanyId());
                if (company != null) {
                    drainIntoRiverArchivesVo.setDrainCompany(company.getCompanyName());
                }
            }
            vo.setDrainIntoRiverArchivesVo(drainIntoRiverArchivesVo);
        } else if (PointTypeEnum.YWJ_RAINWATER_ARCHIVE.getCode().equals(pointType)
            || PointTypeEnum.YWJ_SEWAGE_ARCHIVE.getCode().equals(pointType)) {
            DrainRainSewageWellArchives point = drainRainSewageWellArchivesMapper.selectOne(
                Wrappers.<DrainRainSewageWellArchives>query().lambda()
                    .eq(DrainRainSewageWellArchives::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainRainSewageWellArchives::getWellSerial, pointNo)
            );
            pointVo = convertToPointVo(point);
            vo.setDrainRainSewageWellArchivesVo(BeanCopyUtils.copy(point, DrainRainSewageWellArchivesVo.class));
        } else if (PointTypeEnum.BZ_ARCHIVE.getCode().equals(pointType)) {
            DrainPumpStationArchives point = drainPumpStationArchivesMapper.selectOne(
                Wrappers.<DrainPumpStationArchives>query().lambda()
                    .eq(DrainPumpStationArchives::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainPumpStationArchives::getPumpStationSerial, pointNo)
            );
            pointVo = convertToPointVo(point);
            vo.setDrainPumpStationArchivesVo(BeanCopyUtils.copy(point, DrainPumpStationArchivesVo.class));
        } else {
            DrainDevice point = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDevice::getDeviceSerial, pointNo)
            );
            pointVo = convertToPointVo(point);
            vo.setDrainDeviceVo(deviceManager.convertToDrainDeviceVo(point));
        }

        vo.setPointId(pointVo.getPointId());
        vo.setPointType(pointVo.getPointType());
        vo.setPointNo(pointVo.getPointNo());
        vo.setPointName(pointVo.getPointName());
        vo.setPointLocation(pointVo.getPointLocation());
        vo.setPointLongitude(pointVo.getPointLongitude());
        vo.setPointLatitude(pointVo.getPointLatitude());
        vo.setPointLongitudeEnd(pointVo.getPointLongitudeEnd());
        vo.setPointLatitudeEnd(pointVo.getPointLatitudeEnd());
        vo.setPointIsAlarm(pointVo.getPointIsAlarm());

        return vo;
    }

}
