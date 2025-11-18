package com.adx.rtb.domain.bid.service;

import com.adx.rtb.domain.bid.model.FullBidRequest;

/**
 * 全局匹配服务
 * 迁移自旧代码的 GlobalMatch
 */
public interface GlobalMatchService {
    /**
     * 匹配规则
     * @param request 竞价请求
     * @return true 表示命中规则（需要过滤）
     */
    boolean matchRules(FullBidRequest request);
}

