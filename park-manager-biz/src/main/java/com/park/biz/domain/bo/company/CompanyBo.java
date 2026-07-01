package com.park.biz.domain.bo.company;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 企业业务对象 company
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业业务对象")
public class CompanyBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String companyName;

    /**
     * 信用代码
     */
    @NotNull(message = "信用代码不能为空", groups = { AddGroup.class })
    @ApiModelProperty(value = "信用代码")
    private String companyCreditCode;

    /**
     * 行业类型
     */
    @ApiModelProperty(value = "行业类型")
    private String industryType;

    /**
     * 排放类型:1.废水废气,2.废水,3.废气
     */
    @ApiModelProperty(value = "排放类型:1.废水废气,2.废水,3.废气")
    private Integer emissionType;

    /**
     * 厂区面积(单位m2)
     */
    @ApiModelProperty(value = "厂区面积(单位m2)")
    private String companyArea;

    /**
     * 所属部门id
     */
    @ApiModelProperty(value = "所属部门id")
    private Long deptId;

    /**
     * 所属部门
     */
    @ApiModelProperty(value = "所属部门")
    private String deptName;

    /**
     * 管理人员id
     */
    @ApiModelProperty(value = "管理人员id")
    private Long manageUserId;

    /**
     * 管理人员
     */
    @ApiModelProperty(value = "管理人员")
    private String manageUserName;

    /**
     * 法人
     */
    @ApiModelProperty(value = "法人")
    private String legalPerson;

    /**
     * 注册资本
     */
    @ApiModelProperty(value = "注册资本")
    private String registeredCapital;

    /**
     * 联系方式
     */
    @ApiModelProperty(value = "联系方式")
    private String companyPhone;

    /**
     * 图片
     */
    @ApiModelProperty(value = "图片")
    private String companyImg;

    /**
     * 经度
     */
    @ApiModelProperty(value = "经度")
    private String companyLongitude;

    /**
     * 纬度
     */
    @ApiModelProperty(value = "纬度")
    private String companyLatitude;

    /**
     * 企业位置
     */
    @ApiModelProperty(value = "企业位置")
    private String companyPosition;

    /**
     * 通讯地址
     */
    @ApiModelProperty(value = "通讯地址")
    private String companyAddress;

    /**
     * 废水标排口数量
     */
    @ApiModelProperty(value = "废水标排口数量")
    private Integer wastewaterOutletCount;
    /**
     * 雨水排放口数量
     */
    @ApiModelProperty(value = "雨水排放口数量")
    private Integer rainOutletCount;
    /**
     * 废水排水去向（1.纳管；2.入河；3.其他）
     */
    @ApiModelProperty(value = "废水排水去向（1.纳管；2.入河；3.其他）")
    private Integer wastewaterDestination;
    /**
     * 雨水排水去向（1.纳管；2.入河；3.其他）
     */
    @ApiModelProperty(value = "雨水排水去向（1.纳管；2.入河；3.其他）")
    private Integer rainDestination;
    /**
     * 初期雨水收集池容量
     */
    @ApiModelProperty(value = "初期雨水收集池容量")
    private BigDecimal primeRainCapacity;
    /**
     * 事故应急池容量
     */
    @ApiModelProperty(value = "事故应急池容量")
    private BigDecimal accidentEmergencyCapacity;
    /**
     * 区域id
     */
    @ApiModelProperty(value = "区域id")
    private Long areaId;
    /**
     * 是否涉水企业（0.否；1.是）
     */
    @ApiModelProperty(value = "是否涉水企业（0.否；1.是）")
    private Integer isWater;
    /**
     * 是否重点企业（0.否；1.是）
     */
    @ApiModelProperty(value = "是否重点企业（0.否；1.是）")
    private Integer isImportantCompany;
    /**
     * 是否涉气企业（0.否；1.是）
     */
    @ApiModelProperty(value = "是否涉气企业（0.否；1.是）")
    private Integer isGasCompany;
    /**
     * 是否零直排创建企业（0.否；1.是）
     */
    @ApiModelProperty(value = "是否零直排创建企业（0.否；1.是）")
    private Integer isZeroDirectCompany;
    /**
     * 是否涉固废企业（0.否；1.是）
     */
    @ApiModelProperty(value = "是否涉固废企业（0.否；1.是）")
    private Integer isSolidWasteCompany;
    /**
     * 营业执照
     */
    @ApiModelProperty(value = "营业执照")
    private String businessLicense;
}
