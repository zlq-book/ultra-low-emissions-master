package com.park.biz.domain.entity.alarm;

import com.baomidou.mybatisplus.annotation.*;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;


/**
 * 告警信息用户处置过程对象 fl_alarm_handle_process
 *
 * @author bigtrack
 * @date 2023-12-13
 */
@Data
@Accessors(chain = true)
@TableName("alarm_handle_process")
public class AlarmHandleProcess extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 处置用户id
     */
    private Long userId;
    /**
     * 处置用户名称
     */
    private String userName;
    /**
     * 告警信息表id
     */
    private Long alarmId;
    /**
     * 告警名称
     */
    private String alarmName;
    /**
     * 告警内容
     */
    private String alarmContent;
    /**
     * 点位类型
     */
    private Long pointType;
    /**
     * 流程部门id
     */
    private Long deptId;
    /**
     * 流程部门名称
     */
    private String deptName;
    /**
     * 处置过程顺序
     */
    private Long processOrder;
    /**
     * 处置状态1:待处置2:已退回3:已分配（负责人分配给处置人员）4:已提交
     */
    private Long handleState;
    /**
     * 处置结果
     */
    private String handleResult;
    /**
     * 处置图片多个逗号分割
     */
    private String handlePic;
    /**
     * 0:未处置过任务，1：处置过任务
     */
    private Long handled;
    /**
     * 给任务的人id
     */
    private Long parentId;
    /**
     * 丢给别人处理id
     */
    private Long sonId;
    /**
     * 处置时间
     */
    private Date handleTime;

    /**
     * 流程处置类型：1设备预警  2问题上报
     */
    private Long processType;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
