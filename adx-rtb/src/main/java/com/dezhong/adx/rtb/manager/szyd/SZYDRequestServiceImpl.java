
package com.dezhong.adx.rtb.manager.szyd;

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
import com.dezhong.adx.rtb.manager.szyd.req.SZYDReq;
import com.dezhong.adx.rtb.manager.szyd.res.SZYDRes;
import com.dezhong.adx.rtb.util.AesUtil;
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
public class SZYDRequestServiceImpl extends RequestService {
    @Resource
    private SZYDParamAdapter szydParamAdapter;

    @Override
    @SentinelResource("SZYDRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            SZYDReq requestDTO = szydParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("szyd slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            header.put("User-Agent", requestDTO.getDevice().getUa());
            header.put("X-Forwarded-For", requestDTO.getDevice().getIp());
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("szyd,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            SZYDRes reponseDTO = JSON.parseObject(content, SZYDRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid()) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().getBid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().getBid().get(0))) {
                adxBidResponses.add(szydParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[szyd] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[szyd] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return AesUtil.encryptBase64(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0", slot.getEkey(), slot.getEkey().substring(0, 16), "AES/CBC/PKCS5Padding");
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        SZYDReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), SZYDReq.class);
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
