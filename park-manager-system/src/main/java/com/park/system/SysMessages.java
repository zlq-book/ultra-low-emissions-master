package com.park.system;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 短信发送记录对象 sys_messages
 *
 * @author wenweijing
 * @date 2022-01-19
 */
@Data
@Accessors(chain = true)
@TableName("sys_messages")
public class SysMessages extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 业务id
     */
    private String businessKey;
    /**
     * 业务类型 1：流程业务模块
     */
    private Long businessType;
    /**
     * 发送电话号码
     */
    private String tel;
    /**
     * 发送内容
     */
    private String content;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
