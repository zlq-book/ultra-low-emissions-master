package com.park.common.core.service;

import com.park.common.core.domain.dto.OperLogDTO;
import org.springframework.scheduling.annotation.Async;

/**
 * 通用 操作日志
 *
 * @author Xhao
 */
public interface OperLogService {

    @Async
    void recordOper(OperLogDTO operLogDTO);
}
