package com.park.biz.manager;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.mobile.ArchiveListBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.DrainIntoRiverArchives;
import com.park.biz.domain.entity.drain.DrainPipeNetworkArchives;
import com.park.biz.domain.entity.drain.DrainPumpStationArchives;
import com.park.biz.domain.entity.drain.DrainRainSewageWellArchives;
import com.park.biz.domain.vo.ArchiveVo;
import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.biz.domain.vo.drain.DrainPipeNetworkArchivesVo;
import com.park.biz.domain.vo.drain.DrainPumpStationArchivesVo;
import com.park.biz.domain.vo.drain.DrainRainSewageWellArchivesVo;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.DrainIntoRiverArchivesMapper;
import com.park.biz.mapper.DrainPipeNetworkArchivesMapper;
import com.park.biz.mapper.DrainPumpStationArchivesMapper;
import com.park.biz.mapper.DrainRainSewageWellArchivesMapper;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.ArchiveTypeEnum;
import com.park.common.enums.DelFlagEnum;
import com.park.common.utils.BeanCopyUtils;
import com.park.common.utils.StringUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 档案服务
 * @Author: park
 * @Date: 2022/1/27
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ArchiveManager {

    private final CompanyMapper companyMapper;
    private final DrainPipeNetworkArchivesMapper drainPipeNetworkArchivesMapper;
    private final DrainIntoRiverArchivesMapper drainIntoRiverArchivesMapper;
    private final DrainRainSewageWellArchivesMapper drainRainSewageWellArchivesMapper;
    private final DrainPumpStationArchivesMapper drainPumpStationArchivesMapper;

    public ArchiveVo convertToArchiveVo(DrainPipeNetworkArchives archive) {
        ArchiveVo archiveVo = new ArchiveVo();
        archiveVo.setArchiveId(archive.getId());
        archiveVo.setArchiveType(ArchiveTypeEnum.PIPE_ARCHIVE.getCode());
        archiveVo.setPipeType(archive.getPipeType());
        archiveVo.setArchiveNo(archive.getPipeSerial());
        archiveVo.setArchiveName(archive.getPipeName());
        archiveVo.setArchiveLocation(archive.getLocationName());
        return archiveVo;
    }

    public ArchiveVo convertToArchiveVo(DrainIntoRiverArchives archive) {
        ArchiveVo archiveVo = new ArchiveVo();
        archiveVo.setArchiveId(archive.getId());
        archiveVo.setArchiveType(ArchiveTypeEnum.RIVER_ARCHIVE.getCode());
        archiveVo.setDrainType(archive.getDrainType());
        archiveVo.setArchiveNo(archive.getDrainSerial());
        archiveVo.setArchiveName(archive.getDrainName());
        archiveVo.setArchiveLocation(archive.getDrainLocation());
        return archiveVo;
    }

    public ArchiveVo convertToArchiveVo(DrainRainSewageWellArchives archive) {
        ArchiveVo archiveVo = new ArchiveVo();
        archiveVo.setArchiveId(archive.getId());
        archiveVo.setArchiveType(ArchiveTypeEnum.SEWAGE_WELL_ARCHIVE.getCode());
        archiveVo.setWellType(archive.getWellType());
        archiveVo.setArchiveNo(archive.getWellSerial());
        archiveVo.setArchiveName(archive.getWellName());
        archiveVo.setArchiveLocation(archive.getLocationName());
        return archiveVo;
    }

    public ArchiveVo convertToArchiveVo(DrainPumpStationArchives archive) {
        ArchiveVo archiveVo = new ArchiveVo();
        archiveVo.setArchiveId(archive.getId());
        archiveVo.setArchiveType(ArchiveTypeEnum.PUMP_STATION_ARCHIVE.getCode());
        archiveVo.setPumpStationType(archive.getPumpStationType());
        archiveVo.setArchiveNo(archive.getPumpStationSerial());
        archiveVo.setArchiveName(archive.getPumpStationName());
        archiveVo.setArchiveLocation(archive.getLocationName());
        return archiveVo;
    }

    /**
     * 档案列表
     */
    public TableDataInfo<ArchiveVo> archivePageList(ArchiveListBo bo, PageQuery pageQuery) {
        if (ArchiveTypeEnum.PIPE_ARCHIVE.getCode().equals(bo.getArchiveType())) {
            //管网档案
            Page<DrainPipeNetworkArchives> page =
                drainPipeNetworkArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainPipeNetworkArchives>query().lambda()
                        .eq(DrainPipeNetworkArchives::getDelFlag, DelFlagEnum.OK.getCode())
                        .and(StringUtils.isNotBlank(bo.getSearchValue()), wrapper ->
                            wrapper.like(DrainPipeNetworkArchives::getPipeSerial, bo.getSearchValue())
                                .or().like(DrainPipeNetworkArchives::getPipeName, bo.getSearchValue()))
                );
            List<ArchiveVo> archiveVoList = page.getRecords().stream()
                .map(archive -> convertToArchiveVo(archive))
                .collect(Collectors.toList());
            return TableDataInfo.build(archiveVoList, page.getTotal());
        } else if (ArchiveTypeEnum.RIVER_ARCHIVE.getCode().equals(bo.getArchiveType())) {
            //入河排口档案
            Page<DrainIntoRiverArchives> page =
                drainIntoRiverArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainIntoRiverArchives>query().lambda()
                        .eq(DrainIntoRiverArchives::getDelFlag, DelFlagEnum.OK.getCode())
                        .and(StringUtils.isNotBlank(bo.getSearchValue()), wrapper ->
                            wrapper.like(DrainIntoRiverArchives::getDrainSerial, bo.getSearchValue())
                                .or().like(DrainIntoRiverArchives::getDrainName, bo.getSearchValue()))
                );
            List<ArchiveVo> archiveVoList = page.getRecords().stream()
                .map(archive -> convertToArchiveVo(archive))
                .collect(Collectors.toList());
            return TableDataInfo.build(archiveVoList, page.getTotal());
        } else if (ArchiveTypeEnum.SEWAGE_WELL_ARCHIVE.getCode().equals(bo.getArchiveType())) {
            //雨污井档案
            Page<DrainRainSewageWellArchives> page =
                drainRainSewageWellArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainRainSewageWellArchives>query().lambda()
                        .eq(DrainRainSewageWellArchives::getDelFlag, DelFlagEnum.OK.getCode())
                        .and(StringUtils.isNotBlank(bo.getSearchValue()), wrapper ->
                            wrapper.like(DrainRainSewageWellArchives::getWellSerial, bo.getSearchValue())
                                .or().like(DrainRainSewageWellArchives::getWellName, bo.getSearchValue()))
                );
            List<ArchiveVo> archiveVoList = page.getRecords().stream()
                .map(archive -> convertToArchiveVo(archive))
                .collect(Collectors.toList());
            return TableDataInfo.build(archiveVoList, page.getTotal());
        } else if (ArchiveTypeEnum.PUMP_STATION_ARCHIVE.getCode().equals(bo.getArchiveType())) {
            //泵站档案
            Page<DrainPumpStationArchives> page =
                drainPumpStationArchivesMapper.selectPage(pageQuery.build(),
                    Wrappers.<DrainPumpStationArchives>query().lambda()
                        .eq(DrainPumpStationArchives::getDelFlag, DelFlagEnum.OK.getCode())
                        .and(StringUtils.isNotBlank(bo.getSearchValue()), wrapper ->
                            wrapper.like(DrainPumpStationArchives::getPumpStationSerial, bo.getSearchValue())
                                .or().like(DrainPumpStationArchives::getPumpStationName, bo.getSearchValue()))
                );
            List<ArchiveVo> archiveVoList = page.getRecords().stream()
                .map(archive -> convertToArchiveVo(archive))
                .collect(Collectors.toList());
            return TableDataInfo.build(archiveVoList, page.getTotal());
        }
        return null;
    }

    /**
     * 档案详情
     */
    public ArchiveVo archiveInfo(Long archiveId, Integer archiveType) {
        ArchiveVo vo = new ArchiveVo();

        if (ArchiveTypeEnum.PIPE_ARCHIVE.getCode().equals(archiveType)) {
            DrainPipeNetworkArchives archive = drainPipeNetworkArchivesMapper.selectById(archiveId);
            vo = convertToArchiveVo(archive);
            vo.setDrainPipeNetworkArchivesVo(BeanCopyUtils.copy(archive, DrainPipeNetworkArchivesVo.class));
        } else if (ArchiveTypeEnum.RIVER_ARCHIVE.getCode().equals(archiveType)) {
            DrainIntoRiverArchives archive = drainIntoRiverArchivesMapper.selectById(archiveId);
            vo = convertToArchiveVo(archive);
            DrainIntoRiverArchivesVo drainIntoRiverArchivesVo = BeanCopyUtils.copy(archive,
                DrainIntoRiverArchivesVo.class);
            if (drainIntoRiverArchivesVo.getDrainCompanyId() != null) {
                Company company = companyMapper.selectById(drainIntoRiverArchivesVo.getDrainCompanyId());
                if (company != null) {
                    drainIntoRiverArchivesVo.setDrainCompany(company.getCompanyName());
                }
            }
            vo.setDrainIntoRiverArchivesVo(drainIntoRiverArchivesVo);
        } else if (ArchiveTypeEnum.SEWAGE_WELL_ARCHIVE.getCode().equals(archiveType)) {
            DrainRainSewageWellArchives archive = drainRainSewageWellArchivesMapper.selectById(archiveId);
            vo = convertToArchiveVo(archive);
            vo.setDrainRainSewageWellArchivesVo(BeanCopyUtils.copy(archive, DrainRainSewageWellArchivesVo.class));
        } else if (ArchiveTypeEnum.PUMP_STATION_ARCHIVE.getCode().equals(archiveType)) {
            DrainPumpStationArchives archive = drainPumpStationArchivesMapper.selectById(archiveId);
            vo = convertToArchiveVo(archive);
            vo.setDrainPumpStationArchivesVo(BeanCopyUtils.copy(archive, DrainPumpStationArchivesVo.class));
        }
        return vo;
    }

}
