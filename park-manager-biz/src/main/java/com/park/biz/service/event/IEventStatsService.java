package com.park.biz.service.event;

import com.park.biz.domain.bo.event.EventStatsListBo;
import com.park.biz.domain.entity.event.EventStats;
import com.park.biz.domain.vo.cockpit.NameType;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.event.EventStatsVo;
import com.park.biz.domain.vo.event.StatsArchiveVo;
import com.park.biz.domain.vo.event.StatsCompanyVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 数据统计Service接口
 *
 * @author yz
 * @date 2022-01-29
 */
public interface IEventStatsService extends IServicePlus<EventStats, EventStatsVo> {

	/**
	 * 查询单个
	 * @return
	 */
	EventStatsVo queryByMonth(String month);

	/**
	 * 查询列表
	 */
    TableDataInfo<EventStatsVo> queryPageList(EventStatsListBo bo, PageQuery pageQuery);

    /**
     * 企业统计
     */
    StatsCompanyVo statsCompany();

    /**
     * 监管概况统计
     */
    List<NameType> statsSupervisionOverview(String year);

    /**
     * 档案统计
     */
    StatsArchiveVo statsArchive();

    /**
     * 排水设施感知统计
     */
    List<NameType> statsDrainFacilityPerception();

    /*
     * 预警数量统计
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/20 15:18
     */
    List<NameValue> getAlarmCountDevice();

    /*
     * 预警处置统计
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/20 16:51
     */
    List<NameValue> getAlarmStateCount();

    /*
     * 企业预警排序
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/21 10:47
     */
    List<NameValue> getCompanyAlarmData(String year);

    /*
     * 事件统计-预警统计
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/25 15:38
     */
    List<NameValue> getAlarmCount();

    /*
     * 事件统计-预警指标统计饼状图
     * @author fanxq
     * @param type
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/25 16:26
     */
    List<NameValue> getPieChatAlarmData(Integer type);

    /*
     * 事件统计-处置进度统计
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/12/25 16:36
     */
    List<NameValue> getAllAlarmStateCount();

    /*
     * 污染源概况-监控概况
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2024/7/5 11:06
     */
    List<NameValue> getMonitorCount();
}
