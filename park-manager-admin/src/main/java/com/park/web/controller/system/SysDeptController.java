package com.park.web.controller.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.service.company.ICompanyService;
import com.park.common.annotation.Encrypt;
import com.park.common.annotation.Log;
import com.park.common.constant.UserConstants;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.BusinessType;
import com.park.common.enums.DelFlagEnum;
import com.park.common.utils.StringUtils;
import com.park.system.domain.vo.SysDeptVo;
import com.park.system.service.ISysDeptService;
import com.park.system.service.ISysUserService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.util.ArrayUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 部门信息
 *
 * @author Xhao
 */
@Validated
@Api(value = "部门控制器", tags = { "部门管理" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/dept")
public class SysDeptController extends BaseController {

    private final ISysDeptService deptService;
    private final ISysUserService userService;
    private final ICompanyService companyService;

    /**
     * 获取部门列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取部门列表")
    @GetMapping("/list")
    public AjaxResult<List<SysDeptVo>> list(SysDept dept) {
        List<SysDept> depts = deptService.selectDeptList(dept);
        List<SysDeptVo> voList = depts.stream().map(sysDept -> {
                SysDeptVo vo = new SysDeptVo();
                BeanUtil.copyProperties(sysDept, vo, true);
                long companyCount = companyService.count(
                    Wrappers.<Company>query().lambda()
                        .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(Company::getDeptId, sysDept.getDeptId())
                );
                vo.setCompanyCount(companyCount);

                SysUser sysUser = userService.selectUserByUserName(sysDept.getLeader());
                if (sysUser != null) {
                    vo.setManagerName(sysUser.getNickName());
                }
                return vo;
            })
            .collect(Collectors.toList());
        return AjaxResult.success(voList);
    }

    /**
     * 查询部门列表（排除节点）
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询部门列表（排除节点）")
    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    @GetMapping("/list/exclude/{deptId}")
    public AjaxResult<List<SysDept>> excludeChild(
        @ApiParam("部门ID") @PathVariable(value = "deptId", required = false) Long deptId) {
        List<SysDept> depts = deptService.selectDeptList(new SysDept());
        depts.removeIf(d -> d.getDeptId().equals(deptId)
            || ArrayUtil.contains(StringUtils.split(d.getAncestors(), ","), deptId + ""));
        return AjaxResult.success(depts);
    }

    /**
     * 根据部门编号获取详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据部门编号获取详细信息")
    @PreAuthorize("@ss.hasPermi('system:dept:query')")
    @GetMapping(value = "/{deptId}")
    public AjaxResult<SysDept> getInfo(@ApiParam("部门ID") @PathVariable Long deptId) {
        deptService.checkDeptDataScope(deptId);
        return AjaxResult.success(deptService.selectDeptById(deptId));
    }

    /**
     * 获取部门下拉树列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取部门下拉树列表")
    @GetMapping("/treeselect")
    public AjaxResult<List<Tree<Long>>> treeselect(SysDept dept) {
        List<SysDept> depts = deptService.selectDeptList(dept);
        return AjaxResult.success(deptService.buildDeptTreeSelect(depts));
    }

    /**
     * 加载对应角色部门列表树
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("加载对应角色部门列表树")
    @GetMapping(value = "/roleDeptTreeselect/{roleId}")
    public AjaxResult<Map<String, Object>> roleDeptTreeselect(@ApiParam("角色ID") @PathVariable("roleId") Long roleId) {
        List<SysDept> depts = deptService.selectDeptList(new SysDept());
        Map<String, Object> ajax = new HashMap<>();
        ajax.put("checkedKeys", deptService.selectDeptListByRoleId(roleId));
        ajax.put("depts", deptService.buildDeptTreeSelect(depts));
        return AjaxResult.success(ajax);
    }

    /**
     * 新增部门
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增部门")
    @PreAuthorize("@ss.hasPermi('system:dept:add')")
    @Log(title = "部门管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult<Void> add(@Validated @RequestBody SysDept dept) {
        if (dept.getParentId() == null) {
            dept.setParentId(0L);
        }
        if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptNameUnique(dept))) {
            return AjaxResult.error("新增部门'" + dept.getDeptName() + "'失败，部门名称已存在");
        }
        return toAjax(deptService.insertDept(dept));
    }

    /**
     * 修改部门
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改部门")
    @PreAuthorize("@ss.hasPermi('system:dept:edit')")
    @Log(title = "部门管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult<Void> edit(@Validated @RequestBody SysDept dept) {
        if (dept.getParentId() == null) {
            dept.setParentId(0L);
        }
        if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptNameUnique(dept))) {
            return AjaxResult.error("修改部门'" + dept.getDeptName() + "'失败，部门名称已存在");
        } else if (dept.getParentId().equals(dept.getDeptId())) {
            return AjaxResult.error("修改部门'" + dept.getDeptName() + "'失败，上级部门不能是自己");
        } else if (StringUtils.equals(UserConstants.DEPT_DISABLE, dept.getStatus())
            && deptService.selectNormalChildrenDeptById(dept.getDeptId()) > 0) {
            return AjaxResult.error("该部门包含未停用的子部门！");
        }
        return toAjax(deptService.updateDept(dept));
    }

    /**
     * 删除部门
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除部门")
    @PreAuthorize("@ss.hasPermi('system:dept:remove')")
    @Log(title = "部门管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{deptId}")
    public AjaxResult<Void> remove(@ApiParam("部门ID串") @PathVariable Long deptId) {
        if (deptService.hasChildByDeptId(deptId)) {
            return AjaxResult.error("存在下级部门,不允许删除");
        }
        if (deptService.checkDeptExistUser(deptId)) {
            return AjaxResult.error("部门存在用户,不允许删除");
        }
        long companyCount = companyService.count(
            Wrappers.<Company>query().lambda()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(Company::getDeptId, deptId)
        );
        if (companyCount > 0) {
            return AjaxResult.error("该部门下方已关联企业，无法删除");
        }
        return toAjax(deptService.deleteDeptById(deptId));
    }
}
