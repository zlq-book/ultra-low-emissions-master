package com.park.biz.mapper;

import com.park.biz.domain.entity.emission.LowOrganizedEmission;
import com.park.biz.domain.vo.emission.LowOrganizedEmissionVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 */
@Mapper
public interface LowOrganizedEmissionMapper extends BaseMapperPlus<LowOrganizedEmission> {


    List<LowOrganizedEmissionVo> selectByKeyword(@Param("keyword") String keyword);
}
