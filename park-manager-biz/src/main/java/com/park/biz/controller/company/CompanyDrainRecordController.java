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

import com.park.biz.domain.bo.company.CompanyDrainRecordBo;
import com.park.biz.domain.bo.company.CompanyDrainRecordImportBo;
import com.park.biz.domain.vo.company.CompanyDrainRecordVo;
import com.park.biz.domain.vo.company.CompanyWaterTrendVo;
import com.park.biz.service.company.ICompanyDrainRecordService;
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
import com.park.common.enums.CompanyDrainSourceEnum;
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
 * 企业排水量Controller
 *
 * @author park
 * @date 2022-01-04
 */
@Validated
@Api(value = "企业排水量控制器", tags = {"企业水平衡监管-排水量填报"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companyDrainRecord")
public class CompanyDrainRecordController extends BaseController {

    private final ICompanyDrainRecordService iCompanyDrainRecordService;

    /**
     * 查询企业排水量列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业排水量列表")
    @PreAuthorize("@ss.hasPermi('biz:companyDrainRecord:list')")
    @GetMapping("/list")
    public TableDataInfo<CompanyDrainRecordVo> list(@Validated(QueryGroup.class) CompanyDrainRecordBo bo, PageQuery pageQuery) {
        return iCompanyDrainRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出企业排水量列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业排水量列表")
    @PreAuthorize("@ss.hasPermi('biz:companyDrainRecord:export')")
    @Log(title = "企业排水量", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanyDrainRecordBo bo, HttpServletResponse response) {
        List<CompanyDrainRecordVo> list = iCompanyDrainRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业排水量", CompanyDrainRecordVo.class, response);
    }

    /**
     * 获取企业排水量详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业排水量详细信息")
    @PreAuthorize("@ss.hasPermi('biz:companyDrainRecord:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanyDrainRecordVo> getInfo(@ApiParam("主键")
                                                  @NotNull(message = "主键不能为空")
                                                  @PathVariable("id") Long id) {
        return AjaxResult.success(iCompanyDrainRecordService.queryById(id));
    }

    /**
     * 新增企业排水量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业排水量")
    @PreAuthorize("@ss.hasPermi('biz:companyDrainRecord:add')")
    @Log(title = "企业排水量", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanyDrainRecordBo bo) {
        bo.setDataSource(CompanyDrainSourceEnum.MANUAL.getCode());
        return toAjax(iCompanyDrainRecordService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业排水量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业排水量")
    @PreAuthorize("@ss.hasPermi('biz:companyDrainRecord:edit')")
    @Log(title = "企业排水量", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanyDrainRecordBo bo) {
        return toAjax(iCompanyDrainRecordService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业排水量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业排水量")
    @PreAuthorize("@ss.hasPermi('biz:companyDrainRecord:remove')")
    @Log(title = "企业排水量" , businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable Long[] ids) {
        return toAjax(iCompanyDrainRecordService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("排水趋势")
    @GetMapping("/drainTrend")
    public AjaxResult<List<CompanyWaterTrendVo>> drainTrend(CompanyDrainRecordBo bo) {
        return AjaxResult.success(iCompanyDrainRecordService.drainTrend(bo));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "企业排水量", CompanyDrainRecordImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "企业排水量", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<CompanyDrainRecordImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), CompanyDrainRecordImportBo.class, true);
        List<CompanyDrainRecordBo> list = BeanUtil.copyToList(excelResult.getList(), CompanyDrainRecordBo.class);
        list.forEach(bo -> {
            try {
                iCompanyDrainRecordService.insertByBo(bo);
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
