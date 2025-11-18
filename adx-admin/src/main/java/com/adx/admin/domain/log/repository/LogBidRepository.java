package com.adx.admin.domain.log.repository;

import com.adx.admin.domain.log.dto.LogBidRequest;
import com.adx.admin.domain.log.dto.LogBidResponse;

import java.util.List;

/**
 * 竞价日志仓储接口
 */
public interface LogBidRepository {
    List<LogBidResponse.LogBidItem> findAll(LogBidRequest request);
    Long count(LogBidRequest request);
}

