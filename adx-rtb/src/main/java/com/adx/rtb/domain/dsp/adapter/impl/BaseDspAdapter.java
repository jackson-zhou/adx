package com.adx.rtb.domain.dsp.adapter.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.dsp.adapter.RequestService;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * DSP 适配器基类
 * 提供通用的实现和日志记录
 */
@Slf4j
public abstract class BaseDspAdapter implements RequestService {

    @Override
    public List<FullBidResponse> bidding(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            long startTime = System.currentTimeMillis();
            List<FullBidResponse> responses = doBidding(bidRequest, slot);
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.warn("执行[{}] 花费时间(单位：毫秒)：{}", getDspName(), endTime);
            }
            return responses != null ? responses : new ArrayList<>();
        } catch (Exception e) {
            log.error("执行[{}] 异常 message:{}", getDspName(), e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    /**
     * 执行竞价逻辑（子类实现）
     */
    protected abstract List<FullBidResponse> doBidding(FullBidRequest bidRequest, BiddingSlot slot);

    /**
     * 获取 DSP 名称（用于日志）
     */
    protected abstract String getDspName();
}

