package com.park.biz.mapper;

import com.park.biz.domain.entity.transport.LowTransport;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @ClassName LowTransportMapper
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 15:56
 * @Version 1.0
 */
public interface LowTransportMapper extends BaseMapperPlus<LowTransport> {

    /**
     * @param
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 今日车辆数据
     */
    Integer getTodayCount();

    /**
     * @param type
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询垃圾车辆数据
     */
    Integer getTrashCount(@Param("type") String type);

    /**
     * @param type
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询原辅材料车辆数据
     */
    Integer getMaterialCount(@Param("type") String type);

    /**
     * @param type
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询副产物车辆数据
     */
    Integer getByProductCount(@Param("type") String type);

    /**
     * @param type
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询新能源车辆数据
     */
    Integer getLicenseColorCount(@Param("type") String type);

    /**
     * @param type
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询国六车辆数据
     */
    Integer getEmissionStandardCount(@Param("type") String type);

    /**
     * @param startTime
	 * @param endTime
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询垃圾车辆数据
     */
    Integer getTrashCountByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param startTime
	 * @param endTime
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询原辅材料车辆数据
     */
    Integer getMaterialCountByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param startTime
	 * @param endTime
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询副产物车辆数据
     */
    Integer getByProductCountByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param startTime
	 * @param endTime
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询新能源车辆数据
     */
    Integer getLicenseColorCountByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param startTime
	 * @param endTime
     * @return Integer
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询国六车辆数据
     */
    Integer getEmissionStandardCountByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param type
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询清洁运输比例
     */
    List<NameValue> getCleanTransportData(@Param("type") String type);

    /**
     * @param startTime
	 * @param endTime
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询清洁运输比例
     */
    List<NameValue> getCleanTransportDataByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param type
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询运输货物数量分布
     */
    List<NameValue> getTransportVolumeSum(@Param("type") String type);

    /**
     * @param startTime
	 * @param endTime
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询运输货物数量分布
     */
    List<NameValue> getTransportVolumeSumByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param type
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间类型查询车型载货量统计数据
     */
    List<NameValue> getTransportVolumeSumEmission(@Param("type") String type);

    /**
     * @param startTime
	 * @param endTime
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间范围查询车型载货量统计数据
     */
    List<NameValue> getTransportVolumeSumEmissionByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);
}
