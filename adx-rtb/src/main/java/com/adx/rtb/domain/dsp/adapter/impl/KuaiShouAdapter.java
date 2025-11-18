package com.adx.rtb.domain.dsp.adapter.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.dsp.adapter.kuaishou.KuaiShouParamAdapter;
import com.adx.rtb.domain.dsp.adapter.kuaishou.KuaiShouParamAdapter.KuaiShouRequest;
import com.adx.rtb.domain.dsp.adapter.kuaishou.KuaiShouParamAdapter.KuaiShouResponse;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import com.adx.rtb.util.NetUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 快手 DSP 适配器
 * 迁移自旧代码的 KuaiShouRequestServiceImpl
 */
@Slf4j
@Component
public class KuaiShouAdapter extends BaseDspAdapter {

    private final KuaiShouParamAdapter paramAdapter;
    private final ObjectMapper objectMapper;

    public KuaiShouAdapter(KuaiShouParamAdapter paramAdapter, ObjectMapper objectMapper) {
        this.paramAdapter = paramAdapter;
        this.objectMapper = objectMapper;
    }

    @Override
    protected List<FullBidResponse> doBidding(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            // 1. 转换请求格式
            KuaiShouRequest kuaiShouReq = paramAdapter.convertRequest(bidRequest, slot);
            if (kuaiShouReq == null) {
                return new ArrayList<>();
            }

            boolean flagLog = bidRequest.getFlagLog() != null && bidRequest.getFlagLog();
            if (flagLog) {
                log.info("kuaishou slotId:{} req:{}", slot.getSlotId(), objectMapper.writeValueAsString(kuaiShouReq));
            }

            // 2. 发送 HTTP POST 请求
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            if (bidRequest.getDevice() != null && StringUtils.hasText(bidRequest.getDevice().getUa())) {
                headers.put("User-Agent", bidRequest.getDevice().getUa());
            }

            String bidUrl = slot.getRouteAddress();
            if (!StringUtils.hasText(bidUrl)) {
                log.warn("快手竞价URL为空 - slotId: {}, dspSlotId: {}", slot.getSlotId(), slot.getDspSlotId());
                return new ArrayList<>();
            }
            String content = NetUtil.httpPost(slot.getDspName(), bidUrl, kuaiShouReq, headers);

            if (!StringUtils.hasText(content)) {
                return new ArrayList<>();
            }

            if (flagLog) {
                log.info("kuaishou,slot:{},rep:{}", slot.getDspSlotCode(), content);
            }

            // 3. 解析响应
            KuaiShouResponse kuaiShouRes = objectMapper.readValue(content, KuaiShouResponse.class);
            if (kuaiShouRes == null || kuaiShouRes.getImpAdInfo() == null || kuaiShouRes.getImpAdInfo().isEmpty()) {
                return new ArrayList<>();
            }

            // 4. 转换响应格式
            List<FullBidResponse> responses = new ArrayList<>();
            FullBidResponse bidResponse = paramAdapter.convertResponse(kuaiShouReq, kuaiShouRes, bidRequest, slot);
            if (bidResponse != null) {
                responses.add(bidResponse);
            }

            return responses;
        } catch (Exception e) {
            log.error("执行[kuaishou] 异常 message:{}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    protected String getDspName() {
        return "kuaishou";
    }

    @Override
    public String cryptoPrice(FullBidResponse bidResponse, BiddingSlot slot) {
        // TODO: 实现快手价格加密逻辑（如果需要）
        return bidResponse.getBidPrice() != null ? bidResponse.getBidPrice().toString() : null;
    }
}

