package com.park.biz.service.standard;

import com.park.biz.domain.bo.drain.DrainDeviceListBo;
import com.park.biz.domain.entity.standard.WaterQualityStandards;
import com.park.biz.domain.vo.drain.DrainDeviceVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 地表水环境质量标准基本项目标准限值表 service 层
 *
 * @author wanghailin
 * @date 2023-07-10
 */
public interface WaterQualityStandardsService extends IServicePlus<WaterQualityStandards,WaterQualityStandards> {


    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    WaterQualityStandards queryById(Integer id);


    /**
     * 分页查询
     * @param pageQuery
     * @return
     */
    TableDataInfo<WaterQualityStandards> queryPageList(PageQuery pageQuery);

    /**
     * 新增数据
     *
     * @param waterQualityStandards 实例对象
     * @return 实例对象
     */
    WaterQualityStandards insert(WaterQualityStandards waterQualityStandards);
    /**
     * 更新数据
     *
     * @param waterQualityStandards 实例对象
     * @return 实例对象
     */
    WaterQualityStandards update(WaterQualityStandards waterQualityStandards);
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
    WaterQualityStandards queryByType(String type);
}
