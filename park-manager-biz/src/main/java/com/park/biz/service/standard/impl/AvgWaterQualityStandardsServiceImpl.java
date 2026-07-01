package com.park.biz.service.standard.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.park.biz.domain.entity.patrol.PatrolCompany;
import com.park.biz.domain.entity.standard.AvgWaterQualityStandards;
import com.park.biz.domain.vo.patrol.PatrolCompanyVo;
import com.park.biz.mapper.AvgWaterQualityStandardsMapper;
import com.park.biz.mapper.PatrolCompanyMapper;
import com.park.biz.service.standard.AvgWaterQualityStandardsService;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;

/**
 * ;(avg_water_quality_standards)表服务实现类
 * @author : http://www.chiner.pro
 * @date : 2023-7-10
 */
@Service
public class AvgWaterQualityStandardsServiceImpl  extends ServicePlusImpl<AvgWaterQualityStandardsMapper, AvgWaterQualityStandards, AvgWaterQualityStandards>
    implements AvgWaterQualityStandardsService {
    @Autowired
    private AvgWaterQualityStandardsMapper avgWaterQualityStandardsMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public AvgWaterQualityStandards queryById(Integer id){
        return avgWaterQualityStandardsMapper.selectById(id);
    }


    /**
     * 新增数据
     *
     * @param avgWaterQualityStandards 实例对象
     * @return 实例对象
     */
    @Override
    public AvgWaterQualityStandards insert(AvgWaterQualityStandards avgWaterQualityStandards){
        avgWaterQualityStandardsMapper.insert(avgWaterQualityStandards);
        return avgWaterQualityStandards;
    }

    /**
     * 更新数据
     *
     * @param avgWaterQualityStandards 实例对象
     * @return 实例对象
     */
    @Override
    public AvgWaterQualityStandards update(AvgWaterQualityStandards avgWaterQualityStandards){
        //1. 根据条件动态更新
        LambdaUpdateChainWrapper<AvgWaterQualityStandards> chainWrapper = new LambdaUpdateChainWrapper<AvgWaterQualityStandards>(avgWaterQualityStandardsMapper);
        if(StrUtil.isNotBlank(avgWaterQualityStandards.getType())){
            chainWrapper.eq(AvgWaterQualityStandards::getType, avgWaterQualityStandards.getType());
        }
        if(StrUtil.isNotBlank(avgWaterQualityStandards.getCompareTypes())){
            chainWrapper.eq(AvgWaterQualityStandards::getCompareTypes, avgWaterQualityStandards.getCompareTypes());
        }
        //2. 设置主键，并更新
        chainWrapper.set(AvgWaterQualityStandards::getId, avgWaterQualityStandards.getId());
        boolean ret = chainWrapper.update();
        //3. 更新成功了，查询最最对象返回
        if(ret){
            return queryById(avgWaterQualityStandards.getId());
        }else{
            return avgWaterQualityStandards;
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
        int total = avgWaterQualityStandardsMapper.deleteById(id);
        return total > 0;
    }

    @Override
    public AvgWaterQualityStandards queryByType(String type) {
        QueryWrapper<AvgWaterQualityStandards> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type",type);
        return avgWaterQualityStandardsMapper.selectOne(queryWrapper);
    }
}
