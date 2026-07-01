package com.park.biz.service.alarm;

import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.vo.alarm.AlarmInfoDTO;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.domain.vo.alarm.AlarmTypeNumVo;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 告警信息Service接口
 *
 * @author bigtrack
 * @date 2023-12-11
 */
public interface IAlarmInfoService extends IServicePlus<AlarmInfo, AlarmInfoVo> {
    /**
     * 查询单个
     * @return
     */
    AlarmInfoVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<AlarmInfoVo> queryPageList(AlarmInfoBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<AlarmInfoVo> queryList(AlarmInfoBo bo);

    /**
     * 根据新增业务对象插入告警信息
     * @param bo 告警信息新增业务对象
     * @return
     */
    Boolean insertByBo(AlarmInfoBo bo);

    /**
     * 根据业务对象插入告警信息同时插入节点
     * @param bo 告警信息业务对象
     * @return
     */
    Boolean busInsertByBo(AlarmInfoBo bo);

    /**
     * 根据编辑业务对象修改告警信息
     * @param bo 告警信息编辑业务对象
     * @return
     */
    Boolean updateByBo(AlarmInfoBo bo);

    /**
     * 校验并删除数据
     * @param ids 主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean revoke(AlarmInfoBo alarmInfoBo);

    AlarmInfoVo queryAlarm(Long id);

    String handleUserGetInfo(String alarmId, String userId);

    Boolean end(String alarmId);

    List<AlarmTypeNumVo> getAlarmNums();
}
