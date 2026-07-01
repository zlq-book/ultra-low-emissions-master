package com.park.biz.controller.mobile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.park.common.annotation.Encrypt;

import com.park.biz.domain.bo.mobile.ProblemReportBo;
import com.park.biz.service.event.ProblemReportService;
import com.park.common.core.controller.BaseController;
import com.park.common.core.domain.AjaxResult;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "移动端-问题上报接口", tags = { "移动端-问题上报接口" })
@RequiredArgsConstructor
@RestController
@RequestMapping("/mobile/problemReport")
@PreAuthorize("@ss.hasPermi('biz:phone:question-report')")
public class MobileProblemReportController extends BaseController {

    private final ProblemReportService problemReportService;

    @com.park.common.annotation.Encrypt
    @ApiOperation("上报问题")
    @PostMapping("/reportProblem")
    public AjaxResult<Long> reportProblem(@RequestBody ProblemReportBo bo) {
        return AjaxResult.success(problemReportService.userReportProblem(bo));
    }

}
