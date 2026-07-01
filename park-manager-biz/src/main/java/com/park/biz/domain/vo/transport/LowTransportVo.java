package com.park.biz.domain.vo.transport;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @ClassName LowTransportVo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 10:02
 * @Version 1.0
 */
@Data
@ApiModel("运输台账视图对象")
@ExcelIgnoreUnannotated
public class LowTransportVo {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 车牌号码
     */
    @ExcelProperty(value = "车牌号码")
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
    @ApiModelProperty(value = "进厂照片")
    private String enterFactoryPhoto;
    /**
     * 出厂照片
     */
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
    @ExcelProperty(value = "车辆识别代码")
    @ApiModelProperty(value = "车辆识别代码")
    private String vin;
    /**
     * 注册登记日期
     */
    @ExcelProperty(value = "注册登记日期")
    @ApiModelProperty(value = "注册登记日期")
    private Date registrationDate;
    /**
     * 车辆型号
     */
    @ExcelProperty(value = "车辆型号")
    @ApiModelProperty(value = "车辆型号")
    private String vehicleModel;
    /**
     * 发动机型号
     */
    @ExcelProperty(value = "发动机型号")
    @ApiModelProperty(value = "发动机型号")
    private String engineModel;
    /**
     * 发动机生产厂
     */
    @ExcelProperty(value = "发动机生产厂")
    @ApiModelProperty(value = "发动机生产厂")
    private String engineManufacturingPlant;
    /**
     * 发送机编号
     */
    @ExcelProperty(value = "发动机编号")
    @ApiModelProperty(value = "发动机编号")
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
     * 联网状态(0未联网，1已联网)
     */
    @ExcelProperty(value = "联网状态:未联网，已联网)", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_low_transport_online")
    @ApiModelProperty(value = "联网状态(0未联网，1已联网)")
    private Integer onlineStatus;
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
     * 运输货物名称
     */
    @ExcelProperty(value = "运输货物名称")
    @ApiModelProperty(value = "运输货物名称")
    private String goodsName;
    /**
     * 运输量
     */
    @ExcelProperty(value = "运输量")
    @ApiModelProperty(value = "运输量")
    private BigDecimal transportVolume;
    /**
     * 车队名称
     */
    @ExcelProperty(value = "车队名称")
    @ApiModelProperty(value = "车队名称")
    private String teamName;
}
