package com.adx.rtb.domain.dsp.adapter.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.dsp.adapter.meitu.MeiTuParamAdapter;
import com.adx.rtb.domain.dsp.adapter.meitu.MeiTuParamAdapter.MeiTuRequest;
import com.adx.rtb.domain.dsp.adapter.meitu.MeiTuParamAdapter.MeiTuResponse;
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
 * 美图 DSP 适配器
 * 迁移自旧代码的 MeiTuRequestServiceImpl
 */
@Slf4j
@Component
public class MeiTuAdapter extends BaseDspAdapter {

    private final MeiTuParamAdapter paramAdapter;
    private final ObjectMapper objectMapper;

    public MeiTuAdapter(MeiTuParamAdapter paramAdapter, ObjectMapper objectMapper) {
        this.paramAdapter = paramAdapter;
        this.objectMapper = objectMapper;
    }

    @Override
    protected List<FullBidResponse> doBidding(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            // 1. 转换请求格式
            MeiTuRequest meiTuReq = paramAdapter.convertRequest(bidRequest, slot);
            if (meiTuReq == null) {
                return new ArrayList<>();
            }

            boolean flagLog = bidRequest.getFlagLog() != null && bidRequest.getFlagLog();
            if (flagLog) {
                try {
                    log.info("meitu slotId:{} req:{}", slot.getSlotId(), objectMapper.writeValueAsString(meiTuReq));
                } catch (Exception e) {
                    log.warn("序列化请求失败", e);
                }
            }

            // 2. 发送 HTTP POST 请求
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json;charset=utf-8");
            headers.put("Accept", "application/json;charset=utf-8");
            if (bidRequest.getDevice() != null && StringUtils.hasText(bidRequest.getDevice().getUa())) {
                headers.put("User-Agent", bidRequest.getDevice().getUa());
            }

            String bidUrl = slot.getRouteAddress();
            if (!StringUtils.hasText(bidUrl)) {
                log.warn("美图竞价URL为空 - slotId: {}, dspSlotId: {}", slot.getSlotId(), slot.getDspSlotId());
                return new ArrayList<>();
            }

            String content = NetUtil.httpPost(slot.getDspName(), bidUrl, meiTuReq, headers);

            if (!StringUtils.hasText(content)) {
                return new ArrayList<>();
            }

            if (flagLog) {
                log.info("meitu,slot:{},rep:{}", slot.getDspSlotCode(), content);
            }

            // 3. 解析响应
            MeiTuResponse meiTuRes = objectMapper.readValue(content, MeiTuResponse.class);
            if (meiTuRes == null || meiTuRes.getStatus_code() == null || !meiTuRes.getStatus_code().equals(2000)) {
                return new ArrayList<>();
            }

            if (meiTuRes.getImpression() == null || meiTuRes.getImpression().getCreative() == null ||
                    meiTuRes.getImpression().getCreative().getMonitor() == null ||
                    meiTuRes.getImpression().getCreative().getMonitor().getShow_url() == null ||
                    meiTuRes.getImpression().getCreative().getMonitor().getShow_url().isEmpty()) {
                return new ArrayList<>();
            }

            // 4. 转换响应格式
            List<FullBidResponse> responses = new ArrayList<>();
            FullBidResponse bidResponse = paramAdapter.convertResponse(meiTuReq, meiTuRes, bidRequest, slot);
            if (bidResponse != null) {
                responses.add(bidResponse);
            }

            return responses;
        } catch (Exception e) {
            log.error("执行[meitu] 异常 message:{}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    protected String getDspName() {
        return "meitu";
    }

    @Override
    public String cryptoPrice(FullBidResponse bidResponse, BiddingSlot slot) {
        // 美图价格加密直接返回价格字符串
        if (bidResponse.getBidPrice() == null) {
            return "0";
        }
        return bidResponse.getBidPrice().toString();
    }
}

