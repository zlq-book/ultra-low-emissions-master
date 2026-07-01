package com.park.biz.mapper;

import java.util.List;

import com.park.biz.domain.entity.drain.DrainPumpStationArchives;
import com.park.biz.domain.vo.PointVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 智慧排水-泵站档案Mapper接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface DrainPumpStationArchivesMapper extends BaseMapperPlus<DrainPumpStationArchives> {

    List<PointVo> selectPointList();

    DrainPumpStationArchives selectLastNo();

}
