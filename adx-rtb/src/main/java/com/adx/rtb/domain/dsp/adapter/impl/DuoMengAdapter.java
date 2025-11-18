package com.adx.rtb.domain.dsp.adapter.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.dsp.adapter.duomeng.DuoMengParamAdapter;
import com.adx.rtb.domain.dsp.adapter.duomeng.DuoMengParamAdapter.DuoMengRequest;
import com.adx.rtb.domain.dsp.adapter.duomeng.protobuf.DuoMengRtb;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import com.adx.rtb.util.AesUtil;
import com.adx.rtb.util.NetUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 多盟 DSP 适配器
 * 迁移自旧代码的 DuoMengRequestServiceImpl
 */
@Slf4j
@Component
public class DuoMengAdapter extends BaseDspAdapter {

    private final DuoMengParamAdapter paramAdapter;
    private static final String DUOMENG_TOKEN = "f8de3cd8d7ff493f85cdf704e73c50f0";

    public DuoMengAdapter(DuoMengParamAdapter paramAdapter) {
        this.paramAdapter = paramAdapter;
    }

    @Override
    protected List<FullBidResponse> doBidding(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            // 1. 转换请求格式
            DuoMengRequest requestDTO = paramAdapter.convertRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }

            DuoMengRtb.RTBAdsRequest.Builder req = requestDTO.getPdFormat();
            boolean flagLog = bidRequest.getFlagLog() != null && bidRequest.getFlagLog();
            if (flagLog) {
                log.info("duomeng slotId:{} req built", slot.getSlotId());
            }

            // 2. 发送 Protobuf 请求
            String bidUrl = slot.getRouteAddress();
            if (!StringUtils.hasText(bidUrl)) {
                log.warn("多盟竞价URL为空 - slotId: {}, dspSlotId: {}", slot.getSlotId(), slot.getDspSlotId());
                return new ArrayList<>();
            }

            byte[] protobufRequest = req.build().toByteArray();
            byte[] content = NetUtil.protobufWithToken(
                    slot.getDspName(),
                    bidUrl,
                    protobufRequest,
                    "application/x-protobuf;charset=UTF-8",
                    "Token",
                    DUOMENG_TOKEN
            );

            if (content == null || content.length == 0) {
                return new ArrayList<>();
            }

            // 3. 解析 Protobuf 响应
            DuoMengRtb.RTBAdsResponse responseDTO = DuoMengRtb.RTBAdsResponse.parseFrom(content);
            if (flagLog) {
                log.info("duomeng slotId:{},code:{},message:{}", slot.getSlotId(), slot.getDspSlotCode(), responseDTO.getMessage());
            }

            // 4. 检查响应有效性
            if (responseDTO == null || !"SUCCESS".equals(responseDTO.getMessage()) ||
                    responseDTO.getInfoCount() == 0 ||
                    responseDTO.getInfo(0).getSeatCount() == 0 ||
                    responseDTO.getInfo(0).getSeat(0).getAdCount() == 0) {
                return new ArrayList<>();
            }

            // 5. 转换响应格式
            List<FullBidResponse> responses = new ArrayList<>();
            FullBidResponse bidResponse = paramAdapter.convertResponse(requestDTO, responseDTO, bidRequest, slot);
            if (bidResponse != null) {
                responses.add(bidResponse);
            }

            return responses;
        } catch (Exception e) {
            log.error("执行[duomeng] 异常 message:{}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    protected String getDspName() {
        return "duomeng";
    }

    @Override
    public String cryptoPrice(FullBidResponse bidResponse, BiddingSlot slot) {
        try {
            if (bidResponse.getBidPrice() == null || !StringUtils.hasText(slot.getEkey())) {
                return null;
            }
            String encrypted = AesUtil.encodeBase64(bidResponse.getBidPrice().toString(), slot.getEkey());
            if (encrypted != null) {
                return URLEncoder.encode(encrypted, StandardCharsets.UTF_8.name());
            }
        } catch (Exception e) {
            log.error("多盟价格加密失败", e);
        }
        return null;
    }
}

