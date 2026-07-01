package com.park.biz.service.cockpit.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.cockpit.CockpitOverviewBo;
import com.park.biz.domain.entity.cockpit.CockpitOverview;
import com.park.biz.domain.vo.cockpit.CockpitOverviewVo;
import com.park.biz.mapper.CockpitOverviewMapper;
import com.park.biz.service.cockpit.ICockpitOverviewService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;

/**
 * @ClassName CockpitOverviewServiceImpl
 * @Description 驾驶舱概况服务接口实现类
 * @Author fanxq
 * @Date 2023/10/11 10:35
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class CockpitOverviewServiceImpl extends ServicePlusImpl<CockpitOverviewMapper, CockpitOverview, CockpitOverviewVo> implements ICockpitOverviewService {
    @Override
    public Boolean insertByBo(CockpitOverviewBo bo) {
        CockpitOverview add = BeanUtil.toBean(bo, CockpitOverview.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        return flag;
    }

    @Override
    public Boolean updateByBo(CockpitOverviewBo bo) {
        CockpitOverview update = BeanUtil.toBean(bo, CockpitOverview.class);
        validEntityBeforeSave(update);
        boolean flag = updateById(update);
        return flag;
    }

    @Override
    public TableDataInfo<CockpitOverviewVo> queryPageList(CockpitOverviewBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CockpitOverview> lqw = buildQueryWrapper(bo);
        Page<CockpitOverviewVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);    }

    @Override
    public CockpitOverviewVo queryById(Long id) {
        CockpitOverviewVo vo = getVoById(id);
        return vo;
    }

    private LambdaQueryWrapper<CockpitOverview> buildQueryWrapper(CockpitOverviewBo bo) {
        LambdaQueryWrapper<CockpitOverview> lqw = Wrappers.lambdaQuery();
        lqw.eq(CockpitOverview::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.like(StringUtils.isNotBlank(bo.getTitle()), CockpitOverview::getTitle, bo.getTitle());
        lqw.eq(bo.getType() != null, CockpitOverview::getType, bo.getType());
        lqw.orderByDesc(CockpitOverview::getId);
        return lqw;
    }

    private void validEntityBeforeSave(CockpitOverview entity) {
        CockpitOverview mod = baseMapper.selectOne(
            Wrappers.<CockpitOverview>query().lambda()
                .eq(CockpitOverview::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CockpitOverview::getType, entity.getType())
                .eq(CockpitOverview::getTitle, entity.getTitle())
        );
        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同数据");
        }
    }
}
