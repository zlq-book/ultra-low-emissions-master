package com.park.system.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 用户对象导入VO
 *
 * @author Xhao
 */

@Data
@NoArgsConstructor
// @Accessors(chain = true) // 导入不允许使用 会找不到set方法
public class SysUserImportVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 用户账号
     */
    @ExcelProperty(value = "用户账号")
    @NotNull(message = "用户账号不能为空")
    private String userName;

    /**
     * 用户名称
     */
    @ExcelProperty(value = "用户名称")
    @NotNull(message = "用户名称不能为空")
    private String nickName;

    /**
     * 用户邮箱
     */
    @ExcelProperty(value = "用户邮箱")
    private String email;

    /**
     * 手机号码
     */
    @ExcelProperty(value = "手机号码")
    @NotNull(message = "手机号码不能为空")
    private String phonenumber;

    /**
     * 角色权限
     */
    @ExcelProperty(value = "角色权限字符")
    @NotNull(message = "角色权限字符不能为空")
    private String roleKey;

}
