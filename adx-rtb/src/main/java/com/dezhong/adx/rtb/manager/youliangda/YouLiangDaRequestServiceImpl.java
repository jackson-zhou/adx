
package com.dezhong.adx.rtb.manager.youliangda;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.youliangda.req.YouLiangDaReq;
import com.dezhong.adx.rtb.manager.youliangda.res.YouLiangDaRes;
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
public class YouLiangDaRequestServiceImpl extends RequestService {
    @Resource
    private YouLiangDaParamAdapter youLiangDaParamAdapter;

    @Override
    @SentinelResource("YouLiangDaRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            YouLiangDaReq requestDTO = youLiangDaParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("youliangda slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept-Encoding", "gzip");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("youliangda,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            YouLiangDaRes reponseDTO = JSON.parseObject(content, YouLiangDaRes.class);
            if (CollectionUtil.isNotEmpty(reponseDTO.getAds()) && ObjectUtil.isNotEmpty(reponseDTO.getAds().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getAds().get(0).getTrackList()) && ObjectUtil.isNotEmpty(reponseDTO.getAds().get(0).getTrackList().get(0))){
                adxBidResponses.add(youLiangDaParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[youliangda] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[youliangda] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0";
    }
}
