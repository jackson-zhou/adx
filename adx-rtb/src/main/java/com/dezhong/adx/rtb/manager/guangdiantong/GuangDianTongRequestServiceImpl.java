package com.dezhong.adx.rtb.manager.guangdiantong;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.guangdiantong.req.GuangDianTongReq;
import com.dezhong.adx.rtb.manager.guangdiantong.res.GuangDianTongRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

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
public class GuangDianTongRequestServiceImpl extends RequestService {
    protected final Logger templog = LoggerFactory.getLogger("temp");
    @Resource
    private GuangDianTongParamAdapter guangDianTongParamAdapter;
    @Override
    @SentinelResource("GuangDianTongRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long statTime = System.currentTimeMillis();
            GuangDianTongReq requestDTO = guangDianTongParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("guangdiantong slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, Object> mapH = new HashMap<>();
            mapH.put("X-Forwarded-For", bidRequest.getDevice().getIp());
            String content = NetUtil.httpGet(slot.getDspName(), slot.getBidUrl(), JSON.parseObject(JSON.toJSONString(requestDTO)), mapH);
            if (!StringUtils.hasText(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("guangdiantong,slotId:{},slot:{},res:{}", slot.getSlotId(), slot.getDspSlotCode(), StringUtil.pdJsonPrint(content));
            }

            List<BidResponse> adxBidResponses = new ArrayList<>();
            JSONObject jsonObject = JSON.parseObject(content);
            if (ObjectUtil.isEmpty(jsonObject.getJSONObject("data"))) {
                return new ArrayList<>();
            } else if (CollectionUtil.isEmpty(jsonObject.getJSONObject("data").getJSONObject(slot.getDspSlotCode()))) {
                return new ArrayList<>();
            }
            String listData = jsonObject.getJSONObject("data").getJSONObject(slot.getDspSlotCode()).getJSONArray("list").toJSONString();
            List<GuangDianTongRes> reponseDTO = JSON.parseArray(listData, GuangDianTongRes.class);
            if (CollectionUtil.isNotEmpty(reponseDTO)) {
                GuangDianTongRes ad = reponseDTO.get(0);
                if (StringUtils.hasText(ad.getImpression_link())) {
                    adxBidResponses.add(guangDianTongParamAdapter.getResponse(requestDTO, ad, bidRequest, slot));
                }
            }

            long endTime = System.currentTimeMillis() - statTime;
            if (endTime > 300) {
                log.info("执行[guangdiantong] 花费时间(单位:毫秒):" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[guangdiantong] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }


}
