package com.dezhong.adx.rtb.service;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;

import java.util.List;

public interface ScoringAndRank {
    /**
     * 计算利润
     *
     * @param request 媒体请求实例
     * @param slot    广告位
     * @return 复制请求实体
     */
    BidRequest profitCalculation(BidRequest request, Slot slot);

    /**
     * 竞价规则入口
     *
     * @param responses 竞选素材
     * @return 获胜者
     */
    BidResponse biddingRules(List<BidResponse> responses);
}
