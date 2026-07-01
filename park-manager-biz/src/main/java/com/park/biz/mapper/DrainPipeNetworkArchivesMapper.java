package com.park.biz.mapper;

import java.util.List;

import com.park.biz.domain.entity.drain.DrainPipeNetworkArchives;
import com.park.biz.domain.vo.PointVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 智慧排水-管网档案Mapper接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface DrainPipeNetworkArchivesMapper extends BaseMapperPlus<DrainPipeNetworkArchives> {

    List<PointVo> selectPointList(Integer pipeType);
}
