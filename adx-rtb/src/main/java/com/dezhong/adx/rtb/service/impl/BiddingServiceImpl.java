package com.dezhong.adx.rtb.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.index.impl.SlotIndex;
import com.dezhong.adx.rtb.manager.RequestServiceManager;
import com.dezhong.adx.rtb.match.GlobalMatch;
import com.dezhong.adx.rtb.match.SlotMatch;
import com.dezhong.adx.rtb.service.BiddingService;
import com.dezhong.adx.rtb.service.ScoringAndRank;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

/**
 * 竞价
 *
 * @author by cjf on 2021/04/04.
 */
@Slf4j
@Service
public class BiddingServiceImpl implements BiddingService {
    @Resource
    private SlotIndex slotIndex;
    @Resource
    private SlotMatch slotMatch;
    @Resource
    private GlobalMatch globalMatch;
    @Resource
    private ScoringAndRank scoringAndRank;
    @Resource
    private ConversionService conversionService;

    @Override
    public BidResponse bidding(BidRequest request) {
        if (CollectionUtil.isEmpty(request.getImp())) {
            return null;
        }
        // ------------------ 过滤冷数据，重复展示 ------------------
        if (globalMatch.matchRules(request)) {
            return null;
        }
        Map<String, CompletableFuture<List<BidResponse>>> queue = matcherSlot(request);
        if (CollectionUtil.isEmpty(queue)) {
            return null;
        }
        List<BidResponse> data = RequestServiceManager.combineAsyncResult(queue);
        if (CollectionUtil.isEmpty(data)) {
            return null;
        }
        if (CollectionUtil.isEmpty(keywordFiltering(data))) {
            return null;
        }
        return scoringAndRank.biddingRules(data);
    }

    private Map<String, CompletableFuture<List<BidResponse>>> matcherSlot(BidRequest request) {
        Map<String, CompletableFuture<List<BidResponse>>> queue = new LinkedHashMap<>();
        request.getImp().forEach(imp -> {
            Set<Slot> slots = slotIndex.getSlotListBySlotId(imp.getTagid());
            if (CollectionUtil.isNotEmpty(slots)) {
                // 根据优先级排序请求
                Stream<Slot> sorted = slots.stream().sorted(Comparator.comparing(Slot::getSlotOrder));
                sorted.forEach(slot -> {
                    String key = slot.getSlotId() + "_" + slot.getDspSlotId();
                    BidRequest copy = conversionService.convert(request, BidRequest.class);
                    if (slotMatch.baseSlotMatching(slot, copy)) {
                        BidRequest to = scoringAndRank.profitCalculation(copy, slot);
                        queue.put(key, RequestServiceManager.bidding(to, slot));
                    }
                });
            } else {
                log.info("未找到广告位配置信息：{}", imp.getTagid());
            }
        });
        return queue;
    }

    /**
     * 关键字过滤
     */
    public List<BidResponse> keywordFiltering(List<BidResponse> data) {

        Iterator<BidResponse> iterator = data.iterator();

        while (iterator.hasNext()) {
            boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;
            BidResponse item = iterator.next();
            //判断是否获取得到slot对象。如果获取的到再查看是否有关键字过滤。如果没有则直接返回空值
            if (ObjectUtils.isEmpty(slotIndex.get(item.getSlot().getSlotId() + "_" + item.getSlot().getDspSlotId())) || !StringUtils.hasText(slotIndex.get(item.getSlot().getSlotId() + "_" + item.getSlot().getDspSlotId()).getKeyword())) {
                return data;
            }
            String[] split = slotIndex.get(item.getSlot().getSlotId() + "_" + item.getSlot().getDspSlotId()).getKeyword().split("[,，]");
            for (String s : split) {
                if (StringUtils.hasText(item.getCreative().getClickUrl()) && item.getCreative().getClickUrl().contains(s)) {
                    if (flagLog) {
                        log.error("点击链接被关键字过滤 -- 关键字：{}，过滤id：{}", s, item.getSlot().getSlotId() + "_" + item.getSlot().getDspSlotId());
                    }
                    iterator.remove();
                    break;
                }
                if (StringUtils.hasText(item.getCreative().getTitle()) && item.getCreative().getTitle().contains(s)) {
                    if (flagLog) {
                        log.error("标题被关键字过滤 -- 关键字：{}，过滤id：{}", s, item.getSlot().getSlotId() + "_" + item.getSlot().getDspSlotId());
                    }
                    iterator.remove();
                    break;
                }
                if (StringUtils.hasText(item.getCreative().getTextDesc()) && item.getCreative().getTextDesc().contains(s)) {
                    if (flagLog) {
                        log.error("内容被关键字过滤 -- 关键字：{}，过滤id：{}", s, item.getSlot().getSlotId() + "_" + item.getSlot().getDspSlotId());
                    }
                    iterator.remove();
                    break;
                }
            }
        }
        return data;
    }

}

