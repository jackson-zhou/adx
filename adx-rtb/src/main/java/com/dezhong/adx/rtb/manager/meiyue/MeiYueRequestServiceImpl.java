package com.dezhong.adx.rtb.manager.meiyue;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.meiyue.req.MeiYueReq;
import com.dezhong.adx.rtb.manager.meiyue.res.MeiYueRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class MeiYueRequestServiceImpl extends RequestService {
    @Resource
    private MeiYueParamAdapter meiYueParamAdapter;

    @Override
    @SentinelResource("MeiYueRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            MeiYueReq requestDTO = meiYueParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("meiyue slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("meiyue,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            log.info("meiyue,slot:{},res:{}", slot.getDspSlotCode(), content);
            List<BidResponse> adxBidResponses = new ArrayList<>();
            MeiYueRes reponseDTO = JSON.parseObject(content, MeiYueRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && 0 == reponseDTO.getCode() && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0)) &&
                    CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0))) {
                adxBidResponses.add(meiYueParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[meiyue] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[meiyue] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : null;
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        MeiYueReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), MeiYueReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息", errorInfo)));
        }
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json;charset=utf-8");
        header.put("Accept", "application/json;charset=utf-8");
        String content = NetUtil.httpPost(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), requestDTO, header);
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);
    }
}
