package com.park.biz.domain.entity.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * @ClassName DrainRectificationRecords
 * @Description 排口分级管理-整改记录实体类
 * @Author fanxq
 * @Date 2024/9/11 15:11
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("drain_rectification_records")
public class DrainRectificationRecords extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 问题id
     */
    private Long drainProblemId;
    /**
     * 整改时间
     */
    private Date rectificationTime;
    /**
     * 整改措施
     */
    private String rectificationMeasures;
    /**
     * 整改状态(0否，1是)
     */
    private Integer rectificationStatus;
    /**
     * 整改照片
     */
    private String rectificationPic;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
