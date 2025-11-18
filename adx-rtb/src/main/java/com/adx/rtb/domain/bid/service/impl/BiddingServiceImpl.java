package com.adx.rtb.domain.bid.service.impl;

import com.adx.rtb.domain.bid.manager.RequestServiceManager;
import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.service.BiddingService;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * 竞价服务实现
 * 迁移自旧代码的 BiddingServiceImpl
 */
@Slf4j
@Service
public class BiddingServiceImpl implements BiddingService {

    private final com.adx.rtb.domain.bid.BidDecisionService bidDecisionService;
    private final com.adx.rtb.domain.bid.service.GlobalMatchService globalMatch;
    private final com.adx.rtb.domain.slot.index.impl.SlotIndex slotIndex;
    private final com.adx.rtb.domain.bid.service.SlotMatchService slotMatch;
    private final com.adx.rtb.domain.bid.service.ScoringAndRankService scoringAndRank;
    private final com.adx.rtb.domain.bid.manager.RequestServiceManager requestServiceManager;

    public BiddingServiceImpl(
        com.adx.rtb.domain.bid.BidDecisionService bidDecisionService,
        com.adx.rtb.domain.bid.service.GlobalMatchService globalMatch,
        com.adx.rtb.domain.slot.index.impl.SlotIndex slotIndex,
        com.adx.rtb.domain.bid.service.SlotMatchService slotMatch,
        com.adx.rtb.domain.bid.service.ScoringAndRankService scoringAndRank,
        com.adx.rtb.domain.bid.manager.RequestServiceManager requestServiceManager
    ) {
        this.bidDecisionService = bidDecisionService;
        this.globalMatch = globalMatch;
        this.slotIndex = slotIndex;
        this.slotMatch = slotMatch;
        this.scoringAndRank = scoringAndRank;
        this.requestServiceManager = requestServiceManager;
    }

    @Override
    public com.adx.rtb.domain.bid.BidResponse bidding(com.adx.rtb.domain.bid.BidRequest request) {
        // 简化版本的竞价逻辑
        // 完整版本需要实现 FullBidRequest 的处理
        return bidDecisionService.decide(request);
    }

    /**
     * 完整的竞价流程（迁移自旧代码）
     */
    public FullBidResponse bidding(FullBidRequest request) {
        if (request.getImp() == null || request.getImp().isEmpty()) {
            return null;
        }

        // 1. 全局匹配规则检查
        if (globalMatch.matchRules(request)) {
            return null;
        }

        // 2. 匹配 Slot
        Map<String, CompletableFuture<List<FullBidResponse>>> queue = matcherSlot(request);
        if (queue == null || queue.isEmpty()) {
            return null;
        }

        // 3. 合并异步结果
        List<FullBidResponse> data = RequestServiceManager.combineAsyncResult(queue);
        if (data == null || data.isEmpty()) {
            return null;
        }

        // 4. 关键字过滤
        List<FullBidResponse> filtered = keywordFiltering(data);
        if (filtered == null || filtered.isEmpty()) {
            return null;
        }

        // 5. 评分排序
        return scoringAndRank.biddingRules(filtered);
    }

    /**
     * 匹配 Slot 并创建竞价任务
     */
    private Map<String, CompletableFuture<List<FullBidResponse>>> matcherSlot(FullBidRequest request) {
        Map<String, CompletableFuture<List<FullBidResponse>>> queue = new java.util.LinkedHashMap<>();
        
        request.getImp().forEach(imp -> {
            Set<com.adx.rtb.domain.slot.model.BiddingSlot> slots = slotIndex.getSlotListBySlotId(
                Integer.parseInt(imp.getTagid())
            );
            if (slots != null && !slots.isEmpty()) {
                // 根据优先级排序
                slots.stream()
                    .sorted(Comparator.comparing(com.adx.rtb.domain.slot.model.BiddingSlot::getSlotOrder))
                    .forEach(slot -> {
                        String key = slot.getSlotId() + "_" + slot.getDspSlotId();
                        // 复制请求
                        FullBidRequest copy = copyRequest(request);
                        if (slotMatch.baseSlotMatching(slot, copy)) {
                            FullBidRequest to = scoringAndRank.profitCalculation(copy, slot);
                            if (to != null) {
                                queue.put(key, requestServiceManager.bidding(to, slot));
                            }
                        }
                    });
            } else {
                log.info("未找到广告位配置信息：{}", imp.getTagid());
            }
        });
        
        return queue;
    }

    /**
     * 复制请求（简化实现）
     */
    private FullBidRequest copyRequest(FullBidRequest request) {
        // TODO: 使用深拷贝或对象复制工具
        return FullBidRequest.builder()
            .id(request.getId())
            .imp(new java.util.ArrayList<>(request.getImp()))
            .device(request.getDevice())
            .app(request.getApp())
            .user(request.getUser())
            .test(request.getTest())
            .nocheck(request.getNocheck())
            .userId(request.getUserId())
            .userIdMd5(request.getUserIdMd5())
            .isDividedinto(request.getIsDividedinto())
            .isFixedPrice(request.getIsFixedPrice())
            .dealid(request.getDealid())
            .reqStartTime(request.getReqStartTime())
            .flagLog(request.getFlagLog())
            .checkInfo(request.getCheckInfo())
            .province(request.getProvince())
            .city(request.getCity())
            .rtaExecFlag(request.getRtaExecFlag())
            .rtaUserBlackFlag(request.getRtaUserBlackFlag())
            .dauStorageFlag(request.getDauStorageFlag())
            .dauConfigId(request.getDauConfigId())
            .build();
    }

    /**
     * 关键字过滤
     */
    private List<FullBidResponse> keywordFiltering(List<FullBidResponse> data) {
        // TODO: 实现关键字过滤逻辑
        // 检查 creative 的 clickUrl、title、textDesc 是否包含关键字
        return new ArrayList<>();
    }
}

