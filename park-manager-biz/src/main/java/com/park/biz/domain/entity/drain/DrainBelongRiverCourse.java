package com.park.biz.domain.entity.drain;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 所属河道表
 *
 * @author whl
 * @date 2024-01-26
 */
@Data
@Accessors(chain = true)
@TableName("drain_belong_river_course")
public class DrainBelongRiverCourse  extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 河道名称
     */
    private String riverName;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
