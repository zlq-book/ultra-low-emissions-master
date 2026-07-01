package com.park.biz.domain.vo.transport;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.biz.domain.bo.transport.LowNonRoadMachineBo;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import com.park.common.core.domain.BaseVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 10:02
 * @Version 1.0
 */


@Data
@ApiModel("非道路移动机械台账对象")
@ExcelIgnoreUnannotated
public class LowNonRoadMachineVo extends BaseVo {

    /**
     * 序号
     */

    @ApiModelProperty(value = "序号")
    private Long id;

    /**
     * 环保登记编码
     */
    @ExcelProperty(value = "环保登记编码" , index = 0)
    @ApiModelProperty(value = "环保登记编码")
    private String enRegisterCode;

    /**
     * 机械生产日期
     */

    @ExcelProperty(value = "机械生产日期" , index = 1)
    @ApiModelProperty(value = "机械生产日期")
    private Date machineCreateDate;

    /**
     * 排放阶段
     */
    @ExcelProperty(value = "排放阶段" , converter = ExcelDictConvert.class , index = 2)
    @ExcelDictFormat(dictType = "biz_emission_phase")
    @ApiModelProperty(value = "排放阶段: 0、国三 1、国四 2、国五 3、国六 4、零排放 5、未登记")
    private Integer emissionPhase;

    /**
     * 燃料类型
     */
    @ExcelProperty(value = "燃料类型" , converter = ExcelDictConvert.class , index = 3)
    @ExcelDictFormat(dictType = "biz_fuel_type")
    @ApiModelProperty(value = "燃料类型：0、柴油 1、汽油 2、电 3、混合油 4、天然气 5、混合动力 6、其他")
    private Integer fuelType;

    /**
     * 机械种类
     */
    @ExcelProperty(value = "机械种类" , index = 4)
    @ApiModelProperty(value = "机械种类")
    private String machineType;

    /**
     * 机械环保代码
     */
    @ExcelProperty(value = "机械环保代码" , index = 5)
    @ApiModelProperty(value = "机械环保代码")
    private String machineCode ;

    /**
     * 机械型号
     */
    @ExcelProperty(value = "机械型号" , index = 6)
    @ApiModelProperty(value = "机械型号")
    private String machineModel ;

    /**
     * 发动机型号
     */
    @ExcelProperty(value = "发动机型号" , index = 7)
    @ApiModelProperty(value = "发动机型号")
    private String engineModel ;

    /**
     * 发动机生产厂
     */
    @ExcelProperty(value = "发动机生产厂" , index = 8)
    @ApiModelProperty(value = "发动机生产厂")
    private String engineFactory ;

    /**
     * 发动机编号
     */
    @ExcelProperty(value = "发动机编号" , index = 9)
    @ApiModelProperty(value = "发动机编号")
    private  String engineCode ;

    /**
     * 整车（机）照片
     */
    @ApiModelProperty(value = "整车（机）照片")
    private String carImage ;

    /**
     * 发动机铭牌照片
     */

    @ApiModelProperty(value = "发动机铭牌照片")
    private String engineNameplateImage ;

    /**
     * 机械环保标签照片
     */
    @ApiModelProperty(value = "机械环保标签照片")
    private String machineEnLabelImage ;

    /**
     * 所属人（单位）
     */
    @ExcelProperty(value = "所属人或所属单位" , index = 10)
    @ApiModelProperty(value = "所属人或所属单位")
    private String owner ;

    /**
     *
     */

    @ApiModelProperty(value = "非移道路移动机械列表")
    private List<LowNonRoadMachineBo> lowNonRoadMachineBoList ;
}
