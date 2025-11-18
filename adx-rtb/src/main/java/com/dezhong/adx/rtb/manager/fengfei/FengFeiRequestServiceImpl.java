package com.dezhong.adx.rtb.manager.fengfei;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.fengfei.req.FengFeiReq;
import com.dezhong.adx.rtb.manager.fengfei.res.FengFeiRes;
import com.dezhong.adx.rtb.util.AesUtil;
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
public class FengFeiRequestServiceImpl extends RequestService {
    @Resource
    private FengFeiParamAdapter fengFeiParamAdapter;

    @Override
    @SentinelResource("FengFeiRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            FengFeiReq requestDTO = fengFeiParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("fengfei slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("fengfei,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            FengFeiRes reponseDTO = JSON.parseObject(content, FengFeiRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getAds()) && ObjectUtil.isNotEmpty(reponseDTO.getAds().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getAds().get(0).getMurls())){
                adxBidResponses.add(fengFeiParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[fengfei] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[fengfei] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        if (ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) && slot.getDspSettlementType() == 2){
            byte[] pr = AesUtil.encrypt(bidResponse.getWinPrice().toString().getBytes(StandardCharsets.UTF_8), slot.getEkey().getBytes(StandardCharsets.UTF_8), "".getBytes(StandardCharsets.UTF_8), "AES/ECB/PKCS5Padding");
            if (pr != null){
                return Base64.getUrlEncoder().withoutPadding().encodeToString(pr);
            }
        }
        return null;
    }
}
