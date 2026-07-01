package com.park.biz.controller.drain;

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

import com.park.biz.domain.bo.drain.DrainPumpStationArchivesBo;
import com.park.biz.domain.bo.drain.DrainPumpStationArchivesImportBo;
import com.park.biz.domain.entity.drain.DrainPumpStationArchives;
import com.park.biz.domain.vo.drain.DrainPumpStationArchivesVo;
import com.park.biz.service.drain.IDrainPumpStationArchivesService;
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
 * 智慧排水-泵站档案Controller
 *
 * @author yz
 * @date 2022-01-05
 */
@Validated
@Api(value = "智慧排水-泵站档案控制器", tags = { "智慧排水-泵站档案" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/drainPumpStationArchives")
public class DrainPumpStationArchivesController extends BaseController {

    private final IDrainPumpStationArchivesService iDrainPumpStationArchivesService;

    /**
     * 查询智慧排水-泵站档案列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询智慧排水-泵站档案列表")
    @GetMapping("/list")
    public TableDataInfo<DrainPumpStationArchivesVo> list(@Validated(QueryGroup.class) DrainPumpStationArchivesBo bo,
        PageQuery pageQuery) {
        return iDrainPumpStationArchivesService.queryPageList(bo, pageQuery);
    }

    /**
     * 泵站档案列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("泵站档案列表")
    @GetMapping("/allList")
    public AjaxResult<List<DrainPumpStationArchives>> allList(
        @Validated(QueryGroup.class) DrainPumpStationArchivesBo bo) {
        return AjaxResult.success(iDrainPumpStationArchivesService.allList(bo));
    }

    /**
     * 导出智慧排水-泵站档案列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出智慧排水-泵站档案列表")
    @Log(title = "智慧排水-泵站档案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated DrainPumpStationArchivesBo bo, HttpServletResponse response) {
        List<DrainPumpStationArchivesVo> list = iDrainPumpStationArchivesService.queryList(bo);
        ExcelUtil.exportExcel(list, "智慧排水-泵站档案", DrainPumpStationArchivesVo.class, response);
    }

    /**
     * 获取智慧排水-泵站档案详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取智慧排水-泵站档案详细信息")
    @GetMapping("/{id}")
    public AjaxResult<DrainPumpStationArchivesVo> getInfo(@ApiParam("主键")
    @NotNull(message = "主键不能为空")
    @PathVariable("id") Long id) {
        return AjaxResult.success(iDrainPumpStationArchivesService.queryById(id));
    }

    /**
     * 新增智慧排水-泵站档案
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增智慧排水-泵站档案")
    @Log(title = "智慧排水-泵站档案", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody DrainPumpStationArchivesBo bo) {
        return toAjax(iDrainPumpStationArchivesService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改智慧排水-泵站档案
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改智慧排水-泵站档案")
    @Log(title = "智慧排水-泵站档案", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody DrainPumpStationArchivesBo bo) {
        return toAjax(iDrainPumpStationArchivesService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除智慧排水-泵站档案
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除智慧排水-泵站档案")
    @Log(title = "智慧排水-泵站档案", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
    @NotEmpty(message = "主键不能为空")
    @PathVariable Long[] ids) {
        return toAjax(iDrainPumpStationArchivesService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "智慧排水-泵站档案", DrainPumpStationArchivesImportBo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "智慧排水-泵站档案", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<DrainPumpStationArchivesImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), DrainPumpStationArchivesImportBo.class, true);
        List<DrainPumpStationArchivesBo> list = BeanUtil.copyToList(excelResult.getList(),
            DrainPumpStationArchivesBo.class);
        list.forEach(bo -> {
            try {
                iDrainPumpStationArchivesService.insertByBo(bo);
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
