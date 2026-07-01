package com.park.biz.service.drain.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.biz.domain.bo.drain.DrainPipeNetworkArchivesBo;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainPipeNetworkArchives;
import com.park.biz.domain.entity.patrol.PatrolPlanPoint;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.drain.DrainPipeNetworkArchivesVo;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.mapper.DrainPipeNetworkArchivesMapper;
import com.park.biz.mapper.PatrolPlanPointMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.drain.IDrainPipeNetworkArchivesService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.enums.patrol.PatrolTaskPointStatusEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 智慧排水-管网档案Service业务层处理
 *
 * @author yz
 * @date 2022-01-05
 */
@Service
@RequiredArgsConstructor
public class DrainPipeNetworkArchivesServiceImpl
    extends ServicePlusImpl<DrainPipeNetworkArchivesMapper, DrainPipeNetworkArchives, DrainPipeNetworkArchivesVo>
    implements IDrainPipeNetworkArchivesService {

    private final DrainDeviceMapper drainDeviceMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;
    private final PatrolPlanPointMapper patrolPlanPointMapper;
    private final FlReportInfoMapper flReportInfoMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;

    @Override
    public DrainPipeNetworkArchivesVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<DrainPipeNetworkArchivesVo> queryPageList(DrainPipeNetworkArchivesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainPipeNetworkArchives> lqw = buildQueryWrapper(bo);
        Page<DrainPipeNetworkArchivesVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> convertToDrainPipeNetworkArchivesVo(vo));
        return TableDataInfo.build(result);
    }

    @Override
    public List<DrainPipeNetworkArchivesVo> queryList(DrainPipeNetworkArchivesBo bo) {
        LambdaQueryWrapper<DrainPipeNetworkArchives> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<DrainPipeNetworkArchives> allList(DrainPipeNetworkArchivesBo bo) {
        LambdaQueryWrapper<DrainPipeNetworkArchives> lqw = buildQueryWrapper(bo);
        return list(lqw);
    }

    private DrainPipeNetworkArchivesVo convertToDrainPipeNetworkArchivesVo(DrainPipeNetworkArchivesVo vo) {
        //监测点位
        List<DrainDeviceRelation> deviceList = drainDeviceRelationMapper.selectList(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.PIPE_ARCHIVE.getCode())
                .eq(DrainDeviceRelation::getTargetId, vo.getId())
        );

        //维护次数
        Long patrolCount = patrolPlanPointMapper.selectCount(
            Wrappers.<PatrolPlanPoint>query().lambda()
                .eq(PatrolPlanPoint::getDelFlag, DelFlagEnum.OK.getCode())
                .in(PatrolPlanPoint::getPointType,
                    Arrays.asList(PointTypeEnum.GW_WATER_ARCHIVE.getCode(),
                        PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode()))
                .eq(PatrolPlanPoint::getPointId, vo.getId())
        );

        //事件数量
        Long eventCount = flReportInfoMapper.selectCount(
            Wrappers.<FlReportInfo>query().lambda()
                .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode())
                .in(FlReportInfo::getPointType,
                    Arrays.asList(PointTypeEnum.GW_WATER_ARCHIVE.getCode(),
                        PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode()))
                .eq(FlReportInfo::getPointSerialNumber, vo.getPipeSerial())
        );
        //管网设备事件数量
        List<String> gwDevicePointNoList = deviceList.stream()
            .map(drainDevice -> {
                Long deviceId = drainDevice.getDeviceId();
                return drainDeviceMapper.selectById(deviceId).getDeviceSerial();
            })
            .collect(Collectors.toList());
        Long deviceEventCount = flReportInfoMapper.selectCount(
            Wrappers.<FlReportInfo>query().lambda()
                .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode())
                .in(CollectionUtil.isNotEmpty(gwDevicePointNoList), FlReportInfo::getPointSerialNumber,
                    gwDevicePointNoList)
        );

        vo.setDeviceCount((long) deviceList.size());
        vo.setPatrolCount(patrolCount);
        vo.setEventCount(eventCount + deviceEventCount);
        return vo;
    }

    private LambdaQueryWrapper<DrainPipeNetworkArchives> buildQueryWrapper(DrainPipeNetworkArchivesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DrainPipeNetworkArchives> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, DrainPipeNetworkArchives::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(DrainPipeNetworkArchives::getPipeSerial, bo.getSearchValue())
                .or().like(DrainPipeNetworkArchives::getPipeName, bo.getSearchValue())
            );
        }
        lqw.like(StringUtils.isNotBlank(bo.getPipeSerial()), DrainPipeNetworkArchives::getPipeSerial,
            bo.getPipeSerial());
        lqw.like(StringUtils.isNotBlank(bo.getPipeName()), DrainPipeNetworkArchives::getPipeName, bo.getPipeName());
        lqw.eq(bo.getPipeType() != null, DrainPipeNetworkArchives::getPipeType, bo.getPipeType());
        return lqw;
    }

    @Override
    public Boolean insertByBo(DrainPipeNetworkArchivesBo bo) {
        DrainPipeNetworkArchives add = BeanUtil.toBean(bo, DrainPipeNetworkArchives.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DrainPipeNetworkArchivesBo bo) {
        DrainPipeNetworkArchives update = BeanUtil.toBean(bo, DrainPipeNetworkArchives.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(DrainPipeNetworkArchives entity) {
        if (StringUtils.isBlank(entity.getPipeSerial())) {
            throw new ServiceException("编号不能为空");
        }
        DrainPipeNetworkArchives data = baseMapper.selectOne(
            Wrappers.<DrainPipeNetworkArchives>query().lambda()
                .eq(DrainPipeNetworkArchives::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainPipeNetworkArchives::getPipeSerial, entity.getPipeSerial())
        );
        if (data == null) {
            return;
        }
        if (entity.getId() == null) {
            //新增
            throw new ServiceException("档案" + entity.getPipeSerial() + "已存在");
        } else {
            //编辑
            DrainPipeNetworkArchives bean = baseMapper.selectById(entity.getId());
            if (!entity.getPipeSerial().equals(bean.getPipeSerial())) {
                throw new ServiceException("档案" + entity.getPipeSerial() + "已存在");
            }
        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            ids.forEach(id -> {
                // 判断该点位数据是否存在存在进行中的巡检任务点位
                List<PatrolTaskPoint> patrolTaskPointList = patrolTaskPointMapper.selectList(
                    Wrappers.<PatrolTaskPoint>query().lambda()
                        .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(PatrolTaskPoint::getPointId, id)
                        .in(PatrolTaskPoint::getPointType,
                            Arrays.asList(PointTypeEnum.GW_WATER_ARCHIVE.getCode(),
                                PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode()))
                        .in(PatrolTaskPoint::getPatrolTaskPointStatus,
                            Arrays.asList(PatrolTaskPointStatusEnum.NOT_PATROL.getCode(),
                                PatrolTaskPointStatusEnum.IN_PATROL.getCode()))
                );
                if (CollectionUtil.isNotEmpty(patrolTaskPointList)) {
                    throw new ServiceException("该点位存在进行中的巡检任务");
                }

                //删除关联设备
                drainDeviceRelationMapper.delete(
                    Wrappers.<DrainDeviceRelation>query().lambda()
                        .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.PIPE_ARCHIVE.getCode())
                        .eq(DrainDeviceRelation::getTargetId, id)
                );
            });
        }
        return removeByIds(ids);
    }
}
