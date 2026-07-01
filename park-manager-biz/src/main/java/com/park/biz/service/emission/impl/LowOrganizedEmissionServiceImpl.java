package com.park.biz.service.emission.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.emission.LowOrganizedEmissionBo;
import com.park.biz.domain.bo.transport.LowNonRoadMachineBo;
import com.park.biz.domain.entity.emission.LowOrganizedEmission;
import com.park.biz.domain.entity.transport.LowNonRoadMachine;
import com.park.biz.domain.entity.transport.LowTransport;
import com.park.biz.domain.vo.emission.LowOrganizedEmissionVo;
import com.park.biz.domain.vo.transport.LowNonRoadMachineVo;
import com.park.biz.domain.vo.transport.LowTransportVo;
import com.park.biz.mapper.LowOrganizedEmissionMapper;
import com.park.biz.service.emission.ILowOrganizedEmissionService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 *有组织排放设备
 */
@Service
@RequiredArgsConstructor
public class LowOrganizedEmissionServiceImpl extends ServicePlusImpl<LowOrganizedEmissionMapper, LowOrganizedEmission, LowOrganizedEmissionVo> implements ILowOrganizedEmissionService {

    private final LowOrganizedEmissionMapper lowOrganizedEmissionMapper;


    @Override
    public Boolean insertByBo(LowOrganizedEmissionBo bo) {
        LowOrganizedEmission add = BeanUtil.toBean(bo, LowOrganizedEmission.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }



    @Override
    public Boolean updateByBo(LowOrganizedEmissionBo bo) {
        LowOrganizedEmission update = BeanUtil.toBean(bo, LowOrganizedEmission.class);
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
    public TableDataInfo<LowOrganizedEmissionVo> queryPageList(LowOrganizedEmissionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<LowOrganizedEmission> lqw = buildQueryWrapper(bo);
        Page<LowOrganizedEmissionVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<LowOrganizedEmissionVo> queryList(LowOrganizedEmissionBo bo) {
        LambdaQueryWrapper<LowOrganizedEmission> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public LowOrganizedEmissionVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<LowOrganizedEmissionVo> selectByKeyword(String keyword , PageQuery pageQuery) {

        LambdaQueryWrapper<LowOrganizedEmission> wrappers = Wrappers.lambdaQuery();
        if(keyword != null){
            wrappers.like(LowOrganizedEmission::getProductionGovernanceProcess, keyword)
                .or().like(LowOrganizedEmission::getFacilityName, keyword)
                .or().like(LowOrganizedEmission::getRequirement, keyword)
                .or().like(LowOrganizedEmission::getCurrentStatus, keyword)
                .or().like(LowOrganizedEmission::getDesignParameter, keyword)
                .orderByDesc(LowOrganizedEmission::getId);
        }
        Page<LowOrganizedEmissionVo> result = pageVo(pageQuery.build(), wrappers);
        return TableDataInfo.build(result);
    }

    @Override
    public List<LowOrganizedEmissionVo> selectList(String keyword){
        return lowOrganizedEmissionMapper.selectByKeyword(keyword);
    }

    private void validEntityBeforeSave(LowOrganizedEmission entity) {
        LowOrganizedEmission mod = null;
        if(null != entity){
            mod = baseMapper.selectOne(
                Wrappers.<LowOrganizedEmission>query().lambda()
                    .eq(LowOrganizedEmission::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(LowOrganizedEmission::getCurrentStatus, entity.getCurrentStatus())
                    .eq(LowOrganizedEmission::getRequirement, entity.getRequirement())
                    .eq(LowOrganizedEmission::getDesignParameter, entity.getDesignParameter())
                    .eq(LowOrganizedEmission::getFacilityName, entity.getFacilityName())
                    .eq(LowOrganizedEmission::getProductionGovernanceProcess, entity.getProductionGovernanceProcess())
            );
        }

        if (mod != null && !entity.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同数据");
        }
    }


    private LambdaQueryWrapper<LowOrganizedEmission> buildQueryWrapper(LowOrganizedEmissionBo bo){
        LambdaQueryWrapper<LowOrganizedEmission> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(LowOrganizedEmission::getId);
        return lqw;
    }

}
