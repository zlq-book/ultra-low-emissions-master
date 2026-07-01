package com.park.biz.domain.entity.transport;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * @Description 非道路移动机械台账实体类
 * @Author sly
 * @Date 2026/3/19  14:24
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@TableName("low_non_road_machine")
public class LowNonRoadMachine  extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */

    @TableId(value = "id")
    private Long id;

    /**
     * 环保登记编码
     */

    private String enRegisterCode;

    /**
     * 机械生产日期
     */

    private Date machineCreateDate ;

    /**
     * 排放阶段
     */

    private Integer emissionPhase ;

    /**
     * 燃料类型
     */

    private Integer fuelType ;

    /**
     * 机械种类
     */

    private String machineType ;

    /**
     * 机械环保代码
     */

    private String machineCode ;

    /**
     * 机械型号
     */

    private String machineModel ;

    /**
     * 发动机型号
     */

    private String engineModel ;

    /**
     * 发动机生产厂
     */

    private String engineFactory ;

    /**
     * 发动机编号
     */

    private  String engineCode ;

    /**
     * 整车（机）照片
     */

    private String carImage ;

    /**
     * 发动机铭牌照片
     */

    private String engineNameplateImage ;

    /**
     * 机械环保标签照片
     */

    private String machineEnLabelImage ;

    /**
     * 所属人（单位）
     */

    private String owner ;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
