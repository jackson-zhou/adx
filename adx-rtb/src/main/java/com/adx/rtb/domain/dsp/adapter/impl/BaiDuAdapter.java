package com.adx.rtb.domain.dsp.adapter.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.dsp.adapter.baidu.BaiDuParamAdapter;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import com.adx.rtb.util.NetUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 百度 DSP 适配器
 * 迁移自旧代码的 BaiDuAdapter
 * 注意：百度使用 Protobuf 格式，需要 Protobuf 依赖
 */
@Slf4j
@Component
public class BaiDuAdapter extends BaseDspAdapter {

    private final BaiDuParamAdapter paramAdapter;

    public BaiDuAdapter(BaiDuParamAdapter paramAdapter) {
        this.paramAdapter = paramAdapter;
    }

    @Override
    protected List<FullBidResponse> doBidding(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            // 1. 转换请求格式为 Protobuf
            byte[] protobufRequest = paramAdapter.convertRequestToProtobuf(bidRequest, slot);
            if (protobufRequest == null || protobufRequest.length == 0) {
                return new ArrayList<>();
            }

            boolean flagLog = bidRequest.getFlagLog() != null && bidRequest.getFlagLog();
            if (flagLog) {
                log.info("baidu slotId:{} protobuf request size:{}", slot.getSlotId(), protobufRequest.length);
            }

            // 2. 发送 HTTP POST 请求（Protobuf 格式）
            String bidUrl = slot.getRouteAddress();
            if (!StringUtils.hasText(bidUrl)) {
                log.warn("百度竞价URL为空 - slotId: {}, dspSlotId: {}", slot.getSlotId(), slot.getDspSlotId());
                return new ArrayList<>();
            }

            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/octet-stream");
            if (bidRequest.getDevice() != null && StringUtils.hasText(bidRequest.getDevice().getUa())) {
                headers.put("User-Agent", bidRequest.getDevice().getUa());
            }

            // 3. 发送 Protobuf 请求
            byte[] protobufResponse = NetUtil.protobuf(slot.getDspName(), bidUrl, protobufRequest, headers);

            if (protobufResponse == null || protobufResponse.length == 0) {
                return new ArrayList<>();
            }

            if (flagLog) {
                log.info("baidu,slot:{},protobuf response size:{}", slot.getDspSlotCode(), protobufResponse.length);
            }

            // 4. 解析 Protobuf 响应
            FullBidResponse bidResponse = paramAdapter.convertResponseFromProtobuf(protobufResponse, bidRequest, slot);
            if (bidResponse == null) {
                return new ArrayList<>();
            }

            // 5. 返回响应
            List<FullBidResponse> responses = new ArrayList<>();
            responses.add(bidResponse);
            return responses;
        } catch (Exception e) {
            log.error("执行[baidu] 异常 message:{}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    protected String getDspName() {
        return "baidu";
    }

    @Override
    public String cryptoPrice(FullBidResponse bidResponse, BiddingSlot slot) {
        return paramAdapter.cryptoPrice(bidResponse.getBidPrice(), slot);
    }
}

