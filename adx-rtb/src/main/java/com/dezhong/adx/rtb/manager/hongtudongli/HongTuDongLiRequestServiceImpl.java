package com.dezhong.adx.rtb.manager.hongtudongli;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.hongtudongli.req.HongTuDongLiReq;
import com.dezhong.adx.rtb.manager.hongtudongli.res.HongTuDongLiRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class HongTuDongLiRequestServiceImpl extends RequestService {
    @Resource
    private HongTuDongLiParamAdapter hongTuDongLiParamAdapter;

    @Override
    @SentinelResource("HongTuDongLiRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            HongTuDongLiReq requestDTO = hongTuDongLiParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("hongtudongli slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("hongtudongli,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            HongTuDongLiRes reponseDTO = JSON.parseObject(content, HongTuDongLiRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid()) &&
                    CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().getBid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().getBid().get(0)) &&
                    ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().getBid().get(0).getEvents()) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().getBid().get(0).getEvents().getImp_urls())){
                adxBidResponses.add(hongTuDongLiParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[hongtudongli] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[hongtudongli] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : null;
    }
}
