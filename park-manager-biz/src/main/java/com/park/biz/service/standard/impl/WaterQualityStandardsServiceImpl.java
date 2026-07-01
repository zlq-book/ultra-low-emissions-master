package com.park.biz.service.standard.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.standard.WaterQualityStandards;
import com.park.biz.domain.vo.drain.DrainDeviceVo;
import com.park.biz.mapper.WaterQualityStandardsMapper;
import com.park.biz.service.standard.WaterQualityStandardsService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * ;(avg_water_quality_standards)表服务实现类
 * @author : http://www.chiner.pro
 * @date : 2023-7-10
 */
@Service
public class WaterQualityStandardsServiceImpl extends ServicePlusImpl<WaterQualityStandardsMapper, WaterQualityStandards, WaterQualityStandards>
    implements WaterQualityStandardsService {
    @Autowired
    private WaterQualityStandardsMapper waterQualityStandardsMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public WaterQualityStandards queryById(Integer id){
        return waterQualityStandardsMapper.selectById(id);
    }

    @Override
    public TableDataInfo<WaterQualityStandards> queryPageList(PageQuery pageQuery) {
        Page<WaterQualityStandards> result = pageVo(pageQuery.build(), null);
        return TableDataInfo.build(result);
    }



    private LambdaQueryWrapper<WaterQualityStandards> buildQueryWrapper(WaterQualityStandards bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WaterQualityStandards> lqw = Wrappers.lambdaQuery();
        return lqw;
    }



    /**
     * 新增数据
     *
     * @param WaterQualityStandards 实例对象
     * @return 实例对象
     */
    @Override
    public WaterQualityStandards insert(WaterQualityStandards WaterQualityStandards){
        waterQualityStandardsMapper.insert(WaterQualityStandards);
        return WaterQualityStandards;
    }

    /**
     * 更新数据
     *
     * @param waterQualityStandards 实例对象
     * @return 实例对象
     */
    @Override
    public WaterQualityStandards update(WaterQualityStandards waterQualityStandards){
        //1. 根据条件动态更新
        LambdaUpdateChainWrapper<WaterQualityStandards> chainWrapper = new LambdaUpdateChainWrapper<WaterQualityStandards>(waterQualityStandardsMapper);
        if(StrUtil.isNotBlank(waterQualityStandards.getType())){
            chainWrapper.eq(WaterQualityStandards::getType, waterQualityStandards.getType());
        }
        if(StrUtil.isNotBlank(waterQualityStandards.getCompareTypes())){
            chainWrapper.eq(WaterQualityStandards::getCompareTypes, waterQualityStandards.getCompareTypes());
        }
        //2. 设置主键，并更新
        chainWrapper.set(WaterQualityStandards::getId, waterQualityStandards.getId());
        boolean ret = chainWrapper.update();
        //3. 更新成功了，查询最最对象返回
        if(ret){
            return queryById(waterQualityStandards.getId());
        }else{
            return waterQualityStandards;
        }
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer id){
        int total = waterQualityStandardsMapper.deleteById(id);
        return total > 0;
    }

    @Override
    public WaterQualityStandards queryByType(String type) {
        QueryWrapper<WaterQualityStandards> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type",type);
        return waterQualityStandardsMapper.selectOne(queryWrapper);
    }
}
