package com.park.activiti.mapper;

import com.park.activiti.domain.dto.StatHandledPerson;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.List;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/4
 */
public interface MyStatMapper {


    /**
     * 统计告警信息人员信息
     * @param startTime
     * @param endTime
     * @return
     */
    @Select("select su.user_id as userId,count(distinct (wf.flow_instance_id)) as total from workflow_formdata wf\n" +
        "left join  fl_alarm_info  fi  on fi.flow_instance_id=wf.flow_instance_id\n" +
        "left join  sys_user su on su.user_name=wf.create_by and su.del_flag=0\n" +
        "where wf.create_time between #{startTime} and #{endTime}\n" +
        "and control_id!='SYSTEM_CREATE' and fi.id is not null and su.user_id is not null and wf.del_flag=0\n" +
        "group by su.user_id")
    public List<StatHandledPerson> statAlarmHandledInfo(@Param("startTime") Date startTime, @Param("endTime") Date endTime);


//    /**
//     * 统计参与告警任务人员数量
//     * @param startTime
//     * @param endTime
//     * @return
//     */
//    @Select("select count(distinct(user_id)) from fl_alarm_user_handle\n" +
//        "where del_flag=0 and (handled=1 or (handled=0 and is_process_task=1) ) and create_time between #{startTime} and #{endTime}")
//    public Integer statAlarmParticipationNumber(@Param("startTime") Date startTime, @Param("endTime") Date endTime);


    /**
     * 统计完成和忽略告警数量
     * @param startTime
     * @param endTime
     * @return
     */
    @Select("select count(id) from fl_alarm_info where del_flag=0 and state in (1,3) and filing_time between #{startTime} and #{endTime}")
    public Integer statFilingAlarm(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 统计确认告警数量
     * @param startTime
     * @param endTime
     * @return
     */
    @Select("select count(id) from fl_alarm_info where del_flag=0 and state = 2 and affirm_time between #{startTime} and #{endTime}")
    public Integer statAffirmAlarm(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 统计完成和忽略问题数量
     * @param startTime
     * @param endTime
     * @return
     */
    @Select("select count(id) from fl_report_info where del_flag=0 and state in (1,3) and filing_time between #{startTime} and #{endTime}")
    public Integer statFilingReportInfo(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 统计确认问题数量
     * @param startTime
     * @param endTime
     * @return
     */
    @Select("select count(id) from fl_report_info where del_flag=0 and state =2 and affirm_time between #{startTime} and #{endTime}")
    public Integer statAffirmReportInfo(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 统计问题上报人员信息
     * @param startTime
     * @param endTime
     * @return
     */
    @Select("select su.user_id as userId,count(distinct (wf.flow_instance_id)) as total from workflow_formdata wf\n" +
        "left join  fl_report_info  fi  on fi.flow_instance_id=wf.flow_instance_id\n" +
        "left join  sys_user su on su.user_name=wf.create_by and su.del_flag=0\n" +
        "where wf.create_time between #{startTime} and #{endTime}\n" +
        "and control_id!='SYSTEM_CREATE' and fi.id is not null and su.user_id is not null and wf.del_flag=0\n" +
        "group by su.user_id")
    public List<StatHandledPerson> statProblemHandledInfo(@Param("startTime") Date startTime, @Param("endTime") Date endTime);


//    /**
//     * 统计参与问题上报人数
//     * @param startTime
//     * @param endTime
//     * @return
//     */
//    @Select("select count(distinct(user_id)) from fl_report_user_handle\n" +
//        "where del_flag=0 and (handled=1 or (handled=0 and is_process_task=1) ) and handle_time between #{startTime} and #{endTime}")
//    public Integer statProblemParticipationNumber(@Param("startTime") Date startTime, @Param("endTime") Date endTime);
}
