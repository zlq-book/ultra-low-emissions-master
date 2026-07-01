package com.park.biz.domain.bo.company;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 企业导入对象
 */
@ApiModel("企业导入对象")
@Data
@NoArgsConstructor
public class CompanyImportBo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "*企业名称")
    @ApiModelProperty("企业名称")
    @NotNull(message = "企业名称不能为空")
    private String companyName;

    /**
     * 信用代码
     */
    @ExcelProperty(value = "*信用代码")
    @ApiModelProperty("信用代码")
    @NotNull(message = "信用代码不能为空")
    private String companyCreditCode;

    /**
     * 行业类型
     */
    @ExcelProperty(value = "行业类型")
    @ApiModelProperty("行业类型")
    private String industryType;

    /**
     * 排放类型:1.废水废气,2.废水,3.废气
     */
    @ApiModelProperty("排放类型:1.废水废气,2.废水,3.废气")
    @ExcelProperty(value = "排放类型:废水废气,废水,废气", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_emission_type")
    private String emissionType;

    /**
     * 厂区面积(单位m2)
     */
    @ExcelProperty(value = "厂区面积(单位m2)")
    @ApiModelProperty("厂区面积(单位m2)")
    private String companyArea;

    /**
     * 所属部门名称
     */
//    @ExcelProperty(value = "所属部门名称")
//    @ApiModelProperty(value = "所属部门名称")
//    @NotNull(message = "所属部门名称不能为空")
//    private String deptName;

    /**
     * 企业负责人
     */
    @ExcelProperty(value = "企业负责人")
    @ApiModelProperty(value = "企业负责人")
    private String manageUserName;

    /**
     * 负责人联系方式
     */
    @ExcelProperty(value = "负责人联系方式")
    @ApiModelProperty(value = "负责人联系方式")
    private String manageUserPhone;

    /**
     * 法人
     */
    @ExcelProperty(value = "法人")
    @ApiModelProperty("法人")
    private String legalPerson;

    /**
     * 注册资本
     */
    @ExcelProperty(value = "注册资本")
    @ApiModelProperty("注册资本")
    private String registeredCapital;

    /**
     * 经度
     */
    @ExcelProperty(value = "经度")
    @ApiModelProperty("经度")
    private String companyLongitude;

    /**
     * 纬度
     */
    @ExcelProperty(value = "纬度")
    @ApiModelProperty("纬度")
    private String companyLatitude;

    /**
     * 通讯地址
     */
    @ExcelProperty(value = "通讯地址")
    @ApiModelProperty("通讯地址")
    private String companyAddress;

    /**
     * 废水标排口数量
     */
    @ExcelProperty(value = "废水标排口数量")
    @ApiModelProperty(value = "废水标排口数量")
    private Integer wastewaterOutletCount;
    /**
     * 雨水排放口数量
     */
    @ExcelProperty(value = "雨水排放口数量")
    @ApiModelProperty(value = "雨水排放口数量")
    private Integer rainOutletCount;
    /**
     * 废水排水去向（1.纳管；2.入河；3.其他）
     */
    @ExcelProperty(value = "废水排水去向:纳管,入河,其他", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_destination_type")
    @ApiModelProperty(value = "废水排水去向（1.纳管；2.入河；3.其他）")
    private Integer wastewaterDestination;
    /**
     * 雨水排水去向（1.纳管；2.入河；3.其他）
     */
    @ExcelProperty(value = "雨水排水去向:纳管,入河,其他", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_destination_type")
    @ApiModelProperty(value = "雨水排水去向（1.纳管；2.入河；3.其他）")
    private Integer rainDestination;
    /**
     * 初期雨水收集池容量
     */
    @ExcelProperty(value = "初期雨水收集池容量")
    @ApiModelProperty(value = "初期雨水收集池容量")
    private BigDecimal primeRainCapacity;
    /**
     * 事故应急池容量
     */
    @ExcelProperty(value = "事故应急池容量")
    @ApiModelProperty(value = "事故应急池容量")
    private BigDecimal accidentEmergencyCapacity;
    /**
     * 是否涉水企业（0.否；1.是）
     */
    @ExcelProperty(value = "是否涉水企业:否,是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_is_water")
    @ApiModelProperty(value = "是否涉水企业（0.否；1.是）")
    private Integer isWater;
    /**
     * 是否重点企业（0.否；1.是）
     */
    @ExcelProperty(value = "是否重点企业:否,是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_is_important")
    @ApiModelProperty(value = "是否重点企业（0.否；1.是）")
    private Integer isImportantCompany;
    /**
     * 是否涉气企业（0.否；1.是）
     */
    @ExcelProperty(value = "是否涉气企业:否,是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_is_gas")
    @ApiModelProperty(value = "是否涉气企业（0.否；1.是）")
    private Integer isGasCompany;
    /**
     * 是否零直排创建企业（0.否；1.是）
     */
    @ExcelProperty(value = "是否零直排创建企业:否,是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_is_zero_direct")
    @ApiModelProperty(value = "是否零直排创建企业（0.否；1.是）")
    private Integer isZeroDirectCompany;
    /**
     * 是否涉固废企业（0.否；1.是）
     */
    @ExcelProperty(value = "是否涉固废企业:否,是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_is_solid_waste")
    @ApiModelProperty(value = "是否涉固废企业（0.否；1.是）")
    private Integer isSolidWasteCompany;
}
