package com.park.biz.mapper;

import java.util.List;

import com.park.biz.domain.entity.drain.DrainIntoRiverArchives;
import com.park.biz.domain.vo.PointVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 智慧排水-入河排口档案Mapper接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface DrainIntoRiverArchivesMapper extends BaseMapperPlus<DrainIntoRiverArchives> {

    List<PointVo> selectPointList();

}
