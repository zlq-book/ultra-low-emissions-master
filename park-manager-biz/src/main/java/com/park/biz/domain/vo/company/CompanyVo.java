package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 企业视图对象 company
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业视图对象")
@ExcelIgnoreUnannotated
public class CompanyVo {

	private static final long serialVersionUID = 1L;

    /**
     * id
     */
	@ApiModelProperty("id")
	private Long id;

    /**
     * 企业名称
     */
	@ExcelProperty(value = "企业名称")
	@ApiModelProperty("企业名称")
	private String companyName;

    /**
     * 信用代码
     */
	@ExcelProperty(value = "信用代码")
	@ApiModelProperty("信用代码")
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
    @ExcelProperty(value = "排放类型:废水废气,废水,废气", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_emission_type")
	@ApiModelProperty("排放类型:1.废水废气,2.废水,3.废气")
	private Integer emissionType;

    /**
     * 厂区面积(单位m2)
     */
	@ExcelProperty(value = "厂区面积(单位m2)")
	@ApiModelProperty("厂区面积(单位m2)")
	private String companyArea;

    /**
     * 所属部门id
     */
	@ApiModelProperty("所属部门id")
	private Long deptId;

    /**
     * 所属部门
     */
	@ExcelProperty(value = "所属部门")
	@ApiModelProperty("所属部门")
	private String deptName;

    /**
     * 管理人员id
     */
	@ApiModelProperty("管理人员id")
	private Long manageUserId;

    /**
     * 管理人员
     */
	@ExcelProperty(value = "企业负责人")
	@ApiModelProperty("管理人员")
	private String manageUserName;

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
     * 联系方式
     */
	@ExcelProperty(value = "联系方式")
	@ApiModelProperty("联系方式")
	private String companyPhone;

    /**
     * 图片
     */
	@ApiModelProperty("图片")
	private String companyImg;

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
     * 企业位置
     */
	@ExcelProperty(value = "企业位置")
	@ApiModelProperty("企业位置")
	private String companyPosition;

    /**
     * 通讯地址
     */
	@ExcelProperty(value = "通讯地址")
	@ApiModelProperty("通讯地址")
	private String companyAddress;

    /**
     * 企业生产信息
     */
	@ApiModelProperty("企业生产信息")
	private List<CompanyProductVo> companyProductVoList;

    /**
     * 企业排污信息
     */
	@ApiModelProperty("企业排污信息")
	private List<CompanySewageVo> companySewageVoList;

    /**
     * 企业排污许可
     */
	@ApiModelProperty("企业排污许可")
	private List<CompanySewageLicenseVo> companySewageLicenseVoList;

    /**
     * 企业排水许可
     */
	@ApiModelProperty("企业排水许可")
	private List<CompanyDrainLicenseVo> companyDrainLicenseVoList;

    /**
     * 企业建设项目
     */
	@ApiModelProperty("企业建设项目")
	private List<CompanyProjectVo> companyProjectVoList;

    /**
     * 企业环保验收
     */
	@ApiModelProperty("企业环保验收")
	private List<CompanyEpAcceptanceVo> companyEpAcceptanceVoList;

    /**
     * 企业应急预案
     */
	@ApiModelProperty("企业应急预案")
	private List<CompanyEmergencyPlanVo> companyEmergencyPlanVoList;

    /**
     * 企业信访投诉
     */
	@ApiModelProperty("企业信访投诉")
	private List<CompanyComplaintVo> companyComplaintVoList;

    /**
     * 企业环保设施
     */
	@ApiModelProperty("企业环保设施")
	private List<CompanyEpFacilityVo> companyEpFacilityVoList;

    /**
     * 入河排口档案
     */
	@ApiModelProperty("入河排口档案")
	private List<DrainIntoRiverArchivesVo> drainIntoRiverArchivesVoList;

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
     * 区域id
     */
    @ApiModelProperty(value = "区域id")
    private Long areaId;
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
    /**
     * 营业执照
     */
    @ApiModelProperty(value = "营业执照")
    private String businessLicense;
}
