package com.park.biz.controller.emission;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.park.biz.domain.bo.emission.LowOrganizedEmissionBo;
import com.park.biz.domain.bo.emission.LowOrganizedEmissionImportBo;
import com.park.biz.domain.bo.transport.LowNonRoadMachineBo;
import com.park.biz.domain.entity.emission.LowOrganizedEmission;
import com.park.biz.domain.vo.emission.LowOrganizedEmissionVo;
import com.park.biz.domain.vo.transport.LowNonRoadMachineVo;
import com.park.biz.service.emission.ILowOrganizedEmissionService;
import com.park.common.annotation.Log;
import com.park.common.annotation.RepeatSubmit;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import com.park.common.enums.BusinessType;
import com.park.common.excel.ExcelResult;
import com.park.common.utils.poi.ExcelUtil;
import io.swagger.annotations.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


/**
 *
 */

@Validated
@Api(value = "有组织排放设备", tags = { "有组织排放设备管理" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/organized-emission-equipment")
public class LowOrganizedEmissionController extends BaseController {

    private final ILowOrganizedEmissionService iLowOrganizedEmissionService;


    @com.park.common.annotation.Encrypt
    @ApiOperation("新增有组织排放设备信息")
    @Log(title = "有组织排放设备信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/add")
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody LowOrganizedEmissionBo bo) {
        return toAjax(iLowOrganizedEmissionService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 编辑更新非道路移动机械台账
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改有组织排放设备信息")
    @PreAuthorize("@ss.hasPermi('system:info:edit')")
    @Log(title = "有组织排放设备信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/edit")
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody LowOrganizedEmissionBo bo) {
        return toAjax(iLowOrganizedEmissionService.updateByBo(bo) ? 1 : 0);
    }


    @com.park.common.annotation.Encrypt
    @ApiOperation("查询有组织排放设备列表")
    @GetMapping("/list")
    public TableDataInfo<LowOrganizedEmissionVo> list( String keyword , PageQuery pageQuery){
        return iLowOrganizedEmissionService.selectByKeyword(keyword , pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("批量删除有组织排放设备")
    @PreAuthorize("@ss.hasPermi('biz:lowOrganizedEmission:remove')")
    @Log(title = "删除非道路移动机械台账", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iLowOrganizedEmissionService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }


    @com.park.common.annotation.Encrypt
    @ApiOperation("下载模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "有组织排放设备", LowOrganizedEmissionImportBo.class, response);
    }


    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "有组织排放设备", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<LowOrganizedEmissionImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(),LowOrganizedEmissionImportBo.class, true);
        List<LowOrganizedEmissionBo> list = BeanUtil.copyToList(excelResult.getList(),
            LowOrganizedEmissionBo.class);
        list.forEach(bo -> {
            try {
                iLowOrganizedEmissionService.insertByBo(bo);
            } catch (Exception e) {
                excelResult.getErrorList().add(e.getMessage());
            }
        });
        if (CollectionUtil.isNotEmpty(excelResult.getErrorList())) {
            return AjaxResult.error(excelResult.getErrorList().stream().collect(Collectors.joining(",")));
        }
        return AjaxResult.success();
    }


    @com.park.common.annotation.Encrypt
    @ApiOperation("导出有组织排放设备列表")
    @PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "有组织排放设备", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated @ModelAttribute LowOrganizedEmissionBo bo, HttpServletResponse response, String keyword) {

        List<LowOrganizedEmissionVo> list = iLowOrganizedEmissionService.selectList(keyword);
        ExcelUtil.exportExcel(list, "有组织排放设备", LowOrganizedEmissionVo.class, response);
    }



}
