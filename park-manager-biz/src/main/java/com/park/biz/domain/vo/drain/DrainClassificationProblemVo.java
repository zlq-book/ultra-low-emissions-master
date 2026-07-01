package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @ClassName DrainClassificationProblemVo
 * @Description 排口分级管理问题视图对象
 * @Author fanxq
 * @Date 2024/9/9 16:54
 * @Version 1.0
 */
@Data
@ApiModel("排口分级管理问题视图对象")
@ExcelIgnoreUnannotated
public class DrainClassificationProblemVo {
    private static final long serialVersionUID = 1L;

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
    @ExcelProperty(value = "排口名称")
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
    private Date problemTime;
    /**
     * 问题类型(1.中央督办；2.省级督办；3.市级督办；4.上级整治任务；5.河湖长日常巡查；6.标识牌破损；7.标识牌信息缺失；8.排口未备案；9.排口档案信息不全；10.标识标牌未设置)
     */
    @ExcelProperty(value = "问题类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_drain_problem_type")
    @ApiModelProperty(value = "问题类型(1.中央督办；2.省级督办；3.市级督办；4.上级整治任务；5.河湖长日常巡查；6.标识牌破损；7.标识牌信息缺失；8.排口未备案；9.排口档案信息不全；10.标识标牌未设置)")
    private Integer problemType;
    /**
     * 问题描述
     */
    @ExcelProperty(value = "问题描述")
    @ApiModelProperty(value = "问题描述")
    private String problemDescription;
    /**
     * 计划整改时间
     */
    @ApiModelProperty(value = "计划整改时间")
    private Date plannedRectificationTime;
    /**
     * 实际整改时间
     */
    @ExcelProperty(value = "整改时间")
    @ApiModelProperty(value = "实际整改时间")
    private Date actualRectificationTime;
    /**
     * 问题照片
     */
    @ApiModelProperty(value = "问题照片")
    private String problemPic;
    /**
     * 是否整改完成(0否，1是)
     */
    @ExcelProperty(value = "整改状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_drain_complete_status")
    @ApiModelProperty(value = "是否整改完成(0否，1是)")
    private Integer isComplete;
    /**
     * 创建时间
     */
    @ExcelProperty(value = "上报时间")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;
    /**
     * 整改记录
     */
    @ApiModelProperty(value = "整改记录")
    private List<DrainRectificationRecordsVo> recordsVos;
}
