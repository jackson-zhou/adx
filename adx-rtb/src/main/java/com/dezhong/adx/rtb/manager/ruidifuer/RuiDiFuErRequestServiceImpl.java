package com.dezhong.adx.rtb.manager.ruidifuer;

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

import com.dezhong.adx.rtb.manager.ruidifuer.req.RuiDiFuErReq;
import com.dezhong.adx.rtb.manager.ruidifuer.res.RuiDiFuErRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StopWatch;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * @author by wenfang.shen on 2022/10/26
 */
@Slf4j
@Component
public class RuiDiFuErRequestServiceImpl extends RequestService {

    @Resource
    private RuiDiFuErParamAdapter ruiDiFuErParamAdapterl;

    @Override
    @SentinelResource("RuiDiFuErRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            StopWatch stopWatch = new StopWatch();
            stopWatch.start();
            RuiDiFuErReq requestDTO = ruiDiFuErParamAdapterl.getRequest(bidRequest, slot);
            if (Objects.isNull(requestDTO)) {
                return Lists.newArrayList();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("ruidifuer slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(flagLog));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("ruidifuer,slot:{},res:{}", slot.getDspSlotCode(), content);
            }

            List<BidResponse> adxBidResponses = new ArrayList<>();
            RuiDiFuErRes reponseDTO = JSON.parseObject(content, RuiDiFuErRes.class);
            if (Objects.nonNull(reponseDTO) && !CollectionUtils.isEmpty(reponseDTO.getAds())){
                adxBidResponses.add(ruiDiFuErParamAdapterl.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            stopWatch.stop();
            long totalTimeMillis = stopWatch.getTotalTimeMillis();
            if (totalTimeMillis > 300) {
                log.info("执行[ruidifuer] 花费时间(单位：毫秒)：{}", totalTimeMillis);
            }
            return adxBidResponses;
        } catch (Exception e) {
            log.error("执行[ruidifuer] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        RuiDiFuErReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), RuiDiFuErReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
             elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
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
