package com.park.biz.domain.bo.transport;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @ClassName LowNonRoadMachineBo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 10:02
 * @Version 1.0
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("非道路移动机械台账实体类")
public class LowNonRoadMachineBo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelIgnore
    @ApiModelProperty(value = "序号")
    private Long id;

    /**
     * 环保登记编码
     */

    @ApiModelProperty(value = "环保登记编码" , required = true)
    @NotBlank(message = "处置结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private String enRegisterCode;

    /**
     * 机械生产日期
     */


    @ApiModelProperty(value = "机械生产日期" , required = true)
    @NotNull(message = "日期不能为空" , groups = { AddGroup.class, EditGroup.class })
    private Date machineCreateDate;

    /**
     * 排放阶段: 0、国三 1、国四 2、国五 3、国六 4、零排放 5、未登记
     */

    @ApiModelProperty(value = "排放阶段: 0、国三 1、国四 2、国五 3、国六 4、零排放 5、未登记"  , required = true)
    @NotNull(message = "排放阶段: 0、国三 1、国四 2、国五 3、国六 4、零排放 5、未登记" , groups = { AddGroup.class, EditGroup.class })
    private Integer emissionPhase;

    /**
     * 燃料类型：0、柴油 1、汽油 2、电 3、混合油 4、天然气 5、混合动力 6、其他
     */

    @ApiModelProperty(value = "燃料类型：0、柴油 1、汽油 2、电 3、混合油 4、天然气 5、混合动力 6、其他" , required = true)
    @NotNull(message = "燃料类型：0、柴油 1、汽油 2、电 3、混合油 4、天然气 5、混合动力 6、其他" , groups = { AddGroup.class, EditGroup.class })
    private Integer fuelType;

    /**
     * 机械种类
     */

    @ApiModelProperty(value = "机械种类" , required = true)
    @NotBlank(message = "处置结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private String machineType;

    /**
     * 机械环保代码
     */

    @ApiModelProperty(value = "机械环保代码")
    private String machineCode ;

    /**
     * 机械型号
     */

    @ApiModelProperty(value = "机械型号")
    private String machineModel ;

    /**
     * 发动机型号
     */

    @ApiModelProperty(value = "发动机型号")
    private String engineModel ;

    /**
     * 发动机生产厂
     */

    @ApiModelProperty(value = "发动机生产厂")
    private String engineFactory ;

    /**
     * 发动机编号
     */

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

    @ApiModelProperty(value = "所属人或所属单位")
    private String owner ;

    /**
     *非移道路移动机械列表
     */
    @ApiModelProperty(value = "非移道路移动机械列表")
    private List<LowNonRoadMachineBo> lowNonRoadMachineBoList ;



}
