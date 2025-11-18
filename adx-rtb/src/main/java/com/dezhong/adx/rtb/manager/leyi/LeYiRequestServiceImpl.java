package com.dezhong.adx.rtb.manager.leyi;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.leyi.req.LeYiReq;
import com.dezhong.adx.rtb.manager.leyi.res.LeYiRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class LeYiRequestServiceImpl extends RequestService {
    @Resource
    private LeYiParamAdapter leYiParamAdapter;

    @Override
    @SentinelResource("LeYiRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            LeYiReq requestDTO = leYiParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("leyi slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

//            String content = "{ \"id\": \"sd7QDosWzFmbSbaUx6N51675054029663\", \"seatbid\": [ { \"bid\": [ { \"id\": \"sd7QDosWzFmbSbaUx6N51675054029663\", \"dp_tracks\": [ \"http://xxxxx\" ], \"imp_tracks\": [ \"http://xxxx\" ], \"click_tracks\": [ \"http://xxxx\" ], \"image\": { \"url\": \"xxxx\", \"w\": 720, \"h\": 1280 }, \"is_deep\": true, \"landing_url\": \"xxx\", \"deeplink\": \"xxx\" } ] } ] }";
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("leyi slotId:{},code:{},res:{}", slot.getSlotId(), slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            LeYiRes reponseDTO = JSON.parseObject(content, LeYiRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid())
                    && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) &&
                    ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0).getImp_tracks())) {
                adxBidResponses.add(leYiParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[leyi] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[leyi] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        if (slot.getDspSettlementType().equals(0) && bidResponse.getBasePrice() > 0) {
            return bidResponse.getBasePrice().toString();
        }
        return null;
    }

}
