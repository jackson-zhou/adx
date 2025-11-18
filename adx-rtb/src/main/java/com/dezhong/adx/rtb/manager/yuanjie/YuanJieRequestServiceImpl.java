package com.dezhong.adx.rtb.manager.yuanjie;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.yuanjie.req.YuanJieReq;
import com.dezhong.adx.rtb.manager.yuanjie.res.YuanJieRes;
import com.dezhong.adx.rtb.util.AesUtil;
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
public class YuanJieRequestServiceImpl extends RequestService {
    @Resource
    private YuanJieParamAdapter yuanJieParamAdapter;

    @Override
    @SentinelResource("YuanJieRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            YuanJieReq requestDTO = yuanJieParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("yuanjie slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            YuanJieConfig yuanJieConfig = JSON.parseObject(slot.getDspSlotExt(), YuanJieConfig.class);
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl() + yuanJieConfig.getAppId(), AesUtil.encodeBase64(JSON.toJSONString(requestDTO), yuanJieConfig.getKey()), header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("yuanjie,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            YuanJieRes reponseDTO = JSON.parseObject(content, YuanJieRes.class);
            if ("ok".equals(reponseDTO.getMsg()) && ObjectUtil.isNotEmpty(reponseDTO.getResult())) {
                adxBidResponses.add(yuanJieParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[yuanjie] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[yuanjie] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}
