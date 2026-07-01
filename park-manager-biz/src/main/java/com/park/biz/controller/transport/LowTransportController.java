package com.park.biz.controller.transport;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.park.biz.domain.bo.transport.LowTransportBo;
import com.park.biz.domain.bo.transport.LowTransportImportBo;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.transport.LowTransportVo;
import com.park.biz.service.transport.ILowTransportService;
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
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @ClassName LowTransportController
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 9:59
 * @Version 1.0
 */
@Validated
@Api(value = "运输台账控制器", tags = { "超低排放-运输台账" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/lowTransport")
public class LowTransportController extends BaseController {

    private final ILowTransportService iLowTransportService;

    /**
     * @param bo
	 * @param pageQuery
     * @return TableDataInfo<LowTransportVo>
     * @author fanxq
     * @date 2026/3/23
     * @description 查询运输台账
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询运输台账")
    @PreAuthorize("@ss.hasPermi('biz:lowTransport:list')")
    @GetMapping("/list")
    public TableDataInfo<LowTransportVo> list(@Validated(QueryGroup.class) LowTransportBo bo, PageQuery pageQuery) {
        return iLowTransportService.queryPageList(bo, pageQuery);
    }

    /**
     * @param id
     * @return AjaxResult<LowTransportVo>
     * @author fanxq
     * @date 2026/3/23
     * @description 获取运输台账详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取运输台账详细信息")
    @PreAuthorize("@ss.hasPermi('biz:lowTransport:query')")
    @GetMapping("/{id}")
    public AjaxResult<LowTransportVo> getInfo(@ApiParam("主键")
                                                @NotNull(message = "主键不能为空")
                                                @PathVariable("id") Long id) {
        return AjaxResult.success(iLowTransportService.queryById(id));
    }

    /**
     * @param bo
	 * @param response
     * @return void
     * @author fanxq
     * @date 2026/3/23
     * @description 导出运输台账列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出运输台账列表")
    @PreAuthorize("@ss.hasPermi('biz:companyProject:export')")
    @Log(title = "运输台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated LowTransportBo bo, HttpServletResponse response) {
        List<LowTransportVo> list = iLowTransportService.queryList(bo);
        ExcelUtil.exportExcel(list, "运输台账", LowTransportVo.class, response);
    }

    /**
     * @param bo
     * @return AjaxResult<Void>
     * @author fanxq
     * @date 2026/3/23
     * @description 新增运输台账
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增运输台账")
    @PreAuthorize("@ss.hasPermi('biz:lowTransport:add')")
    @Log(title = "运输台账", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody LowTransportBo bo) {
        return toAjax(iLowTransportService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * @param bo
     * @return AjaxResult<Void>
     * @author fanxq
     * @date 2026/3/23
     * @description 修改运输台账
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改运输台账")
    @PreAuthorize("@ss.hasPermi('biz:lowTransport:edit')")
    @Log(title = "运输台账", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody LowTransportBo bo) {
        return toAjax(iLowTransportService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * @param ids
     * @return AjaxResult<Void>
     * @author fanxq
     * @date 2026/3/23
     * @description 删除运输台账
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除运输台账")
    @PreAuthorize("@ss.hasPermi('biz:lowTransport:remove')")
    @Log(title = "运输台账", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                   @NotEmpty(message = "主键不能为空")
                                   @PathVariable Long[] ids) {
        return toAjax(iLowTransportService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * @param response
     * @return void
     * @author fanxq
     * @date 2026/3/23
     * @description 下载导入模板
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "运输台账", LowTransportImportBo.class, response);
    }

    /**
     * @param file
     * @return AjaxResult
     * @author fanxq
     * @date 2026/3/23
     * @description 导入数据
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导入数据")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),
    })
    @Log(title = "运输台账", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<LowTransportImportBo> excelResult =
            ExcelUtil.importExcel(file.getInputStream(), LowTransportImportBo.class, true);
        List<LowTransportBo> list = BeanUtil.copyToList(excelResult.getList(), LowTransportBo.class);
        list.forEach(bo -> {
            try {
                iLowTransportService.matchInsert(bo);
            } catch (Exception e) {
                excelResult.getErrorList().add(e.getMessage());
            }
        });
        if (CollectionUtil.isNotEmpty(excelResult.getErrorList())) {
            return AjaxResult.error(excelResult.getErrorList().stream().collect(Collectors.joining(",")));
        }
        return AjaxResult.success();
    }

    /**
     * @param type
     * @return AjaxResult<Map<String,Integer>>
     * @author fanxq
     * @date 2026/3/25
     * @description 日/本月/上月/近三月数据统计
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("日/本月/上月/近三月数据统计")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "type",value = "类型：1当日,2本月,3上月,4近三月",dataType = "String",required = true),
    })
    @GetMapping("/getCount")
    public AjaxResult<Map<String, Integer>> getCount(@RequestParam("type") String type) {
        Map<String, Integer> map = iLowTransportService.getCount(type);
        return AjaxResult.success(map);
    }

    /**
     * @param startTime
	 * @param endTime
     * @return AjaxResult<Map<String,Integer>>
     * @author fanxq
     * @date 2026/3/25
     * @description 根据时间段数据统计
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据时间段数据统计")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "startTime",value = "开始时间",dataType = "String",required = true),
        @ApiImplicitParam(name = "endTime",value = "结束时间",dataType = "String",required = true),
    })
    @GetMapping("/getCountByTime")
    public AjaxResult<Map<String, Integer>> getCountByTime(@RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime) {
        Map<String, Integer> map = iLowTransportService.getCountByTime(startTime, endTime);
        return AjaxResult.success(map);
    }

    /**
     * @param type
     * @return AjaxResult<List<NameValue>>
     * @author fanxq
     * @date 2026/3/26
     * @description 日/本月/上月/近三月数据统计清洁运输比例
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("日/本月/上月/近三月数据统计清洁运输比例")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "type",value = "类型：1当日,2本月,3上月,4近三月",dataType = "String",required = true),
    })
    @GetMapping("/getCleanTransportData")
    public AjaxResult<List<NameValue>> getCleanTransportData(@RequestParam("type") String type) {
        List<NameValue> list = iLowTransportService.getCleanTransportData(type);
        return AjaxResult.success(list);
    }

    /**
     * @param startTime
	 * @param endTime
     * @return AjaxResult<List<NameValue>>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间段数据统计清洁运输比例
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据时间段数据统计清洁运输比例")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "startTime",value = "开始时间",dataType = "String",required = true),
        @ApiImplicitParam(name = "endTime",value = "结束时间",dataType = "String",required = true),
    })
    @GetMapping("/getCleanTransportDataByTime")
    public AjaxResult<List<NameValue>> getCleanTransportDataByTime(@RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime) {
        List<NameValue> list = iLowTransportService.getCleanTransportDataByTime(startTime, endTime);
        return AjaxResult.success(list);
    }

    /**
     * @param type
     * @return AjaxResult<List<NameValue>>
     * @author fanxq
     * @date 2026/3/26
     * @description 日/本月/上月/近三月运输货物数量分布
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("日/本月/上月/近三月运输货物数量分布")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "type",value = "类型：1当日,2本月,3上月,4近三月",dataType = "String",required = true),
    })
    @GetMapping("/getTransportVolumeSum")
    public AjaxResult<List<NameValue>> getTransportVolumeSum(@RequestParam("type") String type) {
        List<NameValue> list = iLowTransportService.getTransportVolumeSum(type);
        return AjaxResult.success(list);
    }

    /**
     * @param startTime
	 * @param endTime
     * @return AjaxResult<List<NameValue>>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间段查询运输货物数量分布
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据时间段查询运输货物数量分布")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "startTime",value = "开始时间",dataType = "String",required = true),
        @ApiImplicitParam(name = "endTime",value = "结束时间",dataType = "String",required = true),
    })
    @GetMapping("/getTransportVolumeSumByTime")
    public AjaxResult<List<NameValue>> getTransportVolumeSumByTime(@RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime) {
        List<NameValue> list = iLowTransportService.getTransportVolumeSumByTime(startTime, endTime);
        return AjaxResult.success(list);
    }

    /**
     * @param type
     * @return AjaxResult<List<NameValue>>
     * @author fanxq
     * @date 2026/3/26
     * @description 日/本月/上月/近三月车型载货量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("日/本月/上月/近三月车型载货量")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "type",value = "类型：1当日,2本月,3上月,4近三月",dataType = "String",required = true),
    })
    @GetMapping("/getTransportVolumeSumEmission")
    public AjaxResult<List<NameValue>> getTransportVolumeSumEmission(@RequestParam("type") String type) {
        List<NameValue> list = iLowTransportService.getTransportVolumeSumEmission(type);
        return AjaxResult.success(list);
    }

    /**
     * @param startTime
	 * @param endTime
     * @return AjaxResult<List<NameValue>>
     * @author fanxq
     * @date 2026/3/26
     * @description 根据时间段查询车型载货量
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("根据时间段查询车型载货量")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(name = "startTime",value = "开始时间",dataType = "String",required = true),
        @ApiImplicitParam(name = "endTime",value = "结束时间",dataType = "String",required = true),
    })
    @GetMapping("/getTransportVolumeSumEmissionByTime")
    public AjaxResult<List<NameValue>> getTransportVolumeSumEmissionByTime(@RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime) {
        List<NameValue> list = iLowTransportService.getTransportVolumeSumEmissionByTime(startTime, endTime);
        return AjaxResult.success(list);
    }
}
