package com.dezhong.adx.rtb.manager.liuyi;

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
import com.dezhong.adx.rtb.manager.liuyi.req.LiuYiJsonReq;
import com.dezhong.adx.rtb.manager.liuyi.req.LiuYiReq;
import com.dezhong.adx.rtb.manager.liuyi.res.LiuYiRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class LiuYiRequestServiceImpl extends RequestService {
    @Resource
    private LiuYiParamAdapter liuYiParamAdapter;

    @Override
    @SentinelResource("LiuYiRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            LiuYiJsonReq requestDTO = liuYiParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            LiuYiConfig liuYiConfig = JSON.parseObject(slot.getDspSlotExt(), LiuYiConfig.class);
            String reqJson = Base64.encodeBase64String(AesUtil.encrypt(JSON.toJSONString(requestDTO).getBytes(StandardCharsets.UTF_8), liuYiConfig.getKey().getBytes(StandardCharsets.UTF_8), liuYiConfig.getIv().getBytes(StandardCharsets.UTF_8), "AES/CBC/PKCS5Padding"));
            if (flagLog) {

            }
            log.info("liuyi slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            log.info("liuyi slotId:{} AesReq:{}", slot.getSlotId(), JSON.toJSONString(LiuYiReq.builder()
                    .appId(liuYiConfig.getAppid())
                    .md(reqJson)
                    .build()));

            JSONObject reqParam = JSON.parseObject(JSON.toJSONString(LiuYiReq.builder()
                    .appId(liuYiConfig.getAppid())
                    .md(reqJson)
                    .build()));
            List<NameValuePair> params = new ArrayList<>();
            reqParam.keySet().forEach(key -> params.add(new BasicNameValuePair(key, reqParam.get(key).toString())));
            String content = NetUtil.postWithParamsForString(slot.getDspName(), slot.getBidUrl(), params);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("liuyi,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            log.info("liuyi,slot:{},res:{}", slot.getDspSlotCode(), content);
            List<BidResponse> adxBidResponses = new ArrayList<>();
            LiuYiRes reponseDTO = JSON.parseObject(content, LiuYiRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getData()) && ObjectUtil.isNotEmpty(reponseDTO.getData().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getData().get(0).getImpTrackers())) {
                adxBidResponses.add(liuYiParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[liuyi] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[liuyi] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

//    @Override
//    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
//        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : null;
//    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        LiuYiReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), LiuYiReq.class);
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
