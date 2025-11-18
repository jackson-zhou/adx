package com.adx.rtb.domain.dsp.adapter.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.dsp.adapter.guangdiantong.GuangDianTongParamAdapter;
import com.adx.rtb.domain.dsp.adapter.guangdiantong.GuangDianTongParamAdapter.GuangDianTongRequest;
import com.adx.rtb.domain.dsp.adapter.guangdiantong.GuangDianTongParamAdapter.GuangDianTongResponse;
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
 * 广点通 DSP 适配器
 * 迁移自旧代码的 GuangDianTongRequestServiceImpl
 */
@Slf4j
@Component
public class GuangDianTongAdapter extends BaseDspAdapter {

    private final GuangDianTongParamAdapter paramAdapter;
    private final ObjectMapper objectMapper;

    public GuangDianTongAdapter(GuangDianTongParamAdapter paramAdapter, ObjectMapper objectMapper) {
        this.paramAdapter = paramAdapter;
        this.objectMapper = objectMapper;
    }

    @Override
    protected List<FullBidResponse> doBidding(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            // 1. 转换请求格式
            GuangDianTongRequest guangDianTongReq = paramAdapter.convertRequest(bidRequest, slot);
            if (guangDianTongReq == null) {
                return new ArrayList<>();
            }

            boolean flagLog = bidRequest.getFlagLog() != null && bidRequest.getFlagLog();
            if (flagLog) {
                log.info("guangdiantong slotId:{} req:{}", slot.getSlotId(), objectMapper.writeValueAsString(guangDianTongReq));
            }

            // 2. 构建 GET 请求参数
            String bidUrl = slot.getRouteAddress();
            if (!StringUtils.hasText(bidUrl)) {
                log.warn("广点通竞价URL为空 - slotId: {}, dspSlotId: {}", slot.getSlotId(), slot.getDspSlotId());
                return new ArrayList<>();
            }

            Map<String, Object> params = new HashMap<>();
            params.put("requestId", guangDianTongReq.getRequestId());
            params.put("placementId", guangDianTongReq.getPlacement().getPlacementId());
            params.put("adType", guangDianTongReq.getPlacement().getAdType());
            if (guangDianTongReq.getPlacement().getWidth() != null) {
                params.put("width", guangDianTongReq.getPlacement().getWidth());
            }
            if (guangDianTongReq.getPlacement().getHeight() != null) {
                params.put("height", guangDianTongReq.getPlacement().getHeight());
            }
            if (guangDianTongReq.getDevice() != null) {
                params.put("deviceId", guangDianTongReq.getDevice().getDeviceId());
                params.put("osType", guangDianTongReq.getDevice().getOsType());
                params.put("ip", guangDianTongReq.getDevice().getIp());
            }
            if (guangDianTongReq.getBidFloor() != null) {
                params.put("bidFloor", guangDianTongReq.getBidFloor());
            }

            Map<String, Object> headers = new HashMap<>();
            if (guangDianTongReq.getDevice() != null && StringUtils.hasText(guangDianTongReq.getDevice().getUserAgent())) {
                headers.put("User-Agent", guangDianTongReq.getDevice().getUserAgent());
            }

            // 3. 发送 HTTP GET 请求
            String content = NetUtil.httpGet(slot.getDspName(), bidUrl, params, headers);

            if (!StringUtils.hasText(content)) {
                return new ArrayList<>();
            }

            if (flagLog) {
                log.info("guangdiantong,slot:{},rep:{}", slot.getDspSlotCode(), content);
            }

            // 4. 解析响应
            GuangDianTongResponse guangDianTongRes = objectMapper.readValue(content, GuangDianTongResponse.class);
            if (guangDianTongRes == null || guangDianTongRes.getCode() == null || guangDianTongRes.getCode() != 0) {
                return new ArrayList<>();
            }

            if (guangDianTongRes.getAds() == null || guangDianTongRes.getAds().isEmpty()) {
                return new ArrayList<>();
            }

            // 5. 转换响应格式
            List<FullBidResponse> responses = new ArrayList<>();
            FullBidResponse bidResponse = paramAdapter.convertResponse(guangDianTongReq, guangDianTongRes, bidRequest, slot);
            if (bidResponse != null) {
                responses.add(bidResponse);
            }

            return responses;
        } catch (Exception e) {
            log.error("执行[guangdiantong] 异常 message:{}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    protected String getDspName() {
        return "guangdiantong";
    }
}

