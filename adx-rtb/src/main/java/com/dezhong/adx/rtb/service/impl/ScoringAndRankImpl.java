package com.dezhong.adx.rtb.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Deal;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.dao.entity.UserChannel;
import com.dezhong.adx.rtb.index.impl.ChannelIndex;
import com.dezhong.adx.rtb.manager.RequestServiceManager;
import com.dezhong.adx.rtb.service.ScoringAndRank;
import com.dezhong.adx.rtb.support.PriceComparator;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author by cjf on 2021/08/10.
 */
@Slf4j
@Service
public class ScoringAndRankImpl implements ScoringAndRank {

    @Value(value = "${bid.rofit}")
    private String rofits;
    @Resource
    private ChannelIndex channelIndex;

    private final static PriceComparator priceComparator = new PriceComparator();

    @Override
    public BidRequest profitCalculation(BidRequest to, Slot slot) {
        to.getImp().forEach(imp -> {
            int rofit;
            Integer price = (ObjectUtil.isEmpty(imp.getBidfloor()) || imp.getBidfloor() == 0) ? 0 : imp.getBidfloor();
            // 固价
            if (ObjectUtil.isNotEmpty(imp.getPmp()) &&
                    CollectionUtil.isNotEmpty(imp.getPmp().getDeals())) {
                Deal deal = imp.getPmp().getDeals().get(0);
                price = deal.getBidfloor();
                if (ObjectUtil.isNotNullNotZero(price)) {
                    to.setFixedPrice(true);
                    to.setDealid(deal.getId());
                } else {
                    to.setDividedinto(true);
                    if (ObjectUtil.isNotNullNotZero(slot.getChannelBidfloor())) {
                        price = slot.getChannelBidfloor();
                    }
                }
            } else if (ObjectUtil.isNotEmpty(slot.getChannelBidfloor()) && slot.getAutoPrice() == 1) {
                //自动提价的价格必须大于 0
                if (slot.getChannelBidfloor() > 0) {
                    price = slot.getChannelBidfloor();
                    //否则
                } else {
                    //直接设置为分成的
                    to.setDividedinto(true);
                }
            } else if ((ObjectUtil.isEmpty(imp.getBidfloor()) || imp.getBidfloor() == 0)) {
                to.setDividedinto(true);
                if (ObjectUtil.isNotNullNotZero(slot.getChannelBidfloor())) {
                    price = slot.getChannelBidfloor();
                }
                //判断是否自动提价，渠道价格和提价状态符合条件则进入
            }

            if (price == null) {
                return;
            }
            if (ObjectUtil.isNotNullNotZero(slot.getProfitRate())) {
                rofit = new BigDecimal(price).multiply(new BigDecimal(slot.getProfitRate())
                        .divide(new BigDecimal("100"), 2, RoundingMode.HALF_DOWN)).intValue();
            } else {
                rofit = new BigDecimal(price).multiply(new BigDecimal(rofits)).intValue();
            }
            UserChannel channel = channelIndex.get(slot.getChannelId());
            rofit = new BigDecimal(price).add(new BigDecimal(rofit))
                    .multiply(new BigDecimal(channel.getTaxPoint())).add(new BigDecimal(rofit)).intValue();
            imp.setRofit(rofit);
            imp.setBidfloor(price);
        });
        return to;
    }

    @Override
    public BidResponse biddingRules(List<BidResponse> responses) {
        return secondPlacePrice(responses);
    }

    /**
     * 1.优先级排序
     * 分 分 分
     * 分 竞 竞
     * 竞 分 竞
     * 竞 竞 竞
     *
     * @param responses 竞选素材
     * @return 获胜者
     */
    public BidResponse secondPlacePrice(List<BidResponse> responses) {
        // 获取优先级最高的广告
        Map<Integer, List<BidResponse>> listMap = responses.stream()
                .collect(Collectors.groupingBy(bidResponse -> bidResponse.getSlot().getSlotOrder()));
        Map<Integer, List<BidResponse>> treeMap = new TreeMap<>(listMap);
        List<BidResponse> data = treeMap.values().stream().findFirst().get();
        data = data.stream().filter(bid -> {
            // 情况一：预算有带价格
            if (ObjectUtil.isNotNullNotZero(bid.getBasePrice())) {
                if ((bid.getBidPrice() + bid.getRofit()) < bid.getBasePrice()) {
                    return true;
                } else {
                    RequestServiceManager.lossReport(bid, bid.getSlot());
                    return false;
                }
                // 情况二：渠道有带价格，预算没价格
            } else if (ObjectUtil.isNotNullNotZero(bid.getBidPrice())) {
                bid.setBasePrice(bid.getBidPrice() + bid.getRofit() + 1);
                return true;
            }
            // 情况三：双方都没价格
            return bid.isDividedInto();
        }).collect(Collectors.toList());
        if (CollectionUtil.isEmpty(data)) {
            return null;
        }
        trueFillStatistics(data);
        String cryptoPrice;
        data.sort(Collections.reverseOrder(priceComparator));
        BidResponse winner = getWinner(data);
        cryptoPrice = RequestServiceManager.cryptoPrice(winner, winner.getSlot());
        replaceMacro(winner, cryptoPrice);
        RequestServiceManager.notifyNurl(winner.getNurl());
        RequestServiceManager.notifyNurls(winner.getNurls());
        bidFailureNotification(winner, data);
        return winner;
    }


    public BidResponse getWinner(List<BidResponse> data) {
        BidResponse winner = data.get(0);
        int realBidPrice = 0, winPrice = 0;
        if (winner.getBasePrice() != null && winner.getBasePrice() > 0) {
            // 计算媒体出价,PROFIT_VALUE 比例越大意味着让利给媒体更多
            int amountAvailable;
            if (StringUtils.hasText(SystemMemory.PROFIT_VALUE)) {
                amountAvailable = new BigDecimal(winner.getBasePrice()).multiply(new BigDecimal(SystemMemory.PROFIT_VALUE)).intValue();
            } else {
                amountAvailable = new BigDecimal(winner.getBasePrice()).multiply(new BigDecimal("0.7")).intValue();
            }
            if (amountAvailable > winner.getBidPrice()) {
                if (winner.getBasePrice() - amountAvailable > winner.getRofit()) {
                    winner.setRofit(winner.getBasePrice() - amountAvailable);
                }
            } else {
                winner.setRofit(winner.getBasePrice() - winner.getBidPrice() - 1);
            }
            winPrice = winner.getBasePrice();
        }

        if (winner.getBasePrice() != null && winner.getBasePrice() > 0) {
            if (winner.getRofit() > 0) {
                realBidPrice = winPrice - winner.getRofit();
            } else {
                realBidPrice = winner.getBidPrice() + 1;
            }

        }
        if (winner.isFixedPrice()) {
            winner.setRealBidPrice(winner.getBidPrice());
        } else {
            winner.setRealBidPrice(realBidPrice);
        }
        winner.setWinPrice(winPrice);
        return winner;
    }

    /**
     * DSP 价格宏替换
     *
     * @param bidResponse 数据
     * @param cryptoPrice 加密价格
     */
    private void replaceMacro(BidResponse bidResponse, String cryptoPrice) {
        Slot slot = bidResponse.getSlot();
        if (!StringUtils.hasText(slot.getPriceMacro()) || !StringUtils.hasText(cryptoPrice)) {
            return;
        }
        if (StringUtils.hasText(bidResponse.getNurl())) {
            String oldStr = bidResponse.getNurl().replace(slot.getPriceMacro(), cryptoPrice);
            bidResponse.setNurl(oldStr);
        }
        if (StringUtils.hasText(bidResponse.getLurl())) {
            String oldStr = bidResponse.getLurl().replace(slot.getPriceMacro(), cryptoPrice);
            bidResponse.setLurl(oldStr);
        }
        if (CollectionUtil.isNotEmpty(bidResponse.getNurls())) {
            List<String> tagurl = new ArrayList<>();
            for (String nurl : bidResponse.getNurls()) {
                String oldStr = nurl.replace(slot.getPriceMacro(), cryptoPrice);
                tagurl.add(oldStr);
            }
            bidResponse.setNurls(tagurl);
        }
        List<Track> tracking = new ArrayList<>();
        for (Track track : bidResponse.getTracking()) {
            List<String> tagurl = new ArrayList<>();
            if (CollectionUtil.isNotEmpty(track.getUrls())) {
                for (int i = 0; i < track.getUrls().size(); i++) {
                    if (track.getUrls().get(i).contains(slot.getPriceMacro())) {
                        String oldStr = track.getUrls().get(i).replace(slot.getPriceMacro(), cryptoPrice);
                        tagurl.add(oldStr);
                    } else {
                        tagurl.add(track.getUrls().get(i));
                    }
                }
            }
            tracking.add(Track.builder().event(track.getEvent()).urls(tagurl).build());
        }
        bidResponse.setTracking(tracking);
    }


    /**
     * 竞价失败通知
     *
     * @param winner 获胜者
     * @param data   预算填充数据
     */
    private void bidFailureNotification(BidResponse winner, List<BidResponse> data) {
        data.forEach(item -> {
            if (!item.equals(winner)) {
                if (StringUtils.hasText(item.getLurl())) {
                    RequestServiceManager.notifyNurl(item.getLurl());
                }
            }
        });
    }

    /**
     * 真实预算填充统计
     *
     * @param data 数据
     */
    private void trueFillStatistics(List<BidResponse> data) {
        // 记录  媒体底价+利润  <  预算出价的个数。
        for (BidResponse bidResponse : data) {
            Slot slot = bidResponse.getSlot();
            String key = slot.getChannelId() + "_" + slot.getDspId() + "_" + slot.getSlotId() + "_" + slot.getDspSlotId() + "_" + slot.getAppId() + "_" + bidResponse.getDauConfId();
            SystemMemory.GREATER_BASE_PRICE.add(key);
        }
    }

}
