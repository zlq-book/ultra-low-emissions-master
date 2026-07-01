package com.park.biz.domain.entity.transport;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @ClassName LowTransport
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 14:19
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("low_transport")
public class LowTransport extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 车牌号码
     */
    private String licensePlate;
    /**
     * 入口编号
     */
    private String entranceNumber;
    /**
     * 出口编号
     */
    private String exportNumber;
    /**
     * 道闸编号（入）
     */
    private String entranceBarrier;
    /**
     * 道闸编号（出）
     */
    private String exportBarrier;
    /**
     * 进厂时间
     */
    private String enterFactoryTime;
    /**
     * 出厂时间
     */
    private String leaveFactoryTime;
    /**
     * 进厂照片
     */
    private String enterFactoryPhoto;
    /**
     * 出厂照片
     */
    private String leaveFactoryPhoto;
    /**
     * 车牌颜色
     */
    private String licensePlateColor;
    /**
     * 车辆类型
     */
    private String vehicleType;
    /**
     * 车辆识别代码
     */
    private String vin;
    /**
     * 注册登记日期
     */
    private Date registrationDate;
    /**
     * 车辆型号
     */
    private String vehicleModel;
    /**
     * 发动机型号
     */
    private String engineModel;
    /**
     * 发动机生产厂
     */
    private String engineManufacturingPlant;
    /**
     * 发送机编号
     */
    private String engineNumber;
    /**
     * 燃料类型
     */
    private String fuelType;
    /**
     * 排放标准
     */
    private String emissionStandard;
    /**
     * 使用性质
     */
    private String useNature;
    /**
     * 联网状态(0未联网，1已联网)
     */
    private Integer onlineStatus;
    /**
     * 随车清单
     */
    private String vehicleChecklist;
    /**
     * 行驶证
     */
    private String vehicleLicense;
    /**
     * 运输货物名称
     */
    private String goodsName;
    /**
     * 运输量
     */
    private BigDecimal transportVolume;
    /**
     * 车队名称
     */
    private String teamName;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;
}
