package com.park.biz.mapper;

import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 告警信息用户处置过程Mapper接口
 *
 * @author bigtrack
 * @date 2023-12-13
 */
public interface AlarmHandleProcessMapper extends BaseMapperPlus<AlarmHandleProcess> {

    int revoke(Long id);

    boolean ignore(Long alarmInfoId);

    int retreat(Long processId);

    int end(Long alarmId);

    List<AlarmHandleProcess> processListForAlarm(Long id);
}
