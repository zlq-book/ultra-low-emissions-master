package com.park.biz.mapper;

import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.drain.DrainClassificationAlarm;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 告警信息Mapper接口
 *
 * @author bigtrack
 * @date 2023-12-11
 */
public interface AlarmInfoMapper extends BaseMapperPlus<AlarmInfo> {

    /*
     * 本周预警数据
     * @author fanxq
     * @param pointType
     * @return java.lang.Integer
     * @exception
     * @date 2023/12/19 16:47
     */
    Integer getCountWeek(Long pointType);

    /*
     * 本月预警数据
     * @author fanxq
     * @param pointType
     * @return java.lang.Integer
     * @exception
     * @date 2023/12/19 16:47
     */
    Integer getCountMonth(Long pointType);

    /*
     * 本年预警数据
     * @author fanxq
     * @param pointType
     * @return java.lang.Integer
     * @exception
     * @date 2023/12/19 16:47
     */
    Integer getCountYear(Long pointType);

    /*
     * 所有预警数据
     * @author fanxq
     * @param pointType
     * @return java.lang.Integer
     * @exception
     * @date 2024/8/14 16:03
     */
    Integer getCountAll(Long pointType);

    /*
     * 不同状态的预警数据
     * @author fanxq
     * @param state
     * @return java.lang.Integer
     * @exception
     * @date 2023/12/20 11:10
     */
    Integer getAlarmCount(Long state);

    /**
     * @param pointType
     * @param state
     * @return Integer
     * @author fanxq
     * @date 2025/8/26
     * @description
     */
    Long getAlarmCompanyCount(@Param("pointType") Long pointType,@Param("state") Long state);

    /*
     * 不同状态的预警周数据
     * @author fanxq
     * @param state
     * @return java.lang.Integer
     * @exception
     * @date 2024/8/15 10:37
     */
    Integer getAlarmCountWeek(Long state);

    /*
     * 不同状态的预警月数据
     * @author fanxq
     * @param state
     * @return java.lang.Integer
     * @exception
     * @date 2024/8/15 10:38
     */
    Integer getAlarmCountMonth(Long state);

    /*
     * 不同状态的预警年数据
     * @author fanxq
     * @param state
     * @return java.lang.Integer
     * @exception
     * @date 2024/8/15 10:38
     */
    Integer getAlarmCountYear(Long state);

    /*
     * 近7天的报警数据
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.alarm.AlarmInfoVo>
     * @exception
     * @date 2023/12/20 14:11
     */
    List<AlarmInfoVo> getAlarmInfo7Day();

    /*
     * 本周待处置报警记录
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.alarm.AlarmInfoVo>
     * @exception
     * @date 2024/8/15 15:05
     */
    List<AlarmInfoVo> getAlarmInfoWeek();

    /*
     * 本月待处置报警记录
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.alarm.AlarmInfoVo>
     * @exception
     * @date 2024/8/15 15:05
     */
    List<AlarmInfoVo> getAlarmInfoMonth();

    /*
     * 本年待处置报警记录
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.alarm.AlarmInfoVo>
     * @exception
     * @date 2024/8/15 15:05
     */
    List<AlarmInfoVo> getAlarmInfoYear();

    /*
     * 所有待处置报警记录
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.alarm.AlarmInfoVo>
     * @exception
     * @date 2024/8/15 15:05
     */
    List<AlarmInfoVo> getAlarmInfoAll();

    /*
     * 企业雨水报警记录
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/21 10:17
     */
    List<NameValue> getCompanyAlarmData(String year);

    /*
     * 事件统计预警指标统计饼状图
     * @author fanxq
     * @param pointType
     * @param deviceType
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/25 16:15
     */
    List<NameValue> getPieChatAlarmData(@Param("pointType") Long pointType, @Param("deviceType") String deviceType);


    /*
     * 获取告警类型报警数量
     */
    List<AlarmInfoVo> getAlarmNums();

    /*
     * 根据设备id获取近1小时内最新的一条报警记录
     * @author fanxq
     * @param deviceId
     * @return com.park.biz.domain.vo.alarm.AlarmInfoVo
     * @exception
     * @date 2024/6/14 16:39
     */
    AlarmInfoVo getAlarmByDeviceId(Long deviceId);

    /*
     * 获取未被拉取的排口报警数据
     * @author fanxq
     * @param deviceType
     * @return java.util.List<com.park.biz.domain.entity.drain.DrainClassificationAlarm>
     * @exception
     * @date 2024/9/13 17:02
     */
    List<DrainClassificationAlarm> getDrainAlarmData(Integer deviceType);

    /**
     * @param deviceType
     * @return Long
     * @author fanxq
     * @date 2025/5/12
     * @description 获取视频报警数量
     */
    Long getCountAI(Integer deviceType);
}
