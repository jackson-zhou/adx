package com.dezhong.adx.rtb.manager.yongqi;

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
import com.dezhong.adx.rtb.manager.yongqi.req.YongQiReq;
import com.dezhong.adx.rtb.manager.yongqi.res.YongQiRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class YongQiRequestServiceImpl extends RequestService {
    @Resource
    private YongQiParamAdapter yongQiParamAdapter;

    @Override
    @SentinelResource("YongQiRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            YongQiReq requestDTO = yongQiParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("yongqi slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("yongqi,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            YongQiRes reponseDTO = JSON.parseObject(content, YongQiRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getImp()) && ObjectUtil.isNotEmpty(reponseDTO.getImp().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getImp().get(0).getImptk())) {
                adxBidResponses.add(yongQiParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[yongqi] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[yongqi] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }


    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        if (StringUtils.hasText(slot.getEkey())) {
            String key = slot.getEkey().split("[_]")[0];
            String priceUnit = slot.getEkey().split("[_]")[1];
            //判断预算是否出价单位为：元
            if ("1".equals(priceUnit)) {
                return AesUtil.encryptBase64Encode(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? String.valueOf(bidResponse.getWinPrice() / 100) : "0", key);
            } else {
                return AesUtil.encryptBase64Encode(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? String.valueOf(bidResponse.getWinPrice()) : "0", key);
            }
        }
        return null;
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        YongQiReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), YongQiReq.class);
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
