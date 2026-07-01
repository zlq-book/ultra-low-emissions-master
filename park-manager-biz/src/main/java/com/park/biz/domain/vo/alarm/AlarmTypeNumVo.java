package com.park.biz.domain.vo.alarm;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 移动端报警类型分类数量视图对象 AlarmTypeNumVo
 *
 * @author wanghailin
 * @date 2023-12-28
 */
@Data
@ApiModel("移动端报警类型分类数量视图对象")
public class AlarmTypeNumVo {

    /**
     * 点位类型 1:设备,2:问题上报,3:巡检维护,4:系统上报
     */
    @ApiModelProperty("点位类型 1:设备,2:问题上报,3:巡检维护,4:系统上报")
    private String pointType;

    /**
     * 数量
     */
    @ApiModelProperty("数量")
    private Integer sum;

}
