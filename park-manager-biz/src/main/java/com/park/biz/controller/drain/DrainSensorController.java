package com.park.biz.controller.drain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.drain.DrainSensorBo;
import com.park.biz.domain.vo.drain.DrainSensorVo;
import com.park.biz.domain.vo.drain.SensorUnitVo;
import com.park.biz.service.drain.IDrainSensorService;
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
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.poi.ExcelUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 智慧排水-传感器-排水设施智慧化感知抽象Controller
 *
 * @author yz
 * @date 2022-01-05
 */
@Validated
@Api(value = "智慧排水-传感器-排水设施智慧化感知抽象控制器", tags = {"自身控制器-传感器"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/drainSensor")
public class DrainSensorController extends BaseController {

    private final IDrainSensorService iDrainSensorService;

    /**
     * 查询智慧排水-传感器-排水设施智慧化感知抽象列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询智慧排水-传感器-排水设施智慧化感知抽象列表")
    @GetMapping("/list")
    public TableDataInfo<DrainSensorVo> list(@Validated(QueryGroup.class) DrainSensorBo bo, PageQuery pageQuery) {
        return iDrainSensorService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询智慧排水-传感器-查询所有传感器类型
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("查询智慧排水-传感器-查询所有传感器类型")
    @GetMapping("/unit/list")
    public AjaxResult<List<SensorUnitVo>> listSensorUnitTypeList() {
        List<SensorUnitVo> list = new ArrayList<>();
        for (SensorUnitEnum item : SensorUnitEnum.values()) {
            SensorUnitVo vo = new SensorUnitVo();
            vo.setSensorCode(item.getCode());
            vo.setSensorName(item.getName());
            vo.setSensorUnit(item.getUnit());
            list.add(vo);
        }
        return AjaxResult.success(list);
    }



    /**
     * 导出智慧排水-传感器-排水设施智慧化感知抽象列表
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("导出智慧排水-传感器-排水设施智慧化感知抽象列表")
    @Log(title = "智慧排水-传感器-排水设施智慧化感知抽象", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated DrainSensorBo bo, HttpServletResponse response) {
        List<DrainSensorVo> list = iDrainSensorService.queryList(bo);
        ExcelUtil.exportExcel(list, "智慧排水-传感器-排水设施智慧化感知抽象", DrainSensorVo.class, response);
    }

    /**
     * 获取智慧排水-传感器-排水设施智慧化感知抽象详细信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取智慧排水-传感器-排水设施智慧化感知抽象详细信息")
    @GetMapping("/{id}")
    public AjaxResult<DrainSensorVo> getInfo(@ApiParam("主键")
                                                  @NotNull(message = "主键不能为空")
                                                  @PathVariable("id") Long id) {
        return AjaxResult.success(iDrainSensorService.queryById(id));
    }

    /**
     * 新增智慧排水-传感器-排水设施智慧化感知抽象
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("新增智慧排水-传感器-排水设施智慧化感知抽象")
    @Log(title = "智慧排水-传感器-排水设施智慧化感知抽象", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult<Void> add(@Validated(AddGroup.class) @RequestBody DrainSensorBo bo) {
        return toAjax(iDrainSensorService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改智慧排水-传感器-排水设施智慧化感知抽象
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("修改智慧排水-传感器-排水设施智慧化感知抽象")
    @Log(title = "智慧排水-传感器-排水设施智慧化感知抽象", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult<Void> edit(@Validated(EditGroup.class) @RequestBody DrainSensorBo bo) {
        return toAjax(iDrainSensorService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除智慧排水-传感器-排水设施智慧化感知抽象
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("删除智慧排水-传感器-排水设施智慧化感知抽象")
    @Log(title = "智慧排水-传感器-排水设施智慧化感知抽象" , businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable Long[] ids) {
        return toAjax(iDrainSensorService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
