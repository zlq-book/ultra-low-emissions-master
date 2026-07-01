package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName DrainRectificationRecordsVo
 * @Description 排口分级管理-整改记录视图对象
 * @Author fanxq
 * @Date 2024/9/11 15:29
 * @Version 1.0
 */
@Data
@ApiModel("排口分级管理整改记录视图对象")
@ExcelIgnoreUnannotated
public class DrainRectificationRecordsVo {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 问题id
     */
    @ApiModelProperty(value = "问题id")
    private Long drainProblemId;
    /**
     * 整改时间
     */
    @ApiModelProperty(value = "整改时间")
    private Date rectificationTime;
    /**
     * 整改措施
     */
    @ApiModelProperty(value = "整改措施")
    private String rectificationMeasures;
    /**
     * 整改状态(0否，1是)
     */
    @ApiModelProperty(value = "整改状态(0否，1是)")
    private Integer rectificationStatus;
    /**
     * 整改照片
     */
    @ApiModelProperty(value = "整改照片")
    private String rectificationPic;
}
