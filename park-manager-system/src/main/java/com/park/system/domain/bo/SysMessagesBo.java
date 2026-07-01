package com.park.system.domain.bo;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;


/**
 * 短信发送记录业务对象 sys_messages
 *
 * @author wenweijing
 * @date 2022-01-19
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("短信发送记录业务对象")
public class SysMessagesBo extends BaseEntity {

    /**
     *
     */
    @ApiModelProperty(value = "", required = true)
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 业务id
     */
    @ApiModelProperty(value = "业务id", required = true)
    @NotBlank(message = "业务id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String businessKey;

    /**
     * 业务类型 1：流程业务模块
     */
    @ApiModelProperty(value = "业务类型 1：流程业务模块", required = true)
    @NotNull(message = "业务类型 1：流程业务模块不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long businessType;

    /**
     * 发送电话号码
     */
    @ApiModelProperty(value = "发送电话号码", required = true)
    @NotBlank(message = "发送电话号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tel;

    /**
     * 发送内容
     */
    @ApiModelProperty(value = "发送内容", required = true)
    @NotBlank(message = "发送内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String content;


}
