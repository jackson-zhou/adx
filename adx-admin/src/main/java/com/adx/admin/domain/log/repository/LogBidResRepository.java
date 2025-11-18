package com.adx.admin.domain.log.repository;

import com.adx.admin.domain.log.dto.LogBidResRequest;
import com.adx.admin.domain.log.dto.LogBidResResponse;

import java.util.List;

/**
 * 响应日志仓储接口
 */
public interface LogBidResRepository {
    List<LogBidResResponse.LogBidResItem> findAll(LogBidResRequest request);
    Long count(LogBidResRequest request);
}

