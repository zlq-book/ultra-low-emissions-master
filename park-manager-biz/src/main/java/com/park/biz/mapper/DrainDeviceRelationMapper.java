package com.park.biz.mapper;

import java.util.List;

import com.park.biz.domain.vo.drain.DrainDeviceRelationVo;
import org.apache.ibatis.annotations.Param;

import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 智慧排水-设备关联Mapper接口
 *
 * @author yz
 * @date 2022-02-14
 */
public interface DrainDeviceRelationMapper extends BaseMapperPlus<DrainDeviceRelation> {

    /**
     * 根据关联类型查询,传感器分组统计点位数量
     *
     * @param type
     * @return
     */
    public List<NameValue> countSensorByRelationType(@Param("type") Integer type);

    /**
     * 查询指定月份之前的关联企业数
     * @param month
     * @return
     */
    public Long countCompanyByMonth(@Param("month") String month);

    /*
     * 根据设备类型获取报警企业数量
     * @author fanxq
     * @param deviceType
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainDeviceRelationVo>
     * @exception
     * @date 2024/7/4 15:37
     */
    List<DrainDeviceRelationVo> getCompanyAlarm(Integer deviceType);

}
