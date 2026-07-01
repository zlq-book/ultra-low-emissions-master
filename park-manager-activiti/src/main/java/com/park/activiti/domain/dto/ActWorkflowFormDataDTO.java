package com.park.activiti.domain.dto;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 *
 * @Author: WenWeiJing
 * @Date: 2022/1/17
 */
@Data
@ApiModel(value = "动态表单数据",
    description ="说明：1.被隐藏控件数据勿返回至后端\n" +
    "2.前台按顺序展示表单，且按后台返回顺序提交表单\n" +
    "3.后端返回至前端的数据除了value值以外，其它属性原样传给后端" )
public class ActWorkflowFormDataDTO extends BaseEntity {

    /**
     * 说明：1.被隐藏控件数据勿返回至后端
     *      2.前台按顺序展示表单，且按后台返回顺序提交表单
     *      3.后端返回至前端的数据除了value值以外，其它属性原样传给后端
     */

    private static final long serialVersionUID = 1L;

    /** 表单id */
    @ApiModelProperty(value = "表单id", required = true)
    @NotNull(message = "表单id不能为空", groups = { AddGroup.class})
    private String controlId;
    /** 表单类型 */
    @ApiModelProperty(value = "表单类型", required = true)
    @NotNull(message = "表单类型不能为空", groups = { AddGroup.class})
    private String controlType;


    /** 表单类型为date的日期格式，例如yyyy-MM-dd HH:mm:ss **/
    @ApiModelProperty(value = "表单类型日期格式")
    private String datePattern;



    /** 表单类型为select时是否支持搜索 */
    @ApiModelProperty(value = "表单类型为select时是否支持搜索")
    private Boolean isSearch;
    /** 表单类型为select时是否支持多选 */
    @ApiModelProperty(value = "表单类型为select时是否支持多选")
    private Boolean isMultipleSelect;

    /** 表单类型为file时是否支持多文件*/
    @ApiModelProperty(value = "表单类型为file时是否支持多文件")
    private Boolean isMultipleFile;

    /** 表单类型为file时是否为图片*/
    @ApiModelProperty(value = "表单类型为file时是否为图片")
    private Boolean isImg;

    /** 表单是否是参数 */
    @ApiModelProperty(value = "表单是否是参数")
    private Boolean controlIsParam;

    /** 表单默认值 select默认值也是此字段 */
    @ApiModelProperty(value = "表单默认值 select默认值也是此字段")
    private String controlDefault;
    /** 为radio时选项值  例如：通过,true;不通过,false(;分隔多个选项 ,分隔显示名称和value) **/
    @ApiModelProperty(value = "为radio时选项值  例如：通过,true;不通过,false(;分隔多个选项 ,分隔显示名称和value)")
    private String radioList;

    /** 是否是绑定显示别的元素，可绑定显示多个,多个id的值逗号分隔  如果值为none则表示无需显示select */
    @ApiModelProperty(value = "是否是绑定显示别的元素，可绑定显示多个,多个id的值逗号分隔  如果值为none则表示无需显示select")
    private Boolean isBindSelect;
    /** 是否是被绑定显示的元素 */
    @ApiModelProperty(value = "是否是被绑定显示的元素")
    private Boolean isByBind;
    /** 显示的元素是否是必填元素 隐藏元素则非必填*/
    @ApiModelProperty(value = "显示的元素是否是必填元素 隐藏元素则非必填")
    private Boolean required;


    /** 表单名称 */
    @ApiModelProperty(value = "表单名称",required = true)
    @NotNull(message = "表单名称不能为空", groups = { AddGroup.class})
    private String controlLabel;
    /** 表单值 */
    @ApiModelProperty(value = "表单值",required = true)
    private String controlValue;
    /** 表单select值 */
    @ApiModelProperty(value = "表单select值")
    private List<String> selectControlValue;
    /** 表单select列表值 */
    @ApiModelProperty(value = "表单select列表值")
    private List<SelectValue> selectControlList;
}
