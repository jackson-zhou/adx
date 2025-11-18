package com.dezhong.adx.rtb.manager.tianzao;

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

import com.dezhong.adx.rtb.manager.tianzao.enums.TianZaoCodeEnum;
import com.dezhong.adx.rtb.manager.tianzao.req.TianZaoReq;
import com.dezhong.adx.rtb.manager.tianzao.res.TianZaoRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StopWatch;

import jakarta.annotation.Resource;
import java.util.*;


/**
 * @author by wenfang.shen on 2022/10/10
 */
@Component
public class TianZaoRequestServiceImpl extends RequestService {
    @Resource
    private TianZaoParamAdapter tianZaoParamAdapter;

    @Override
    @SentinelResource("TianZaoRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            StopWatch stopWatch = new StopWatch();
            stopWatch.start();
            TianZaoReq requestDTO = tianZaoParamAdapter.getRequest(bidRequest, slot);
            if (Objects.isNull(requestDTO)) {
                return Lists.newArrayList();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("tianshuju slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("tianshuju,slot:{},res:{}", slot.getDspSlotCode(), content);
            }


            List<BidResponse> adxBidResponses = new ArrayList<>();
            TianZaoRes reponseDTO = JSON.parseObject(content, TianZaoRes.class);
            if (TianZaoCodeEnum.SUCCESS.getCode() == reponseDTO.getCode() && !CollectionUtils.isEmpty(reponseDTO.getData())) {
                adxBidResponses.add(tianZaoParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            stopWatch.stop();
            long totalTimeMillis = stopWatch.getTotalTimeMillis();
            if (totalTimeMillis > 300) {
                log.info("执行[tianshuju] 花费时间(单位：毫秒)：{}", totalTimeMillis);
            }
            return adxBidResponses;
        } catch (Exception e) {
            log.error("执行[tianshuju] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        TianZaoReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), TianZaoReq.class);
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
