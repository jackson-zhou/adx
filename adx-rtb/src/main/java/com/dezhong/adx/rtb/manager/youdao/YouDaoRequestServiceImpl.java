package com.dezhong.adx.rtb.manager.youdao;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.youdao.req.YouDaoReq;
import com.dezhong.adx.rtb.manager.youdao.res.YouDaoRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @author by cjf on 2021/09/22.
 */
@Component
public class YouDaoRequestServiceImpl extends RequestService {

    @Resource
    private YouDaoParamAdapter youDaoParamAdapter;
    @Resource
    private StringRedisTemplate redis;
    private static final Logger templog = LoggerFactory.getLogger("temp");

    @Override
    @SentinelResource("YouDaoRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            List<BidResponse> adxBidResponses = new ArrayList<>();
            YouDaoReq req = youDaoParamAdapter.getRequest(bidRequest, slot);
            boolean flagLog = bidRequest.isFlagLog();
            if (req == null) {
                return adxBidResponses;
            }
            if (flagLog) {
                log.info("youdao,slot:{},req:{}", slot.getDspSlotCode(), JSON.toJSONString(req));
            }
            String reqjson = JSON.toJSONString(req);
            Map<String, Object> mapH = new HashMap<>();
            mapH.put("X-Forwarded-For", bidRequest.getDevice().getIp());
            mapH.put("User-Agent", bidRequest.getDevice().getUa());
            String content = NetUtil.httpGet(slot.getDspName(), slot.getBidUrl(), JSON.parseObject(reqjson), mapH);
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("youdao,slot:{},res:{}", slot.getDspSlotCode(), content);
            }

            YouDaoRes res = JSON.parseObject(content, YouDaoRes.class);
            adxBidResponses.add(youDaoParamAdapter.getResponse(req, res, bidRequest, slot));
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[youdao：{}] 花费时间(单位：毫秒)：{}", slot.getDspId(), endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行 [youdao：{}] 异常 message:{}", slot.getDspId(), e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }




    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
        YouDaoReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), YouDaoReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息", errorInfo)));
        }
        String reqjson = JSON.toJSONString(requestDTO);
        String content = NetUtil.httpGet(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), JSON.parseObject(reqjson));
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);
    }
}
