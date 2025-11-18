package com.dezhong.adx.rtb.manager.yixin;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.yixin.req.YiXinReq;
import com.dezhong.adx.rtb.manager.yixin.res.YiXinRes;
import com.dezhong.adx.rtb.util.NetUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.*;


/**
 * @author Szl
 * @date 2021/11/25 17:38
 */
@Component
public class YiXinRequestServiceImpl extends RequestService {

    @Resource
    private YiXinParamAdapter yiXinParamAdapter;

    @Override
    @SentinelResource("YiXinRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            YiXinReq requestDTO = yiXinParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            YiXinConfig yiXinConfig = JSON.parseObject(slot.getDspSlotExt(), YiXinConfig.class);
            String nonce = UUID.randomUUID().toString().replace("-", "").toUpperCase();
            String timestamp = String.valueOf(System.currentTimeMillis() / 1000);
            String clientType = "99999";
            String clientVersion = "0";
            String deviceId = "0";
            String apiVersion = "2.0.5";
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json");
            header.put("x-yx-AppKey", yiXinConfig.getAppKey());
            header.put("X-YX-TimeStamp", timestamp);
            header.put("X-YX-Nonce", nonce);
            header.put("X-YX-ClientType", clientType);
            header.put("X-YX-ClientVersion", clientVersion);
            header.put("X-YX-DeviceId", deviceId);
            header.put("X-YX-APIVersion", apiVersion);
            header.put("X-YX-CheckSum", CheckSumBuilder.getCheckSum(null, nonce, timestamp, clientType, clientVersion, apiVersion, deviceId, JSON.toJSONString(requestDTO), yiXinConfig.getAppSecret()));
            if (flagLog) {
                log.info("yixin slotId:{} req:{},header:{}", slot.getSlotId(), JSON.toJSONString(requestDTO), JSON.toJSONString(header));
            }
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("yixin,slot:{},res:{}", slot.getDspSlotCode(), content);
            }

            List<BidResponse> adxBidResponses = new ArrayList<>();
            YiXinRes reponseDTO = JSON.parseObject(content, YiXinRes.class);
            if (ObjectUtils.isNotEmpty(reponseDTO.getData())) {
                if (CollectionUtil.isNotEmpty(reponseDTO.getData().getAds())) {
                    if (CollectionUtil.isNotEmpty(reponseDTO.getData().getAds().get(0).getImp_tracks())) {
                        adxBidResponses.add(yiXinParamAdapter.getResponse(requestDTO, reponseDTO.getData(), bidRequest, slot));
                    }
                }
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[yixin] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[yixin] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return bidResponse.getWinPrice().toString();
    }



}
