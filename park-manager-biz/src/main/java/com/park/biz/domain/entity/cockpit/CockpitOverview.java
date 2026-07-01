package com.park.biz.domain.entity.cockpit;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName CockpitOverview
 * @Description 驾驶舱概况实体类
 * @Author fanxq
 * @Date 2023/10/10 15:15
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("cockpit_overview")
public class CockpitOverview extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 类型（1园区概况；2河道概况；3生态修复）
     */
    private Integer type;
    /**
     * 标题
     */
    private String title;
    /**
     * 内容
     */
    private String content;
    /**
     * 图片
     */
    private String cockpitImg;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
