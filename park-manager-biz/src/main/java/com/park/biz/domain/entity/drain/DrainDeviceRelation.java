package com.park.biz.domain.entity.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 智慧排水-设备关联对象 drain_device_relation
 *
 * @author yz
 * @date 2022-02-14
 */
@Data
@Accessors(chain = true)
@TableName("drain_device_relation")
public class DrainDeviceRelation extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案
     */
    private Integer relationType;
    /**
     * 设备id
     */
    private Long deviceId;
    /**
     * 设备类型
     */
    private Integer deviceType;
    /**
     * 关联目标id
     */
    private Long targetId;
    /**
     * 关联目标编号
     */
    private String targetNo;
    /**
     * 关联目标名称
     */
    private String targetName;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
