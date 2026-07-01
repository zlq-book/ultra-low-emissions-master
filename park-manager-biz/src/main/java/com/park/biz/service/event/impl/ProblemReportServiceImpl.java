package com.park.biz.service.event.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.dto.ReportModuleFlowParam;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.activiti.service.ReportModuleStartFlowService;
import com.park.biz.domain.bo.mobile.ProblemReportBo;
import com.park.biz.service.event.ProblemReportService;
import com.park.common.constant.FlowConstants;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.eventCenter.ProblemSourceEnum;
import com.park.common.enums.eventCenter.ProblemTableTypeEnum;
import com.park.common.enums.eventCenter.ProblemType;
import com.park.common.utils.BizNoUtil;
import com.park.common.utils.DateUtils;
import com.park.common.utils.SecurityUtils;

import lombok.RequiredArgsConstructor;

/**
 * 问题上报Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Service
@RequiredArgsConstructor
public class ProblemReportServiceImpl implements ProblemReportService {

    private final ReportModuleStartFlowService reportModuleStartFlowService;
    private final FlReportInfoMapper flReportInfoMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long userReportProblem(ProblemReportBo bo) {
        LoginUser loginUser = SecurityUtils.getLoginUser();

        //启动流程1
        ReportModuleFlowParam reportModuleFlowParam = new ReportModuleFlowParam();
        reportModuleFlowParam.setProblemPlace(bo.getProblemPlace());
        reportModuleFlowParam.setProblemType(ProblemType.SUPERVISION_REPORT.getCode());
        reportModuleFlowParam.setProblemDescribe(bo.getProblemDescribe());
        reportModuleFlowParam.setImage(bo.getProblemImg());
        reportModuleFlowParam.setReportId(loginUser.getUserId());
        reportModuleFlowParam.setReportTime(DateUtils.getNowDate());
        reportModuleFlowParam.setProblemSource(ProblemSourceEnum.MOBILE_MANUAL_REPORT.getCode());
        reportModuleFlowParam.setTableType(ProblemTableTypeEnum.REPORT_INFO.getCode());
        reportModuleFlowParam.setTableId(null);
        reportModuleFlowParam.setPointSerialNumber(BizNoUtil.getProblemReportPointSo());
        reportModuleFlowParam.setPointName(bo.getProblemName());
        reportModuleFlowParam.setPointPlace(bo.getProblemPlace());
        reportModuleFlowParam.setPointMark(ProblemSourceEnum.MOBILE_MANUAL_REPORT.getDesc());
        reportModuleFlowParam.setPointType(PointTypeEnum.OTHER.getCode());
        reportModuleFlowParam.setFlowId(FlowConstants.FLOW_ONE_ID);
        reportModuleFlowParam.setPointLongitude(bo.getProblemLongitude());
        reportModuleFlowParam.setPointLatitude(bo.getProblemLatitude());
        long id = reportModuleStartFlowService.startFlow(reportModuleFlowParam);

        //更新问题上报数据
        FlReportInfo editFlReportInfo = new FlReportInfo();
        editFlReportInfo.setId(id);
        editFlReportInfo.setTableId(id);
        flReportInfoMapper.updateById(editFlReportInfo);

        return id;
    }

}
