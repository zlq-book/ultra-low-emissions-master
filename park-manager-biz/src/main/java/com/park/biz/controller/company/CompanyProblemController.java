package com.park.biz.controller.company;

import com.park.biz.domain.bo.company.CompanyProblemBo;
import com.park.biz.domain.vo.company.CompanyProblemVo;
import com.park.biz.domain.vo.company.CompanyRectificationRecordsVo;
import com.park.biz.service.company.ICompanyProblemService;
import com.park.biz.service.company.ICompanyRectificationRecordsService;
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
 * 企业问题发现Controller
 *
 * @author cdl
 * @date 2024-05-30
 */
@Validated
@Api(value = "企业问题发现控制器", tags = { "企业分级管理-问题发现"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyProblem")
public class CompanyProblemController extends BaseController {

    private final ICompanyProblemService icompanyProblemService;
    private final ICompanyRectificationRecordsService iCompanyRectificationRecordsService;

    /**
     * 查询企业问题发现列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业问题发现分页列表")
    @GetMapping("/list")
    public TableDataInfo<CompanyProblemVo> list(@Validated(QueryGroup.class) CompanyProblemBo bo, PageQuery pageQuery) {
        return icompanyProblemService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取全部企业问题发现
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业问题发现")
    @GetMapping("/all")
    public AjaxResult<List<CompanyProblemVo>> all() {
        return AjaxResult.success(icompanyProblemService.all());
    }

    /**
     * 获取企业详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业问题发现详细信息")
//    @PreAuthorize("@ss.hasPermi('biz:companyProblem:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyProblemVo> getInfo(@ApiParam("主键")
                                         @NotNull(message = "主键不能为空")
                                         @PathVariable("id") Long id) {
        return AjaxResult.success(icompanyProblemService.queryById(id));
    }

    /**
     * 新增企业问题发现
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业问题发现")
    @PreAuthorize("@ss.hasPermi('biz:companyProblem:add')")
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyProblemBo bo) {
        return toAjax(icompanyProblemService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业问题发现")
    @PreAuthorize("@ss.hasPermi('biz:companyProblem:edit')")
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyProblemBo bo) {
        return toAjax(icompanyProblemService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业问题发现")
    @PreAuthorize("@ss.hasPermi('biz:companyProblem:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(icompanyProblemService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("根据条件查询企业问题发现列表")
    @GetMapping("/queryList")
    public AjaxResult<List<CompanyProblemVo>> queryList(@Validated(QueryGroup.class) CompanyProblemBo bo) {
        List<CompanyProblemVo> list = icompanyProblemService.queryList(bo);
        return AjaxResult.success(list);
    }

    /**
     * 获取企业问题整改记录
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业问题整改记录")
    @GetMapping("/queryByProblemId")
    public AjaxResult<List<CompanyRectificationRecordsVo>> getRecordsInfo(Long id) {
        return AjaxResult.success(iCompanyRectificationRecordsService.queryByIndexId(id,1));
    }

    /**
     * 导出企业生问题列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业生问题列表")
    @PreAuthorize("@ss.hasPermi('biz:companyProblem:export')")
    @Log(title = "企业问题列表信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyProblemBo bo, HttpServletResponse response) {
        List<CompanyProblemVo> list = icompanyProblemService.queryList(bo);
        for(CompanyProblemVo vo : list){
            if(vo.getRectificationStatus().equals("1")){
                vo.setRectificationStatus("已完成");
            }else{
                vo.setRectificationStatus("未完成");
            }
        }
        ExcelUtil.exportExcel(list, "企业问题列表信息", CompanyProblemVo.class, response);
    }
}
