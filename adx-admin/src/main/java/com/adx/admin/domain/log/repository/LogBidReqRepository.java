package com.adx.admin.domain.log.repository;

import com.adx.admin.domain.log.dto.LogBidReqRequest;
import com.adx.admin.domain.log.dto.LogBidReqResponse;

import java.util.List;

/**
 * 请求日志仓储接口
 */
public interface LogBidReqRepository {
    List<LogBidReqResponse.LogBidReqItem> findAll(LogBidReqRequest request);
    Long count(LogBidReqRequest request);
}

