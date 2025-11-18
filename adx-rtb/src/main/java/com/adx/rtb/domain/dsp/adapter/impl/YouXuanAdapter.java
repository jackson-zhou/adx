package com.adx.rtb.domain.dsp.adapter.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.dsp.adapter.youxuan.YouXuanParamAdapter;
import com.adx.rtb.domain.dsp.adapter.youxuan.YouXuanParamAdapter.YouXuanRequest;
import com.adx.rtb.domain.dsp.adapter.youxuan.YouXuanParamAdapter.YouXuanResponse;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import com.adx.rtb.util.DoubleClickCrypto;
import com.adx.rtb.util.NetUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 优选 DSP 适配器
 * 迁移自旧代码的 YouXuanRequestServiceImpl
 */
@Slf4j
@Component
public class YouXuanAdapter extends BaseDspAdapter {

    private final YouXuanParamAdapter paramAdapter;
    private final ObjectMapper objectMapper;
    private static final DoubleClickCrypto.Price clickCrypto;

    static {
        // 初始化价格加密工具（使用优选DSP的密钥）
        // 注意：实际密钥应该从配置文件或数据库读取
        String encryptionKeyBase64 = "ZGRlODRlMzdlODliZTI1YTA4NWNmOTFjZWY4MGNmZTI";
        String integrityKeyBase64 = "ZDcxN2Y1OTNjYjEyOWQwNDZlZWUyMmZmYWQyM2Y1YWU";
        DoubleClickCrypto.Price crypto = null;
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(encryptionKeyBase64, integrityKeyBase64);
            crypto = new DoubleClickCrypto.Price(keys);
        } catch (InvalidKeyException e) {
            log.error("初始化优选价格加密工具失败", e);
        }
        clickCrypto = crypto;
    }

    public YouXuanAdapter(YouXuanParamAdapter paramAdapter, ObjectMapper objectMapper) {
        this.paramAdapter = paramAdapter;
        this.objectMapper = objectMapper;
    }

    @Override
    protected List<FullBidResponse> doBidding(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            // 1. 转换请求格式
            YouXuanRequest youXuanReq = paramAdapter.convertRequest(bidRequest, slot);
            if (youXuanReq == null) {
                return new ArrayList<>();
            }

            boolean flagLog = bidRequest.getFlagLog() != null && bidRequest.getFlagLog();
            if (flagLog) {
                try {
                    log.info("youxuan slotId:{},req:{}", slot.getSlotId(), objectMapper.writeValueAsString(youXuanReq));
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
                log.warn("优选竞价URL为空 - slotId: {}, dspSlotId: {}", slot.getSlotId(), slot.getDspSlotId());
                return new ArrayList<>();
            }

            String content = NetUtil.httpPost(slot.getDspName(), bidUrl, youXuanReq, headers);

            if (!StringUtils.hasText(content)) {
                return new ArrayList<>();
            }

            if (flagLog) {
                log.info("youxuan slotId:{},code:{},res:{}", slot.getSlotId(), slot.getDspSlotCode(), content);
            }

            // 3. 解析响应
            YouXuanResponse responseDTO;
            try {
                responseDTO = objectMapper.readValue(content, YouXuanResponse.class);
            } catch (Exception e) {
                log.error("解析优选响应失败: {}", content, e);
                return new ArrayList<>();
            }

            if (responseDTO == null || responseDTO.getSeatbid() == null ||
                responseDTO.getSeatbid().getBid() == null || responseDTO.getSeatbid().getBid().isEmpty()) {
                return new ArrayList<>();
            }

            // 4. 转换响应格式
            List<FullBidResponse> responses = new ArrayList<>();
            FullBidResponse bidResponse = paramAdapter.convertResponse(youXuanReq, responseDTO, bidRequest, slot);
            if (bidResponse != null) {
                responses.add(bidResponse);
            }

            return responses;
        } catch (Exception e) {
            log.error("执行[youxuan] 异常 message:{}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    protected String getDspName() {
        return "youxuan";
    }

    @Override
    public String cryptoPrice(FullBidResponse bidResponse, BiddingSlot slot) {
        if (clickCrypto == null || bidResponse.getBidPrice() == null) {
            return bidResponse.getBidPrice() != null ? bidResponse.getBidPrice().toString() : null;
        }
        try {
            // 将价格转换为微单位（分 * 10000 = 微单位）
            long priceMicros = bidResponse.getBidPrice().multiply(java.math.BigDecimal.valueOf(10000)).longValue();
            return clickCrypto.encodePriceMicros(priceMicros, null);
        } catch (Exception e) {
            log.error("优选价格加密失败", e);
            return bidResponse.getBidPrice().toString();
        }
    }
}

