package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName CompanyTraceability
 * @Description TODO
 * @Author fanxq
 * @Date 2024/6/6 10:59
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("company_traceability")
public class CompanyTraceability extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 设备id
     */
    private Long deviceId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 关联id(设备id或者企业id)
     */
    private Long relationId;

    /**
     * 关联名称
     */
    private String relationName;

    /**
     * 类型(1设备,2企业)
     */
    private Integer type;

    /**
     * 等级
     */
    private Integer level;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
