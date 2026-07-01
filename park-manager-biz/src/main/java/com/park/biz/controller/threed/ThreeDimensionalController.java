package com.park.biz.controller.threed;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.park.biz.domain.bo.drain.SensorDataListBo;
import com.park.biz.domain.bo.point.PointInfoBo;
import com.park.biz.domain.dto.SensorMeanGroupDataDto;
import com.park.biz.domain.vo.PointInfoVo;
import com.park.biz.domain.vo.PointVo;
import com.park.biz.domain.vo.drain.SensorDataVo;
import com.park.biz.manager.PointManager;
import com.park.biz.service.drain.IDrainDeviceService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.page.TableDataInfo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "3D-接口", tags = { "3D-接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/threed")
public class ThreeDimensionalController extends BaseController {

    private final PointManager pointManager;
    private final IDrainDeviceService iDrainDeviceService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("点位列表")
    @GetMapping("/point/list")
    public AjaxResult<List<PointVo>> pointList(@RequestParam(value = "pointType", required = false) String pointType) {
        return AjaxResult.success(pointManager.pointListForMany(pointType));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("点位详情")
    @GetMapping("/point/info")
    public AjaxResult<PointInfoVo> pointInfo(@RequestParam("pointId") Long pointId,
        @RequestParam("pointType") Integer pointType) {
        return AjaxResult.success(pointManager.pointInfo(pointId, pointType));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("根据编号获取点位详情")
    @PostMapping("/point/infoByNo")
    public AjaxResult<PointInfoVo> pointInfoByNo(@RequestBody PointInfoBo bo) {
        return AjaxResult.success(pointManager.pointInfo(bo.getPointNo(), bo.getPointType()));
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备上报记录")
    @GetMapping("/device/reportRecord")
    public TableDataInfo<SensorDataVo> reportRecord(SensorDataListBo bo) {
        return iDrainDeviceService.deviceReportRecord(bo);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("设备上报记录(平均值分组)")
    @GetMapping("/device/reportRecordMeanGroup")
    public AjaxResult<List<SensorMeanGroupDataDto>> reportRecordMeanGroup(SensorDataListBo bo) {
        return AjaxResult.success(iDrainDeviceService.deviceReportRecordMeanGroup(bo));
    }

}
