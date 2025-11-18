package com.dezhong.adx.rtb.manager.mitu;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.mitu.req.MiTuReq;
import com.dezhong.adx.rtb.manager.mitu.res.MiTuRes;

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
public class MiTuRequestServiceImpl extends RequestService {
    @Resource
    private MiTuParamAdapter miTuParamAdapter;

    @Override
    @SentinelResource("MiTuRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            MiTuReq requestDTO = miTuParamAdapter.getRequest(bidRequest, slot);
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("mitu slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl() + slot.getDspSlotCode(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("mitu,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            MiTuRes reponseDTO = JSON.parseObject(content, MiTuRes.class);

            if (ObjectUtil.isNotEmpty(reponseDTO) && 0 == reponseDTO.getCode() && ObjectUtil.isNotEmpty(reponseDTO.getData()) && ObjectUtil.isNotEmpty(reponseDTO.getData().getEvent())){
                adxBidResponses.add(miTuParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[mitu] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[mitu] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}
