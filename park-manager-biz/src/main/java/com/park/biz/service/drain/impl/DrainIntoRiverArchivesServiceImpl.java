package com.park.biz.service.drain.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.DrainIntoRiverArchivesBo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainIntoRiverArchives;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.mapper.DrainIntoRiverArchivesMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.drain.IDrainIntoRiverArchivesService;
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
 * 智慧排水-入河排口档案Service业务层处理
 *
 * @author yz
 * @date 2022-01-05
 */
@Service
@RequiredArgsConstructor
public class DrainIntoRiverArchivesServiceImpl
    extends ServicePlusImpl<DrainIntoRiverArchivesMapper, DrainIntoRiverArchives, DrainIntoRiverArchivesVo>
    implements IDrainIntoRiverArchivesService {

    private final CompanyMapper companyMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;

    @Override
    public DrainIntoRiverArchivesVo queryById(Long id) {
        DrainIntoRiverArchivesVo vo = getVoById(id);
        return convertToVo(vo);
    }

    private DrainIntoRiverArchivesVo convertToVo(DrainIntoRiverArchivesVo vo) {
        if (vo.getDrainCompanyId() != null) {
            Company company = companyMapper.selectById(vo.getDrainCompanyId());
            vo.setDrainCompany(company != null ? company.getCompanyName() : null);
        }
        return vo;
    }

    @Override
    public TableDataInfo<DrainIntoRiverArchivesVo> queryPageList(DrainIntoRiverArchivesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainIntoRiverArchives> lqw = buildQueryWrapper(bo);
        Page<DrainIntoRiverArchivesVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(vo -> convertToVo(vo));
        return TableDataInfo.build(result);
    }

    @Override
    public List<DrainIntoRiverArchivesVo> queryList(DrainIntoRiverArchivesBo bo) {
        LambdaQueryWrapper<DrainIntoRiverArchives> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<DrainIntoRiverArchives> allList(DrainIntoRiverArchivesBo bo) {
        LambdaQueryWrapper<DrainIntoRiverArchives> lqw = buildQueryWrapper(bo);
        return list(lqw);
    }

    private LambdaQueryWrapper<DrainIntoRiverArchives> buildQueryWrapper(DrainIntoRiverArchivesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DrainIntoRiverArchives> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, DrainIntoRiverArchives::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(DrainIntoRiverArchives::getDrainName, bo.getSearchValue())
                .or().like(DrainIntoRiverArchives::getDrainCompany, bo.getSearchValue())
                .or().like(DrainIntoRiverArchives::getDrainRiverName, bo.getSearchValue())
            );
        }
        lqw.eq(StringUtils.isNotBlank(bo.getDrainSerial()), DrainIntoRiverArchives::getDrainSerial,
            bo.getDrainSerial());
        lqw.like(StringUtils.isNotBlank(bo.getDrainName()), DrainIntoRiverArchives::getDrainName, bo.getDrainName());
        lqw.like(StringUtils.isNotBlank(bo.getDrainCompany()), DrainIntoRiverArchives::getDrainCompany,
            bo.getDrainCompany());
        lqw.eq(bo.getDrainType() != null, DrainIntoRiverArchives::getDrainType, bo.getDrainType());
        lqw.like(StringUtils.isNotBlank(bo.getDrainLocation()), DrainIntoRiverArchives::getDrainLocation,
            bo.getDrainLocation());
        lqw.like(StringUtils.isNotBlank(bo.getDrainRiverName()), DrainIntoRiverArchives::getDrainRiverName,
            bo.getDrainRiverName());
        lqw.eq(bo.getDrainEmissionType() != null, DrainIntoRiverArchives::getDrainEmissionType,
            bo.getDrainEmissionType());
        lqw.eq(StringUtils.isNotBlank(bo.getRiverLength()), DrainIntoRiverArchives::getRiverLength,
            bo.getRiverLength());
        lqw.eq(StringUtils.isNotBlank(bo.getRiverManagerPhone()), DrainIntoRiverArchives::getRiverManagerPhone,
            bo.getRiverManagerPhone());
        lqw.eq(bo.getIntoRiverType() != null, DrainIntoRiverArchives::getIntoRiverType, bo.getIntoRiverType());
        lqw.eq(StringUtils.isNotBlank(bo.getDrainPhoto()), DrainIntoRiverArchives::getDrainPhoto, bo.getDrainPhoto());
        lqw.eq(bo.getMonitorType() != null, DrainIntoRiverArchives::getMonitorType, bo.getMonitorType());
        lqw.eq(bo.getLon() != null, DrainIntoRiverArchives::getLon, bo.getLon());
        lqw.eq(bo.getLat() != null, DrainIntoRiverArchives::getLat, bo.getLat());
        return lqw;
    }

    @Override
    public Boolean insertByBo(DrainIntoRiverArchivesBo bo) {
        DrainIntoRiverArchives add = BeanUtil.toBean(bo, DrainIntoRiverArchives.class);
        validEntityBeforeSave(add);
        //填充企业信息
        if (bo.getDrainCompanyId() == null && StringUtils.isNotBlank(bo.getCompanyCreditCode())) {
            Company company = companyMapper.selectOne(
                Wrappers.<Company>query().lambda()
                    .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(Company::getCompanyCreditCode, bo.getCompanyCreditCode())
            );
            if (company != null) {
                add.setDrainCompanyId(company.getId());
                add.setDrainCompany(company.getCompanyName());
            }
        }
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DrainIntoRiverArchivesBo bo) {
        DrainIntoRiverArchives update = BeanUtil.toBean(bo, DrainIntoRiverArchives.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(DrainIntoRiverArchives entity) {
        if (StringUtils.isBlank(entity.getDrainSerial())) {
            throw new ServiceException("编号不能为空");
        }
        DrainIntoRiverArchives data = baseMapper.selectOne(
            Wrappers.<DrainIntoRiverArchives>query().lambda()
                .eq(DrainIntoRiverArchives::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainIntoRiverArchives::getDrainSerial, entity.getDrainSerial())
        );
        if (data == null) {
            return;
        }
        if (entity.getId() == null) {
            //新增
            throw new ServiceException("档案" + entity.getDrainSerial() + "已存在");
        } else {
            //编辑
            DrainIntoRiverArchives bean = baseMapper.selectById(entity.getId());
            if (!entity.getDrainSerial().equals(bean.getDrainSerial())) {
                throw new ServiceException("档案" + entity.getDrainSerial() + "已存在");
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
                        .eq(PatrolTaskPoint::getPointType, PointTypeEnum.RHPK_ARCHIVE.getCode())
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
                        .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.RIVER_ARCHIVE.getCode())
                        .eq(DrainDeviceRelation::getTargetId, id)
                );

            });
        }

        return removeByIds(ids);
    }
}
