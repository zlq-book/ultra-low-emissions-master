package com.park.activiti.mapper;

import com.park.activiti.domain.dto.ActReDeploymentVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

public interface ActReDeploymentMapper {

    public List<ActReDeploymentVO> selectActReDeploymentByIds(@Param("ids") Set<String> ids);
}
