package com.park.biz.service.standard;

import com.baomidou.mybatisplus.extension.service.IService;
import com.park.biz.domain.entity.patrol.PatrolCompany;
import com.park.biz.domain.entity.standard.AvgWaterQualityStandards;
import com.park.biz.domain.vo.patrol.PatrolCompanyVo;
import com.park.common.core.mybatisplus.core.IServicePlus;

/**
 * 地表水环境质量标准基本项目标准限值表 service 层
 *
 * @author wanghailin
 * @date 2023-07-10
 */
public interface AvgWaterQualityStandardsService  extends IServicePlus<AvgWaterQualityStandards,AvgWaterQualityStandards> {


    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    AvgWaterQualityStandards queryById(Integer id);
    /**
     * 新增数据
     *
     * @param avgWaterQualityStandards 实例对象
     * @return 实例对象
     */
    AvgWaterQualityStandards insert(AvgWaterQualityStandards avgWaterQualityStandards);
    /**
     * 更新数据
     *
     * @param avgWaterQualityStandards 实例对象
     * @return 实例对象
     */
    AvgWaterQualityStandards update(AvgWaterQualityStandards avgWaterQualityStandards);
    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);


    /**
     * 根据水质类型获取对象
     *
     * @param type 类型
     * @return 实例对象
     */
    AvgWaterQualityStandards queryByType(String type);
}
