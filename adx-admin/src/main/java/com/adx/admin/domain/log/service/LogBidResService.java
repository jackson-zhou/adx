package com.adx.admin.domain.log.service;

import com.adx.admin.domain.log.dto.LogBidResRequest;
import com.adx.admin.domain.log.dto.LogBidResResponse;

/**
 * 响应日志服务接口
 */
public interface LogBidResService {
    LogBidResResponse list(LogBidResRequest request);
}

