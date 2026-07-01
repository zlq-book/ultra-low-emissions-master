package com.park.biz.service.drain.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.DrainRainSewageWellArchivesBo;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainRainSewageWellArchives;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.drain.DrainRainSewageWellArchivesVo;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.mapper.DrainRainSewageWellArchivesMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.drain.IDrainRainSewageWellArchivesService;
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
 * 智慧排水-雨污井档案Service业务层处理
 *
 * @author yz
 * @date 2022-01-05
 */
@Service
@RequiredArgsConstructor
public class DrainRainSewageWellArchivesServiceImpl extends
    ServicePlusImpl<DrainRainSewageWellArchivesMapper, DrainRainSewageWellArchives, DrainRainSewageWellArchivesVo>
    implements IDrainRainSewageWellArchivesService {

    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;

    @Override
    public DrainRainSewageWellArchivesVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<DrainRainSewageWellArchivesVo> queryPageList(DrainRainSewageWellArchivesBo bo,
        PageQuery pageQuery) {
        LambdaQueryWrapper<DrainRainSewageWellArchives> lqw = buildQueryWrapper(bo);
        Page<DrainRainSewageWellArchivesVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<DrainRainSewageWellArchivesVo> queryList(DrainRainSewageWellArchivesBo bo) {
        LambdaQueryWrapper<DrainRainSewageWellArchives> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<DrainRainSewageWellArchives> allList(DrainRainSewageWellArchivesBo bo) {
        LambdaQueryWrapper<DrainRainSewageWellArchives> lqw = buildQueryWrapper(bo);
        return list(lqw);
    }

    private LambdaQueryWrapper<DrainRainSewageWellArchives> buildQueryWrapper(DrainRainSewageWellArchivesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DrainRainSewageWellArchives> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, DrainRainSewageWellArchives::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(DrainRainSewageWellArchives::getWellSerial, bo.getSearchValue())
                .or().like(DrainRainSewageWellArchives::getWellName, bo.getSearchValue())
                .or().like(DrainRainSewageWellArchives::getWellMaterial, bo.getSearchValue())
            );
        }
        lqw.like(StringUtils.isNotBlank(bo.getWellName()), DrainRainSewageWellArchives::getWellName, bo.getWellName());
        lqw.eq(bo.getWellType() != null, DrainRainSewageWellArchives::getWellType, bo.getWellType());
        lqw.eq(StringUtils.isNotBlank(bo.getWellMaterial()), DrainRainSewageWellArchives::getWellMaterial,
            bo.getWellMaterial());
        lqw.eq(bo.getLon() != null, DrainRainSewageWellArchives::getLon, bo.getLon());
        lqw.eq(bo.getLat() != null, DrainRainSewageWellArchives::getLat, bo.getLat());
        lqw.like(StringUtils.isNotBlank(bo.getLocationName()), DrainRainSewageWellArchives::getLocationName,
            bo.getLocationName());
        return lqw;
    }

    @Override
    public Boolean insertByBo(DrainRainSewageWellArchivesBo bo) {
        DrainRainSewageWellArchives add = BeanUtil.toBean(bo, DrainRainSewageWellArchives.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DrainRainSewageWellArchivesBo bo) {
        DrainRainSewageWellArchives update = BeanUtil.toBean(bo, DrainRainSewageWellArchives.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(DrainRainSewageWellArchives entity) {
        if (StringUtils.isBlank(entity.getWellSerial())) {
            throw new ServiceException("编号不能为空");
        }
        DrainRainSewageWellArchives data = baseMapper.selectOne(
            Wrappers.<DrainRainSewageWellArchives>query().lambda()
                .eq(DrainRainSewageWellArchives::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainRainSewageWellArchives::getWellSerial, entity.getWellSerial())
        );
        if (data == null) {
            return;
        }
        if (entity.getId() == null) {
            //新增
            throw new ServiceException("档案" + entity.getWellSerial() + "已存在");
        } else {
            //编辑
            DrainRainSewageWellArchives bean = baseMapper.selectById(entity.getId());
            if (!entity.getWellSerial().equals(bean.getWellSerial())) {
                throw new ServiceException("档案" + entity.getWellSerial() + "已存在");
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
                            Arrays.asList(PointTypeEnum.YWJ_RAINWATER_ARCHIVE.getCode(),
                                PointTypeEnum.YWJ_SEWAGE_ARCHIVE.getCode()))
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
                        .eq(DrainDeviceRelation::getRelationType,
                            DeviceRelationTypeEnum.RAIN_SEWAGE_WELL_ARCHIVE.getCode())
                        .eq(DrainDeviceRelation::getTargetId, id)
                );
            });
        }
        return removeByIds(ids);
    }
}
