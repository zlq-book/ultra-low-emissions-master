package com.park.biz.controller.company;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;
import org.springframework.web.multipart.MultipartFile;

import com.park.biz.domain.bo.company.CompanyUsewaterRecordBo;
import com.park.biz.domain.bo.company.CompanyUsewaterRecordImportBo;
import com.park.biz.domain.vo.company.CompanyUsewaterRecordVo;
import com.park.biz.domain.vo.company.CompanyWaterTrendVo;
import com.park.biz.service.company.ICompanyUsewaterRecordService;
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
import com.park.common.excel.ExcelResult;
import com.park.common.utils.poi.ExcelUtil;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 企业用水量Controller
 *
 * @author park
 * @date 2022-01-04
 */
@Validated
@Api(value = "企业用水量控制器", tags = { "企业水平衡监管-用水量填报" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyUsewaterRecord")
public class CompanyUsewaterRecordController extends BaseController {

    private final ICompanyUsewaterRecordService iCompanyUsewaterRecordService;

    /**
     * 查询企业用水量列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业用水量列表")
    @PreAuthorize("@ss.hasPermi('biz:companyUsewaterRecord:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyUsewaterRecordVo> list(@Validated(QueryGroup.class) CompanyUsewaterRecordBo bo,
        PageQuery pageQuery) {
        return iCompanyUsewaterRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出企业用水量列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业用水量列表")
    @PreAuthorize("@ss.hasPermi('biz:companyUsewaterRecord:export')")
    @Log(title = "企业用水量", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyUsewaterRecordBo bo, HttpServletResponse response) {
        List<CompanyUsewaterRecordVo> list = iCompanyUsewaterRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业用水量", CompanyUsewaterRecordVo.class, response);
    }

    /**
     * 获取企业用水量详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业用水量详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companyUsewaterRecord:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyUsewaterRecordVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyUsewaterRecordService.queryById(id));
    }

    /**
     * 新增企业用水量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业用水量")
    @PreAuthorize("@ss.hasPermi('biz:companyUsewaterRecord:add')")
    @Log(title = "企业用水量", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyUsewaterRecordBo bo) {
        return toAjax(iCompanyUsewaterRecordService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业用水量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业用水量")
    @PreAuthorize("@ss.hasPermi('biz:companyUsewaterRecord:edit')")
    @Log(title = "企业用水量", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyUsewaterRecordBo bo) {
        return toAjax(iCompanyUsewaterRecordService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业用水量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业用水量")
    @PreAuthorize("@ss.hasPermi('biz:companyUsewaterRecord:remove')")
    @Log(title = "企业用水量", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iCompanyUsewaterRecordService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("用水趋势")
    @GetMapping("/useWaterTrend")
    public AjaxResult<List<CompanyWaterTrendVo>> useWaterTrend(CompanyUsewaterRecordBo bo) {
        return AjaxResult.success(iCompanyUsewaterRecordService.useWaterTrend(bo));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "企业用水量", CompanyUsewaterRecordImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "企业用水量", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<CompanyUsewaterRecordImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), CompanyUsewaterRecordImportBo.class, true);
        List<CompanyUsewaterRecordBo> list = BeanUtil.copyToList(excelResult.getList(), CompanyUsewaterRecordBo.class);
        list.forEach(bo -> {
            try {
                iCompanyUsewaterRecordService.insertByBo(bo);
            } catch (Exception e) {
                excelResult.getErrorList().add(e.getMessage());
            }
        });
        if (CollectionUtil.isNotEmpty(excelResult.getErrorList())) {
            return AjaxResult.error(excelResult.getErrorList().stream().collect(Collectors.joining(",")));
        }
        return AjaxResult.success();
    }
}
