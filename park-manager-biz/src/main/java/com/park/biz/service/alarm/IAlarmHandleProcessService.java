package com.park.biz.service.alarm;

import com.park.biz.domain.bo.alarm.AlarmHandleProcessBo;
import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.biz.domain.vo.alarm.AlarmHandleProcessVo;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 告警信息用户处置过程Service接口
 *
 * @author bigtrack
 * @date 2023-12-13
 */
public interface IAlarmHandleProcessService extends IServicePlus<AlarmHandleProcess, AlarmHandleProcessVo> {
    /**
     * 查询单个
     * @return
     */
    AlarmHandleProcessVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<AlarmHandleProcessVo> queryPageList(AlarmHandleProcessBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<AlarmHandleProcessVo> queryList(AlarmHandleProcessBo bo);

    /**
     * 根据新增业务对象插入告警信息用户处置过程
     * @param bo 告警信息用户处置过程新增业务对象
     * @return
     */
    Boolean insertByBo(AlarmHandleProcessBo bo);

    /**
     * 根据编辑业务对象修改告警信息用户处置过程
     * @param bo 告警信息用户处置过程编辑业务对象
     * @return
     */
    Boolean updateByBo(AlarmHandleProcessBo bo);

    /**
     * 校验并删除数据
     * @param ids 主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean shareLeaders(String leaderIds,String alarmId);

    int retreat(Long alarmId);

    int shareHandleUser(AlarmHandleProcess alarmHandleProcess);

    TableDataInfo<AlarmHandleProcessVo> myNotList(AlarmHandleProcessBo bo, PageQuery pageQuery, Long userId);
    TableDataInfo<AlarmHandleProcessVo> myAlredyList(AlarmHandleProcessBo bo, PageQuery pageQuery, Long userId);

    void ignore(Long alarmInfoId);

    TableDataInfo<AlarmHandleProcessVo> alarmList(AlarmHandleProcessBo bo, PageQuery pageQuery);

    int handle(String handleResult,String handlePic,String processId);
}
