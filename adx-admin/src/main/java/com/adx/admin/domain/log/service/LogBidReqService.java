package com.adx.admin.domain.log.service;

import com.adx.admin.domain.log.dto.LogBidReqRequest;
import com.adx.admin.domain.log.dto.LogBidReqResponse;

/**
 * 请求日志服务接口
 */
public interface LogBidReqService {
    LogBidReqResponse list(LogBidReqRequest request);
}

