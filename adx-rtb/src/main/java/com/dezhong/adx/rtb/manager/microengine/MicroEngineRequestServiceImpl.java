package com.dezhong.adx.rtb.manager.microengine;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineBidRequest;
import com.dezhong.adx.rtb.manager.microengine.res.MicroEngineBidResponse;
import com.dezhong.adx.rtb.util.NetUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * MicroEngine RequestService
 *
 * @author jackson
 */
@Component
public class MicroEngineRequestServiceImpl extends RequestService {

    @Resource
    private MicroEngineAdapter microEngineAdapter;

    @Override
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            MicroEngineConfig config = parseConfig(slot);
            MicroEngineBidRequest requestDTO = microEngineAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return Collections.emptyList();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("microengine slotId:{}, req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = buildHeader(config);
            String url = buildRequestUrl(slot.getBidUrl(), config);
            if (log.isInfoEnabled()) {
                log.info("microengine http request -> slotId:{}, dspId:{}, url:{}, header:{}, body:{}",
                        slot.getSlotId(), slot.getDspId(), url, header, JSON.toJSONString(requestDTO));
            }
            String content = NetUtil.httpPost(slot.getDspName(), url, requestDTO, header);
            if (!StringUtils.hasText(content)) {
                if (flagLog) {
                    log.info("microengine slotId:{}, response empty", slot.getSlotId());
                }
                return Collections.emptyList();
            }
            if (flagLog) {
                log.info("microengine slotId:{}, res:{}", slot.getSlotId(), content);
            }
            log.info("microengine http response -> slotId:{}, dspId:{}, raw:{}", slot.getSlotId(), slot.getDspId(), content);
            MicroEngineBidResponse responseDTO = JSON.parseObject(content, MicroEngineBidResponse.class);
            BidResponse bidResponse = microEngineAdapter.getResponse(requestDTO, responseDTO, bidRequest, slot);
            if (bidResponse != null) {
                log.info("microengine slotId:{}, build bidResponse id:{}, impid:{}, winPrice:{}",
                        slot.getSlotId(), bidResponse.getId(), bidResponse.getImpid(), bidResponse.getWinPrice());
                return Collections.singletonList(bidResponse);
            }
            log.info("microengine slotId:{}, bidResponse null after parsing", slot.getSlotId());
        } catch (Exception e) {
            elog.error("执行[microengine] 异常 message:{}", e.getMessage(), e);
        }
        return new ArrayList<>();
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        // MicroEngine 默认采用明文价格，如需加密请在扩展配置中增加 priceEncrypt、ekey、ikey 后续实现
        return null;
    }

    private MicroEngineConfig parseConfig(Slot slot) {
        if (StringUtils.hasText(slot.getDspSlotExt())) {
            try {
                return JSON.parseObject(slot.getDspSlotExt(), MicroEngineConfig.class);
            } catch (Exception ignored) {
            }
        }
        return new MicroEngineConfig();
    }

    private Map<String, String> buildHeader(MicroEngineConfig config) {
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json;charset=utf-8");
        if (config != null && StringUtils.hasText(config.getToken())) {
            header.put("Authorization", config.getToken());
        }
        return header;
    }

    private String buildRequestUrl(String baseUrl, MicroEngineConfig config) {
        if (!StringUtils.hasText(baseUrl)) {
            return baseUrl;
        }
        if (config == null || !StringUtils.hasText(config.getMid())) {
            return baseUrl;
        }
        if (baseUrl.contains("mid=")) {
            return baseUrl;
        }
        if (baseUrl.contains("?")) {
            return baseUrl + "&mid=" + config.getMid();
        }
        return baseUrl + "?mid=" + config.getMid();
    }
}

