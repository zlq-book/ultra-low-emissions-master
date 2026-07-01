package com.park.system.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.common.annotation.DataColumn;
import com.park.common.annotation.DataPermission;
import com.park.common.core.domain.entity.SysRole;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色表 数据层
 *
 * @author Xhao
 */
public interface SysRoleMapper extends BaseMapperPlus<SysRole> {

    @DataPermission({
        @DataColumn(key = "deptName", value = "d.dept_id")
    })
    Page<SysRole> selectPageRoleList(@Param("page") Page<SysRole> page, @Param("role") SysRole role);

    /**
     * 根据条件分页查询角色数据
     *
     * @param role 角色信息
     * @return 角色数据集合信息
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "d.dept_id")
    })
    List<SysRole> selectRoleList(SysRole role);

    /**
     * 根据用户ID查询角色
     *
     * @param userId 用户ID
     * @return 角色列表
     */
    List<SysRole> selectRolePermissionByUserId(Long userId);


    /**
     * 根据用户ID获取角色选择框列表
     *
     * @param userId 用户ID
     * @return 选中角色ID列表
     */
    List<Long> selectRoleListByUserId(Long userId);

    /*
     * 根据用户id获取角色key列表
     * @author fanxq
     * @param userId
     * @return java.util.List<java.lang.String>
     * @exception
     * @date 2023/8/25 10:41
     */
    List<String> selectRoleKeysByUserId(Long userId);

    /**
     * 根据用户ID查询角色
     *
     * @param userName 用户名
     * @return 角色列表
     */
    List<SysRole> selectRolesByUserName(String userName);

}
