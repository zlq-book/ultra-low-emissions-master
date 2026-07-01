package com.park.biz.controller.company;

import cn.hutool.core.collection.CollectionUtil;
import com.park.biz.domain.bo.company.CompanyBo;
import com.park.biz.domain.bo.company.CompanySpecialBo;
import com.park.biz.domain.bo.company.CompanySpecialImportBo;
import com.park.biz.domain.vo.company.CompanyProblemVo;
import com.park.biz.domain.vo.company.CompanyRectificationRecordsVo;
import com.park.biz.domain.vo.company.CompanySpecialVo;
import com.park.biz.domain.vo.company.CompanyVo;
import com.park.biz.service.company.ICompanyRectificationRecordsService;
import com.park.biz.service.company.ICompanyService;
import com.park.biz.service.company.ICompanySpecialService;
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
import com.park.common.exception.ServiceException;
import com.park.common.utils.BeanCopyUtils;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 企业专项整治Controller
 *
 * @author cdl
 * @date 2024-05-28
 */
@Validated
@Api(value = "企业专项整治控制器", tags = { "企业分级管理-专项整治"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/companySpecial")
public class CompanySpecialController extends BaseController {

    private final ICompanySpecialService icompanySpecialService;
    private final ICompanyService iCompanyService;
    private final ICompanyRectificationRecordsService iCompanyRectificationRecordsService;

    /**
     * 查询企业列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询企业专项整治分页列表")
    @GetMapping("/list")
    public TableDataInfo<CompanySpecialVo> list(@Validated(QueryGroup.class) CompanySpecialBo bo, PageQuery pageQuery) {
        return icompanySpecialService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取全部企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取全部企业专项整治")
    @GetMapping("/all")
    public AjaxResult<List<CompanySpecialVo>> all() {
        return AjaxResult.success(icompanySpecialService.all());
    }


    /**
     * 获取企业专项整治详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业专项整治详细信息")
//    @PreAuthorize("@ss.hasPermi('biz:companySpecial:query')")
    @GetMapping("/{id}")
    public AjaxResult<CompanySpecialVo> getInfo(@ApiParam("主键")
                                                @NotNull(message = "主键不能为空")
                                                @PathVariable("id") Long id) {
        return AjaxResult.success(icompanySpecialService.queryById(id));
    }

    /**
     * 新增企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增企业专项整治")
    @PreAuthorize("@ss.hasPermi('biz:companySpecial:add')")
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody CompanySpecialBo bo) {
        return toAjax(icompanySpecialService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改企业专项整治")
    @PreAuthorize("@ss.hasPermi('biz:companySpecial:edit')")
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody CompanySpecialBo bo) {
        return toAjax(icompanySpecialService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除企业
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除企业专项整治")
    @PreAuthorize("@ss.hasPermi('biz:companySpecial:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(icompanySpecialService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("根据条件查询企业专项整治列表")
    @GetMapping("/queryList")
    public AjaxResult<List<CompanySpecialVo>> queryList(@Validated(QueryGroup.class) CompanySpecialBo bo) {
        List<CompanySpecialVo> list = icompanySpecialService.queryList(bo);
        return AjaxResult.success(list);
    }

    /**
     * 导出企业专项整治列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出企业专项整治列表")
    @PreAuthorize("@ss.hasPermi('biz:companySpecial:export')")
    @Log(title = "企业专项整治列表信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated CompanySpecialBo bo, HttpServletResponse response) {
        List<CompanySpecialVo> list = icompanySpecialService.queryList(bo);
        for(CompanySpecialVo vo : list){
            if(vo.getRectificationStatus().equals("1")){
                vo.setRectificationStatus("已完成");
            }else{
                vo.setRectificationStatus("未完成");
            }
        }
        ExcelUtil.exportExcel(list, "企业专项整治列表信息", CompanySpecialVo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "专项整治", CompanySpecialImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),})
    @Log(title = "专项整治", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<CompanySpecialImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), CompanySpecialImportBo.class, true);
        for (int i = 0; i < excelResult.getList().size(); i++) {
            try {
                CompanySpecialImportBo companySpecialImportBo = excelResult.getList().get(i);
                CompanySpecialBo bo = BeanCopyUtils.copy(companySpecialImportBo, CompanySpecialBo.class);
                bo.setRectificationStatus("0");
                CompanyBo company = new CompanyBo();
                company.setCompanyName(bo.getCompanyName());
                List<CompanyVo> queryList = iCompanyService.queryList(company);
                if(queryList.size()<=0){
                    throw new ServiceException(bo.getCompanyName()+"不存在");
                }
                bo.setCompanyId(queryList.get(0).getId());
                icompanySpecialService.insertByBo(bo);
            } catch (Exception e) {
                excelResult.getErrorList().add("第" + (i + 1) + "行数据错误：" + e.getMessage());
            }
        }
        if (CollectionUtil.isNotEmpty(excelResult.getErrorList())) {
            return AjaxResult.error(excelResult.getErrorList().stream().collect(Collectors.joining(",")));
        }
        return AjaxResult.success("成功导入"+excelResult.getList().size()+"条");
    }

    /**
     * 获取企业专项整治整改记录
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取企业专项整治整改记录")
    @GetMapping("/queryBySpecialId")
    public AjaxResult<List<CompanyRectificationRecordsVo>> getRecordsInfo(Long id) {
        return AjaxResult.success(iCompanyRectificationRecordsService.queryByIndexId(id,0));
    }
}
