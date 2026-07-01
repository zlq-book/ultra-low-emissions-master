package com.park.biz.service.drain.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.DrainClassificationProblemBo;
import com.park.biz.domain.entity.drain.DrainClassificationProblem;
import com.park.biz.domain.entity.drain.DrainRectificationRecords;
import com.park.biz.domain.vo.drain.DrainClassificationProblemVo;
import com.park.biz.domain.vo.drain.DrainRectificationRecordsVo;
import com.park.biz.mapper.DrainClassificationProblemMapper;
import com.park.biz.mapper.DrainRectificationRecordsMapper;
import com.park.biz.service.drain.IDrainClassificationProblemService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.shaoxing.DrainClassificationTypeEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * @ClassName DrainClassificationProblemServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/10 11:17
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class DrainClassificationProblemServiceImpl extends ServicePlusImpl<DrainClassificationProblemMapper, DrainClassificationProblem, DrainClassificationProblemVo> implements IDrainClassificationProblemService {

    private final DrainRectificationRecordsMapper drainRectificationRecordsMapper;
    private final DrainClassificationGradedServiceImpl drainClassificationGradedService;
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(DrainClassificationProblemBo bo) {
        DrainClassificationProblem add = BeanUtil.toBean(bo, DrainClassificationProblem.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if(add.getId() != null){
//            CompletableFuture.runAsync(() ->
//                drainClassificationGradedService.updateGradedOne(add.getDrainId())
//            );
            drainClassificationGradedService.updateGradedOne(add.getDrainId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(DrainClassificationProblemBo bo) {
        DrainClassificationProblem update = BeanUtil.toBean(bo, DrainClassificationProblem.class);
        validEntityBeforeSave(update);
        boolean flag = updateById(update);
        return flag;
    }

    @Override
    public TableDataInfo<DrainClassificationProblemVo> queryPageList(DrainClassificationProblemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DrainClassificationProblem> lqw = buildQueryWrapper(bo);
        Page<DrainClassificationProblemVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        ids.forEach(id -> {
            drainRectificationRecordsMapper.delete(
                Wrappers.<DrainRectificationRecords>query().lambda()
                    .eq(DrainRectificationRecords::getDrainProblemId, id)
            );
        });
        return removeByIds(ids);
    }

    @Override
    public DrainClassificationProblemVo queryById(Long id) {
        DrainClassificationProblemVo vo = getVoById(id);
        if (vo == null) {
            return null;
        }
        return vo;
    }

    @Override
    public DrainClassificationProblemVo view(Long id) {
        DrainClassificationProblemVo vo = getVoById(id);
        if (vo == null) {
            return null;
        }
        List<DrainRectificationRecordsVo> drainRectificationRecordsVos = drainRectificationRecordsMapper.selectVoList(
            Wrappers.<DrainRectificationRecords>query().lambda()
                .eq(DrainRectificationRecords::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainRectificationRecords::getDrainProblemId, id)
                .orderByDesc(DrainRectificationRecords::getCreateTime)
            , DrainRectificationRecordsVo.class
        );
        vo.setRecordsVos(drainRectificationRecordsVos);
        return vo;
    }

    @Override
    public List<DrainClassificationProblemVo> queryList(DrainClassificationProblemBo bo) {
        LambdaQueryWrapper<DrainClassificationProblem> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void dispose(DrainClassificationProblemBo bo) {
        DrainRectificationRecords mod = BeanUtil.toBean(bo, DrainRectificationRecords.class);
        mod.setDrainProblemId(bo.getId());
        mod.setId(null);
        drainRectificationRecordsMapper.insert(mod);
        if(1 == mod.getRectificationStatus()){
            LambdaUpdateWrapper<DrainClassificationProblem> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper
                .eq(DrainClassificationProblem::getId, bo.getId())
                .set(DrainClassificationProblem::getIsComplete, 1);
            baseMapper.update(null, updateWrapper);
//            CompletableFuture.runAsync(() ->
//                drainClassificationGradedService.updateGradedOne(bo.getDrainId())
//            );
            drainClassificationGradedService.updateGradedOne(bo.getDrainId());
        }
    }

    private LambdaQueryWrapper<DrainClassificationProblem> buildQueryWrapper(DrainClassificationProblemBo bo) {
        LambdaQueryWrapper<DrainClassificationProblem> lqw = Wrappers.lambdaQuery();
        lqw.eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.eq(bo.getType() != null, DrainClassificationProblem::getType, bo.getType());
        lqw.eq(bo.getIsComplete() != null, DrainClassificationProblem::getIsComplete, bo.getIsComplete());
        lqw.like(StringUtils.isNotBlank(bo.getDrainName()), DrainClassificationProblem::getDrainName, bo.getDrainName());
        lqw.like(StringUtils.isNotBlank(bo.getProblemDescription()), DrainClassificationProblem::getProblemDescription, bo.getProblemDescription());
        lqw.ge(bo.getSearchStartTime() != null, DrainClassificationProblem::getCreateTime, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, DrainClassificationProblem::getCreateTime, bo.getSearchEndTime());
        lqw.orderByDesc(DrainClassificationProblem::getId);
        return lqw;
    }

    private void validEntityBeforeSave(DrainClassificationProblem entity) {
        DrainClassificationProblem mod = new DrainClassificationProblem();
        if(DrainClassificationTypeEnum.INDEX.getCode() == mod.getType()){
            mod = baseMapper.selectOne(
                Wrappers.<DrainClassificationProblem>query().lambda()
                    .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainClassificationProblem::getDrainId, entity.getDrainId())
                    .eq(DrainClassificationProblem::getType, entity.getType())
                    .eq(DrainClassificationProblem::getProblemType, entity.getProblemType())
                    .eq(DrainClassificationProblem::getProblemDescription, entity.getProblemDescription())
                    .eq(DrainClassificationProblem::getProblemTime, entity.getProblemTime())
            );
        }else{
            mod = baseMapper.selectOne(
                Wrappers.<DrainClassificationProblem>query().lambda()
                    .eq(DrainClassificationProblem::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainClassificationProblem::getDrainId, entity.getDrainId())
                    .eq(DrainClassificationProblem::getType, entity.getType())
                    .eq(DrainClassificationProblem::getProblemType, entity.getProblemType())
                    .eq(DrainClassificationProblem::getProblemDescription, entity.getProblemDescription())
                    .eq(DrainClassificationProblem::getPlannedRectificationTime, entity.getPlannedRectificationTime())
            );
        }
        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同数据");
        }
    }
}
