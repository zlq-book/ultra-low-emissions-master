package com.park.biz.service.drain.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.DrainPumpStationArchivesBo;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainPumpStationArchives;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.drain.DrainPumpStationArchivesVo;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.mapper.DrainPumpStationArchivesMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.drain.IDrainPumpStationArchivesService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.enums.patrol.PatrolTaskPointStatusEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.BizNoUtil;
import com.park.common.utils.StringUtils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 智慧排水-泵站档案Service业务层处理
 *
 * @author yz
 * @date 2022-01-05
 */
@Service
@RequiredArgsConstructor
public class DrainPumpStationArchivesServiceImpl
    extends ServicePlusImpl<DrainPumpStationArchivesMapper, DrainPumpStationArchives, DrainPumpStationArchivesVo>
    implements IDrainPumpStationArchivesService {

    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;

    @Override
    public DrainPumpStationArchivesVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<DrainPumpStationArchivesVo> queryPageList(DrainPumpStationArchivesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainPumpStationArchives> lqw = buildQueryWrapper(bo);
        Page<DrainPumpStationArchivesVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<DrainPumpStationArchivesVo> queryList(DrainPumpStationArchivesBo bo) {
        LambdaQueryWrapper<DrainPumpStationArchives> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<DrainPumpStationArchives> allList(DrainPumpStationArchivesBo bo) {
        LambdaQueryWrapper<DrainPumpStationArchives> lqw = buildQueryWrapper(bo);
        return list(lqw);
    }

    private LambdaQueryWrapper<DrainPumpStationArchives> buildQueryWrapper(DrainPumpStationArchivesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DrainPumpStationArchives> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, DrainPumpStationArchives::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(DrainPumpStationArchives::getPumpStationSerial, bo.getSearchValue())
                .or().like(DrainPumpStationArchives::getPumpStationName, bo.getSearchValue())
            );
        }
        lqw.like(StringUtils.isNotBlank(bo.getPumpStationName()), DrainPumpStationArchives::getPumpStationName,
            bo.getPumpStationName());
        lqw.eq(bo.getPumpStationType() != null, DrainPumpStationArchives::getPumpStationType, bo.getPumpStationType());
        lqw.eq(bo.getWaterPumpCount() != null, DrainPumpStationArchives::getWaterPumpCount, bo.getWaterPumpCount());
        lqw.eq(StringUtils.isNotBlank(bo.getWaterPumpType()), DrainPumpStationArchives::getWaterPumpType,
            bo.getWaterPumpType());
        lqw.eq(bo.getLon() != null, DrainPumpStationArchives::getLon, bo.getLon());
        lqw.eq(bo.getLat() != null, DrainPumpStationArchives::getLat, bo.getLat());
        lqw.like(StringUtils.isNotBlank(bo.getLocationName()), DrainPumpStationArchives::getLocationName,
            bo.getLocationName());
        return lqw;
    }

    @Override
    public Boolean insertByBo(DrainPumpStationArchivesBo bo) {
        DrainPumpStationArchives add = BeanUtil.toBean(bo, DrainPumpStationArchives.class);
        //获取当前泵站数量
        DrainPumpStationArchives lastNo = baseMapper.selectLastNo();
        String pumpStationSerial = "";
        if(lastNo == null){
            pumpStationSerial = "ZHKB0001";
        }else {
            pumpStationSerial = BizNoUtil.getPumpStationArchiveNo(lastNo.getPumpStationSerial());
        }
        add.setPumpStationSerial(pumpStationSerial);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DrainPumpStationArchivesBo bo) {
        DrainPumpStationArchives update = BeanUtil.toBean(bo, DrainPumpStationArchives.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(DrainPumpStationArchives entity) {
        if (StringUtils.isBlank(entity.getPumpStationSerial())) {
            throw new ServiceException("编号不能为空");
        }
        DrainPumpStationArchives data = baseMapper.selectOne(
            Wrappers.<DrainPumpStationArchives>query().lambda()
                .eq(DrainPumpStationArchives::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainPumpStationArchives::getPumpStationSerial, entity.getPumpStationSerial())
        );
        if (data == null) {
            return;
        }
        if (entity.getId() == null) {
            //新增
            throw new ServiceException("档案" + entity.getPumpStationSerial() + "已存在");
        } else {
            //编辑
            DrainPumpStationArchives bean = baseMapper.selectById(entity.getId());
            if (!entity.getPumpStationSerial().equals(bean.getPumpStationSerial())) {
                throw new ServiceException("档案" + entity.getPumpStationSerial() + "已存在");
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
                        .eq(PatrolTaskPoint::getPointType, PointTypeEnum.BZ_ARCHIVE.getCode())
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
                        .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.PUMP_STATION_ARCHIVE.getCode())
                        .eq(DrainDeviceRelation::getTargetId, id)
                );
            });
        }
        return removeByIds(ids);
    }
}
