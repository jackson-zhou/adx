package com.adx.admin.domain.log.service;

import com.adx.admin.domain.log.dto.LogBidRequest;
import com.adx.admin.domain.log.dto.LogBidResponse;

/**
 * 竞价日志服务接口
 */
public interface LogBidService {
    LogBidResponse list(LogBidRequest request);
}

