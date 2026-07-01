package com.park.biz.domain.bo.transport;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * @ClassName LowTransportImportBo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 16:54
 * @Version 1.0
 */
@Data
@NoArgsConstructor
@ApiModel("运输台账导入对象")
public class LowTransportImportBo {
    private static final long serialVersionUID = 1L;

    /**
     * 车牌号码
     */
    @ExcelProperty(value = "车牌号码")
    @NotNull(message = "车牌号码不能为空")
    @ApiModelProperty(value = "车牌号码")
    private String licensePlate;
    /**
     * 入口编号
     */
    @ExcelProperty(value = "入口编号")
    @ApiModelProperty(value = "入口编号")
    private String entranceNumber;
    /**
     * 出口编号
     */
    @ExcelProperty(value = "出口编号")
    @ApiModelProperty(value = "出口编号")
    private String exportNumber;
    /**
     * 道闸编号（入）
     */
    @ExcelProperty(value = "道闸编号（入）")
    @ApiModelProperty(value = "道闸编号（入）")
    private String entranceBarrier;
    /**
     * 道闸编号（出）
     */
    @ExcelProperty(value = "道闸编号（出）")
    @ApiModelProperty(value = "道闸编号（出）")
    private String exportBarrier;
    /**
     * 进厂时间
     */
    @ExcelProperty(value = "进厂时间")
    @NotNull(message = "进厂时间不能为空")
    @ApiModelProperty(value = "进厂时间")
    private String enterFactoryTime;
    /**
     * 出厂时间
     */
    @ExcelProperty(value = "出厂时间")
    @ApiModelProperty(value = "出厂时间")
    private String leaveFactoryTime;
    /**
     * 进厂照片
     */
    @ExcelProperty(value = "进厂照片")
    @ApiModelProperty(value = "进厂照片")
    private String enterFactoryPhoto;
    /**
     * 出厂照片
     */
    @ExcelProperty(value = "出厂照片")
    @ApiModelProperty(value = "出厂照片")
    private String leaveFactoryPhoto;
    /**
     * 车牌颜色
     */
    @ExcelProperty(value = "车牌颜色")
    @ApiModelProperty(value = "车牌颜色")
    private String licensePlateColor;
    /**
     * 车辆类型
     */
    @ExcelProperty(value = "车辆类型")
    @ApiModelProperty(value = "车辆类型")
    private String vehicleType;
    /**
     * 车辆识别代码
     */
    @ExcelProperty(value = "VIN")
    @ApiModelProperty(value = "车辆识别代码")
    private String vin;
    /**
     * 注册登记日期
     */
    @ExcelProperty(value = "注册日期")
    @ApiModelProperty(value = "注册日期")
    private Date registrationDate;
    /**
     * 发送机编号
     */
    @ExcelProperty(value = "发动机号")
    @ApiModelProperty(value = "发动机号")
    private String engineNumber;
    /**
     * 燃料类型
     */
    @ExcelProperty(value = "燃料类型")
    @ApiModelProperty(value = "燃料类型")
    private String fuelType;
    /**
     * 排放标准
     */
    @ExcelProperty(value = "排放标准")
    @ApiModelProperty(value = "排放标准")
    private String emissionStandard;
    /**
     * 使用性质
     */
    @ExcelProperty(value = "使用性质")
    @ApiModelProperty(value = "使用性质")
    private String useNature;
    /**
     * 随车清单
     */
    @ExcelProperty(value = "随车清单")
    @ApiModelProperty(value = "随车清单")
    private String vehicleChecklist;
    /**
     * 行驶证
     */
    @ExcelProperty(value = "行驶证")
    @ApiModelProperty(value = "行驶证")
    private String vehicleLicense;
    /**
     * 车队名称
     */
    @ExcelProperty(value = "车队名称")
    @ApiModelProperty(value = "车队名称")
    private String teamName;
}
