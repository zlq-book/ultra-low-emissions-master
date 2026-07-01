package com.park.biz.mapper;

import com.park.biz.domain.entity.emission.LowDcs;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @ClassName LowDcsMapper
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/22 15:44
 * @Version 1.0
 */
public interface LowDcsMapper extends BaseMapperPlus<LowDcs> {

    List<String> getSensorCode();

    Long updateBySensorCode(
        @Param("sensorValue") String sensorValue,
        @Param("reportTime") Date reportTime,
        @Param("sensorCode") String sensorCode
    );
}
