package com.dezhong.adx.rtb.manager.jfzy;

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
import com.dezhong.adx.rtb.manager.jfzy.req.JfzyReq;
import com.dezhong.adx.rtb.manager.jfzy.res.JfzyRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * @author Szl
 * @date 2021/11/25 17:38     版本 1.5.5
 */
@Component
public class JfzyRequestServiceImpl extends RequestService {

    @Resource
    private JfzyParamAdapter jfzyParamAdapter;

    @Override
    @SentinelResource("JfzyRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long statTime = System.currentTimeMillis();
            JfzyReq requestDTO = jfzyParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("jfzy slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            String content = NetUtil.httpGet(slot.getDspName(), slot.getBidUrl(), JSON.parseObject(JSON.toJSONString(requestDTO)));
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("jfzy,slot:{},rep:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            JfzyRes response = JSON.parseObject(content, JfzyRes.class);
            if (ObjectUtil.isNotEmpty(response) && CollectionUtil.isNotEmpty(response.getMonitorUrl())) {
                adxBidResponses.add(jfzyParamAdapter.getResponse(requestDTO, response, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - statTime;
            if (endTime > 300) {
                log.info("执行[jfzy] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[jfzy] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

//    @Override
//    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
//        return bidResponse.getWinPrice().toString();
//    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
        JfzyReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), JfzyReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
             elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
      }

        String content = NetUtil.httpGet(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), JSON.parseObject(JSON.toJSONString(requestDTO)));
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);

    }
}
