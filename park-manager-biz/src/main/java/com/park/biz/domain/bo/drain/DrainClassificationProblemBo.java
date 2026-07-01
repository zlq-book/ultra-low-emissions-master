package com.park.biz.domain.bo.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @ClassName DrainClassificationProblemBo
 * @Description 排口分级管理问题业务实体类
 * @Author fanxq
 * @Date 2024/9/9 16:38
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("排口分级管理问题业务实体类")
public class DrainClassificationProblemBo extends BaseEntity {

    /**
     * 主建
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 排口id
     */
    @ApiModelProperty(value = "排口id")
    private Long drainId;
    /**
     * 排口编号
     */
    @ApiModelProperty(value = "排口编号")
    private String drainSerial;
    /**
     * 排口名称
     */
    @ApiModelProperty(value = "排口名称")
    private String drainName;
    /**
     * 类型(1.否决指标；2.问题发现；3.规范建设)
     */
    @ApiModelProperty(value = "类型(1.否决指标；2.问题发现；3.规范建设)")
    private Integer type;
    /**
     * 问题发现时间
     */
    @ApiModelProperty(value = "问题发现时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date problemTime;
    /**
     * 问题类型(1.中央督办；2.省级督办；3.市级督办；4.上级整治任务；5.河湖长日常巡查；6.标识牌破损；7.标识牌信息缺失；8.排口未备案；9.排口档案信息不全)
     */
    @ApiModelProperty(value = "问题类型(1.中央督办；2.省级督办；3.市级督办；4.上级整治任务；5.河湖长日常巡查；6.标识牌破损；7.标识牌信息缺失；8.排口未备案；9.排口档案信息不全；10.标识标牌未设置)")
    private Integer problemType;
    /**
     * 问题描述
     */
    @ApiModelProperty(value = "问题描述")
    private String problemDescription;
    /**
     * 计划整改时间
     */
    @ApiModelProperty(value = "计划整改时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date plannedRectificationTime;
    /**
     * 实际整改时间
     */
    @ApiModelProperty(value = "实际整改时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date actualRectificationTime;
    /**
     * 问题照片
     */
    @ApiModelProperty(value = "问题照片")
    private String problemPic;
    /**
     * 是否整改完成(0否，1是)
     */
    @ApiModelProperty(value = "是否整改完成(0否，1是)")
    private Integer isComplete;
    /**
     * 整改时间
     */
    @ApiModelProperty(value = "整改时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rectificationTime;
    /**
     * 整改措施
     */
    @ApiModelProperty(value = "整改措施")
    private String rectificationMeasures;
    /**
     * 整改状态(0否，1是)
     */
    @ApiModelProperty(value = "整改状态(0未完成，1已完成)")
    private Integer rectificationStatus;
    /**
     * 整改照片
     */
    @ApiModelProperty(value = "整改照片")
    private String rectificationPic;
}
