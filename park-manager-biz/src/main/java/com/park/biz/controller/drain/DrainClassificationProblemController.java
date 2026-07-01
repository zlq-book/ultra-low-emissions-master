package com.park.biz.controller.drain;

import com.park.biz.domain.bo.alarm.AlarmPlanBo;
import com.park.biz.domain.bo.company.CompanyBo;
import com.park.biz.domain.bo.drain.DrainClassificationProblemBo;
import com.park.biz.domain.vo.alarm.AlarmPlanVo;
import com.park.biz.domain.vo.company.CompanyVo;
import com.park.biz.domain.vo.drain.DrainClassificationProblemVo;
import com.park.biz.service.drain.IDrainClassificationProblemService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Arrays;
import java.util.List;

/**
 * @ClassName DrainClassificationProblemController
 * @Description 排口分级管理问题控制器
 * @Author fanxq
 * @Date 2024/9/11 11:18
 * @Version 1.0
 */
@Validated
@Api(value = "排口分级管理问题控制器", tags = {"排口分级管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/drainClassificationProblem")
public class DrainClassificationProblemController extends BaseController {

    private final IDrainClassificationProblemService iDrainClassificationProblemService;


    /*
     * 查询排口问题列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationProblemVo>
     * @exception
     * @date 2024/9/11 14:40
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询排口问题列表")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:list')")
    @GetMapping("/list")
    public TableDataInfo<DrainClassificationProblemVo> list(@Validated(QueryGroup.class) DrainClassificationProblemBo bo, PageQuery pageQuery) {
        return iDrainClassificationProblemService.queryPageList(bo, pageQuery);
    }

    /*
     * 获取排口问题详细信息
     * @author fanxq
     * @param id
     * @return com.park.common.core.domain.AjaxResult<com.park.biz.domain.vo.drain.DrainClassificationProblemVo>
     * @exception
     * @date 2024/9/11 14:40
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取排口问题详细信息")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:query')")
    @GetMapping("/{id}")
    public AjaxResult<DrainClassificationProblemVo> getInfo(@ApiParam("主键")
                                           @NotNull(message = "主键不能为空")
                                           @PathVariable("id") Long id) {
        return AjaxResult.success(iDrainClassificationProblemService.queryById(id));
    }

    /*
     * 查看排口问题
     * @author fanxq
     * @param id
     * @return com.park.common.core.domain.AjaxResult<com.park.biz.domain.vo.drain.DrainClassificationProblemVo>
     * @exception
     * @date 2024/9/12 10:37
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查看排口问题")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:view')")
    @GetMapping("/view/{id}")
    public AjaxResult<DrainClassificationProblemVo> getView(@ApiParam("主键")
                                                            @NotNull(message = "主键不能为空")
                                                            @PathVariable("id") Long id) {
        return AjaxResult.success(iDrainClassificationProblemService.view(id));
    }
    /*
     * 新增排口问题
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/11 14:40
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增排口问题")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:add')")
    @Log(title = "问题", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody DrainClassificationProblemBo bo) {
        return toAjax(iDrainClassificationProblemService.insertByBo(bo) ? 1 : 0);
    }

    /*
     * 修改排口问题
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/11 14:40
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改排口问题")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:edit')")
    @Log(title = "排口问题", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody DrainClassificationProblemBo bo) {
        return toAjax(iDrainClassificationProblemService.updateByBo(bo) ? 1 : 0);
    }

    /*
     * 删除排口问题
     * @author fanxq
     * @param ids
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/11 14:40
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除排口问题")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:remove')")
    @Log(title = "排口问题", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iDrainClassificationProblemService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /*
     * 导出排口问题
     * @author fanxq
     * @param bo
     * @param response
     * @exception
     * @date 2024/9/14 15:19
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出排口问题")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:export')")
    @Log(title = "排口问题", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated DrainClassificationProblemBo bo, HttpServletResponse response) {
        List<DrainClassificationProblemVo> list = iDrainClassificationProblemService.queryList(bo);
        ExcelUtil.exportExcel(list, "排口", DrainClassificationProblemVo.class, response);
    }

    /*
     * 排口问题处置
     * @author fanxq
     * @param bo
     * @return com.park.common.core.domain.AjaxResult<java.lang.Void>
     * @exception
     * @date 2024/9/14 15:19
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("排口问题处置")
    @PreAuthorize("@ss.hasPermi('biz:drainClassificationProblem:dispose')")
    @Log(title = "排口问题", businessType = BusinessType.EXPORT)
    @RepeatSubmit()
    @PostMapping("/dispose")
    public AjaxResult<Void> dispose(@RequestBody DrainClassificationProblemBo bo) {
        iDrainClassificationProblemService.dispose(bo);
        return success();
    }
}
