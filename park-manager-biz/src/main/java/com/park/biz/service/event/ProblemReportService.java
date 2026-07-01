package com.park.biz.service.event;

import com.park.biz.domain.bo.mobile.ProblemReportBo;

/**
 * 问题上报Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface ProblemReportService  {


	/**
	 * 用户上报问题
	 */
    Long userReportProblem(ProblemReportBo bo);

}
