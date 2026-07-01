package com.park.biz.controller.emission;

import com.park.biz.domain.bo.drain.DrainDeviceListBo;
import com.park.biz.domain.bo.emission.LowDcsBo;
import com.park.biz.domain.bo.transport.LowTransportBo;
import com.park.biz.domain.vo.drain.DrainDeviceVo;
import com.park.biz.domain.vo.drain.DrainSensorVo;
import com.park.biz.domain.vo.drain.SensorUnitVo;
import com.park.biz.domain.vo.emission.LowCemsUnitVo;
import com.park.biz.domain.vo.emission.LowCemsVo;
import com.park.biz.domain.vo.emission.LowDcsReportVo;
import com.park.biz.domain.vo.emission.LowDcsVo;
import com.park.biz.domain.vo.transport.LowTransportVo;
import com.park.biz.service.emission.ILowDcsService;
import com.park.common.annotation.Encrypt;
import com.park.common.annotation.Log;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.validate.QueryGroup;
import com.park.common.enums.BusinessType;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.low.CemsEnum;
import com.park.common.utils.DateUtils;
import com.park.common.utils.poi.ExcelUtil;
import com.park.system.service.ISysDictDataService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @ClassName LowDcsController
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/23 9:49
 * @Version 1.0
 */
@Validated
@Api(value = "dcs控制器", tags = { "超低排放-dcs" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/biz/lowDcs")
public class LowDcsController extends BaseController {

    private final ILowDcsService iLowDcsService;
    private final ISysDictDataService iSysDictDataService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询dcs台账")
    @PreAuthorize("@ss.hasPermi('biz:lowDcs:list')")
    @GetMapping("/list")
    public TableDataInfo<LowDcsVo> list(@Validated(QueryGroup.class) LowDcsBo bo, PageQuery pageQuery) {
        return iLowDcsService.queryPageList(bo, pageQuery);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询dcs曲线")
    @PreAuthorize("@ss.hasPermi('biz:lowDcs:reportdcs')")
    @PostMapping("/reportDcs")
    public List<LowDcsReportVo> reportDcs(@RequestBody List<LowDcsBo> listBo){
        return iLowDcsService.reportDcsData(listBo);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("导出dcs列表")
    @PreAuthorize("@ss.hasPermi('biz:lowDcs:export')")
    @Log(title = "dcs台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated LowDcsBo bo, HttpServletResponse response) {
        List<LowDcsVo> list = iLowDcsService.queryList(bo);
        ExcelUtil.exportExcel(list, "dcs台账", LowDcsVo.class, response);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询cems参数类型")
    @GetMapping("/unit/list")
    public AjaxResult<List<LowCemsUnitVo>> LowCemsUnitList() {
        List<LowCemsUnitVo> list = new ArrayList<>();
        for (CemsEnum item : CemsEnum.values()) {
            LowCemsUnitVo vo = new LowCemsUnitVo();
            vo.setCode(item.getCode());
            vo.setName(item.getName());
            vo.setUnit(item.getUnit());
            list.add(vo);
        }
        return AjaxResult.success(list);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询cems列表")
    @GetMapping("/cems/list")
    public AjaxResult<List<LowCemsVo>> cemsDataList(@Validated LowDcsBo bo) {
        List<LowCemsVo> list = iLowDcsService.cemsDataList(bo);
        return AjaxResult.success(list);
    }

    @com.park.common.annotation.Encrypt
    @ApiOperation("查询cems曲线")
    @PreAuthorize("@ss.hasPermi('biz:lowDcs:reportCems')")
    @GetMapping("/reportCems")
    public List<LowDcsReportVo> reportCems(@Validated LowDcsBo bo){
        return iLowDcsService.reportCemsData(bo);
    }

    @Encrypt
    @ApiOperation("cems数据导出")
    @PostMapping("/cemsExport")
    public void cemsExport(@Validated LowDcsBo bo, HttpServletResponse response) {
        List<LowCemsVo> list = iLowDcsService.cemsDataList(bo);

        //设置表头
        List<String> columnList = new ArrayList<>();
        columnList.add("时间");
        columnList.add("站点名称");
        for (CemsEnum item : CemsEnum.values()) {
            columnList.add(item.getName());
        }

        //拼装数据
        List<List<Object>> dataList = list.stream().map(vo -> {
                List<Object> data = new ArrayList<>();
                data.add(vo.getCreateTime());
                String lowDcsPoint = iSysDictDataService.selectDictLabel("low_dcs_point", vo.getPoint().toString());
                data.add(lowDcsPoint);
                data.add(vo.getSo2());
                data.add(vo.getParticles());
                data.add(vo.getNox());
                data.add(vo.getHcl());
                data.add(vo.getCo());
                data.add(vo.getNh3());
                data.add(vo.getO2());
                data.add(vo.getTemperature());
                data.add(vo.getPressure());
                data.add(vo.getFlow());
                return data;
            })
            .collect(Collectors.toList());

        ExcelUtil.exportExcel(columnList, dataList, "cems数据", response);
    }
}
