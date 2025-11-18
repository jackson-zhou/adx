package com.dezhong.adx.rtb.manager.xiantui;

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
import com.dezhong.adx.rtb.manager.xiantui.req.XianTuiReq;
import com.dezhong.adx.rtb.manager.xiantui.res.XianTuiRes;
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
public class XianTuiRequestServiceImpl extends RequestService {
    @Resource
    private XianTuiPatamAdapter xianTuiPatamAdapter;

    @Override
    @SentinelResource("XianTuiRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            XianTuiReq requestDTO = xianTuiPatamAdapter.getRequest(bidRequest, slot);
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("xiantui slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            if (requestDTO == null) {
                return new ArrayList<>();
            }

            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("xiantui,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            XianTuiRes reponseDTO = JSON.parseObject(content, XianTuiRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0)) &&
                    CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) &&
                    ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) && (ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0).getAdm()) || ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0).getAdmvideo()) ||
                    ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0).getAdmnative()))) {
                adxBidResponses.add(xianTuiPatamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[xiantui] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[xiantui] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0";
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {


        XianTuiReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), XianTuiReq.class);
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
