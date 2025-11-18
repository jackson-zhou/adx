package com.dezhong.adx.rtb.manager.xiguawuxiannew;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.XiGuaWuXianRes;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.req.XiGuaWuXianReq;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zby  2023/2/1 11:31
 * 分成预算
 */
@Component
public class XiGuaWuXianNewRequestServiceImpl extends RequestService {

    @Resource
    private XiGuaWuXianNewParamAdapter xiGuaWuXianNewParamAdapter;


    @Override
    @SentinelResource("XiGuaWuXianNewRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            XiGuaWuXianReq requestDTO = xiGuaWuXianNewParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("xiguawuxian slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
        }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("xiguawuxian,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            XiGuaWuXianRes responseDTO = JSON.parseObject(content, XiGuaWuXianRes.class);

            if (ObjectUtil.isNotEmpty(responseDTO) && 0 == responseDTO.getResult() && ObjectUtil.isNotEmpty(responseDTO.getData()) && ObjectUtil.isNotEmpty(responseDTO.getData().getApp_event())){
                adxBidResponses.add(xiGuaWuXianNewParamAdapter.getResponse(requestDTO, responseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[xiguawuxian] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[xiguawuxian] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}
