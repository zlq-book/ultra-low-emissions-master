package com.park.biz.controller.patrol;

import cn.hutool.core.bean.BeanUtil;
import com.park.biz.domain.bo.patrol.PatrolStaffAddBo;
import com.park.biz.domain.bo.patrol.PatrolStaffListBo;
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
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.utils.poi.ExcelUtil;
import com.park.system.domain.vo.SysUserExportVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import java.util.Arrays;
import java.util.List;

/**
 * 巡检公司人员Controller
 *
 * @author yz
 * @date 2022-01-15
 */
@Validated
@Api(value = "巡检公司人员控制器", tags = { "巡检管理-巡检公司人员" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/patrolStaff")
public class PatrolStaffController extends BaseController {

    private final IPatrolStaffService iPatrolStaffService;

    /**
     * 查询巡检公司人员列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询巡检公司人员列表")
    @GetMapping("/list")
    public TableDataInfo<SysUser> list(@Validated(QueryGroup.class) PatrolStaffListBo bo, PageQuery pageQuery) {
        return iPatrolStaffService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出巡检公司人员列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出巡检公司人员列表")
    @Log(title = "巡检公司人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PatrolStaffListBo bo, HttpServletResponse response) {
        List<SysUser> list = iPatrolStaffService.queryList(bo);
        List<SysUserExportVo> listVo = BeanUtil.copyToList(list, SysUserExportVo.class);
        ExcelUtil.exportExcel(listVo, "巡检公司人员", SysUserExportVo.class, response);
    }

    /**
     * 新增巡检公司人员
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增巡检公司人员")
    @Log(title = "巡检公司人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody PatrolStaffAddBo bo) {
        return toAjax(iPatrolStaffService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 删除巡检公司人员
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除巡检公司人员")
    @Log(title = "巡检公司人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iPatrolStaffService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("冻结巡检人员")
    @RepeatSubmit()
    @PutMapping("/freeze")
    public AjaxResult<Void> freeze(@RequestBody BasePostBo bo) {
        iPatrolStaffService.freeze(bo.getId());
        return success();
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("启用巡检人员")
    @RepeatSubmit()
    @PutMapping("/enable")
    public AjaxResult<Void> enable(@RequestBody BasePostBo bo) {
        iPatrolStaffService.enable(bo.getId());
        return success();
    }
}
