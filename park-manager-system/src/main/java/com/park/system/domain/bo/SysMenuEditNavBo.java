package com.park.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： z
 * @date： 2022/1/12
 * @description：
 * @modifiedBy： z
 * @version: 1.0
 */
@Data
@ApiModel("菜单管理修改导航类型BO")
public class SysMenuEditNavBo {
    /**
     * 菜单ID
     */
    @ApiModelProperty(value = "菜单ID")
    @NotNull(message = "菜单ID不能为空")
    private Long menuId;


    @ApiModelProperty(value = "导航类型:1.系统管理,2.事件中心,3.智慧排水,4.污染源管控,5.驾驶舱,6.企业环保码,7.智慧河道,8.巡检中心")
    @NotNull(message = "导航类型不能为空")
    private Integer navigateType;
}
