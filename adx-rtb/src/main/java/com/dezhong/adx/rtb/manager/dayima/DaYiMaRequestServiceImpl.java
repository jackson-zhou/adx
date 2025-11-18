package com.dezhong.adx.rtb.manager.dayima;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.dayima.req.DaYiMaReq;
import com.dezhong.adx.rtb.manager.dayima.res.DaYiMaRes;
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
 * @date 2021/11/25 17:38
 */
@Component
public class DaYiMaRequestServiceImpl extends RequestService {

    @Resource
    private DaYiMaParamAdapter daYiMaParamAdapter;

    @Override
    @SentinelResource("DaYiMaRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            DaYiMaReq requestDTO = daYiMaParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("chuanguang slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json");
            if (bidRequest.isFlagLog()) {
                log.info("dayima,slot:{},req:{}", slot.getDspSlotCode(), JSON.toJSONString(requestDTO));
            }

            String resUrl = "https://ssp-x.yoloho.com/ad/m";
            if ("a7553c9779404018".equals(slot.getDspSlotCode()) || "2fa4db4dffe94b07".equals(slot.getDspSlotCode())){
                resUrl = "http://ssp-x.test.yoloho.com/ad/rtb/m/shidai";
            }else if (slot.getDspSettlementType() == 2) {
                resUrl = "https://ssp-x.yoloho.com/ad/rtb/m/shidai";
            }

            String content = NetUtil.httpPost(slot.getDspName(), resUrl, requestDTO, header);
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("dayima,slot:{},res:{}", slot.getDspSlotCode(), content);
            }

            List<BidResponse> adxBidResponses = new ArrayList<>();
            DaYiMaRes reponseDTO = JSON.parseObject(content, DaYiMaRes.class);
            if (ObjectUtils.isNotEmpty(reponseDTO)){
                if (ObjectUtils.isNotEmpty(reponseDTO.getData())){
                    if (CollectionUtil.isNotEmpty(reponseDTO.getData().getBidList())) {
                        if (CollectionUtil.isNotEmpty(reponseDTO.getData().getBidList().get(0).getAdms())) {
                            if (CollectionUtil.isNotEmpty(reponseDTO.getData().getBidList().get(0).getAdms().get(0).getImp_trackers())) {
                                adxBidResponses.add(daYiMaParamAdapter.getResponse(requestDTO, reponseDTO.getData().getBidList().get(0), bidRequest, slot));
                            }
                        }
                    }
                }
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[dayima] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[dayima] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        //此处 Key，和    iv 是相同值
//        return AesUtil.encodeHex(bidResponse.getWinPrice().toString(), slot.getEkey(), slot.getEkey(), "AES/CBC/PKCS5Padding");

        //此处 Key，和    iv 是相同值
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : null;
    }
}
