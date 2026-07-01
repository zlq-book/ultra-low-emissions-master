package com.park.biz.controller.patrol;

import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.patrol.PatrolCompanyBo;
import com.park.biz.domain.vo.patrol.PatrolCompanyVo;
import com.park.biz.manager.UserManager;
import com.park.biz.service.patrol.IPatrolCompanyService;
import com.park.biz.service.patrol.IPatrolStaffService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.BasePostBo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 巡检公司管理Controller
 *
 * @author yz
 * @date 2022-01-15
 */
@Validated
@Api(value = "巡检公司接口", tags = { "巡检管理-巡检公司" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/patrolCompany")
public class PatrolCompanyController extends BaseController {

    private final IPatrolCompanyService iPatrolCompanyService;
    private final IPatrolStaffService iPatrolStaffService;
    private final UserManager userManager;

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询可用巡检管理员")
    @GetMapping("/availablePatrolCompanyManager")
    public AjaxResult<List<SysUser>> availablePatrolCompanyManager(
        @RequestParam(required = false) Long patrolCompanyId) {
        return AjaxResult.success(iPatrolStaffService.availablePatrolCompanyManager(patrolCompanyId));
    }

    /**
     * 查询巡检公司管理列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询巡检公司管理列表")
    @GetMapping("/list")
    public TableDataInfo<PatrolCompanyVo> list(@Validated(QueryGroup.class) PatrolCompanyBo bo, PageQuery pageQuery) {
        return iPatrolCompanyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出巡检公司管理列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出巡检公司管理列表")
    @Log(title = "巡检公司管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PatrolCompanyBo bo, HttpServletResponse response) {
        List<PatrolCompanyVo> list = iPatrolCompanyService.queryList(bo);
        ExcelUtil.exportExcel(list, "巡检公司管理", PatrolCompanyVo.class, response);
    }

    /**
     * 获取巡检公司管理详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取巡检公司管理详细信息")
    @GetMapping("/{id}")
    public AjaxResult<PatrolCompanyVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iPatrolCompanyService.queryById(id));
    }

    /**
     * 新增巡检公司管理
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增巡检公司管理")
    @Log(title = "巡检公司管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody PatrolCompanyBo bo) {
        return toAjax(iPatrolCompanyService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改巡检公司管理
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改巡检公司管理")
    @Log(title = "巡检公司管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody PatrolCompanyBo bo) {
        return toAjax(iPatrolCompanyService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除巡检公司管理
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除巡检公司管理")
    @Log(title = "巡检公司管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iPatrolCompanyService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("冻结巡检公司")
    @RepeatSubmit()
    @PutMapping("/freeze")
    public AjaxResult<Void> freeze(@RequestBody BasePostBo bo) {
        iPatrolCompanyService.freeze(bo.getId());
        return success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("启用巡检公司")
    @RepeatSubmit()
    @PutMapping("/enable")
    public AjaxResult<Void> enable(@RequestBody BasePostBo bo) {
        iPatrolCompanyService.enable(bo.getId());
        return success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("获取当前登录用户巡检公司")
    @GetMapping("/loginUserPatrolCompany")
    public AjaxResult loginUserPatrolCompanyId() {
        Long loginUserPatrolCompanyId = userManager.getLoginUserPatrolCompanyId();
        if (loginUserPatrolCompanyId != null) {
            return AjaxResult.success(iPatrolCompanyService.queryById(loginUserPatrolCompanyId));
        }
        return AjaxResult.success();
    }
}
