package com.park.biz.mapper;

import com.park.biz.domain.entity.drain.DrainCamera;
import com.park.biz.domain.vo.drain.DrainCameraVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * @ClassName DrainCameraMapper
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/4 11:03
 * @Version 1.0
 */
public interface DrainCameraMapper extends BaseMapperPlus<DrainCamera> {
    /**
     * @param deviceType
     * return List<DrainCameraVo>
     * @author fanxq
     * @date 2024/12/24
     * @description 获取历史视频通道号
     */
    List<DrainCameraVo> getPlayBackList(Integer deviceType);
}
