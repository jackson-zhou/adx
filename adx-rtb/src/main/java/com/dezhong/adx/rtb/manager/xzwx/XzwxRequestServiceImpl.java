package com.dezhong.adx.rtb.manager.xzwx;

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
import com.dezhong.adx.rtb.manager.paijin.PaiJinParamAdapter;
import com.dezhong.adx.rtb.manager.paijin.req.PaiJinReq;
import com.dezhong.adx.rtb.manager.paijin.res.PaiJinRes;
import com.dezhong.adx.rtb.manager.xzwx.req.XzwxReq;
import com.dezhong.adx.rtb.manager.xzwx.res.XzwxRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.net.URLEncoder;
import java.security.Security;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class XzwxRequestServiceImpl extends RequestService {
    @Resource
    private XzwxParamAdapter xzwxParamAdapter;

    @Override
    @SentinelResource("XzwxRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            XzwxReq requestDTO = xzwxParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("xzwx slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("xzwx,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            XzwxRes reponseDTO = JSON.parseObject(content, XzwxRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && ObjectUtil.isNotEmpty(reponseDTO.getData()) && CollectionUtil.isNotEmpty(reponseDTO.getData().getAds()) && ObjectUtil.isNotEmpty(reponseDTO.getData().getAds().get(0)) && ObjectUtil.isNotEmpty(reponseDTO.getData().getAds().get(0).getClick()) && CollectionUtil.isNotEmpty(reponseDTO.getData().getAds().get(0).getClick().getReport_impress())){
                adxBidResponses.add(xzwxParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[xzwx] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[xzwx] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

//    @Override
//    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
//
//    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        PaiJinReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), PaiJinReq.class);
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
