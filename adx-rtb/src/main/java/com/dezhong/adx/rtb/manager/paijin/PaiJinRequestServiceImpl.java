package com.dezhong.adx.rtb.manager.paijin;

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
import com.dezhong.adx.rtb.manager.paijin.req.PaiJinReq;
import com.dezhong.adx.rtb.manager.paijin.res.PaiJinRes;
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
public class PaiJinRequestServiceImpl extends RequestService {
    @Resource
    private PaiJinParamAdapter paiJinParamAdapter;

    @Override
    @SentinelResource("PaiJinRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            PaiJinReq requestDTO = paiJinParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("paijin slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("paijin,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            PaiJinRes reponseDTO = JSON.parseObject(content, PaiJinRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getAds()) && ObjectUtil.isNotEmpty(reponseDTO.getAds().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getAds().get(0).getMetaGroup()) && CollectionUtil.isNotEmpty(reponseDTO.getAds().get(0).getMetaGroup().get(0).getWinNoticeUrls())) {
                adxBidResponses.add(paiJinParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[paijin] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[paijin] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        try {
            Security.addProvider(new BouncyCastleProvider());
            return URLEncoder.encode(Objects.requireNonNull(AesUtil.encryptBase64(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0", slot.getEkey(), "", "AES/ECB/PKCS7Padding")), "UTF-8");
        } catch (Exception e) {
            log.error("paijin价格加密错误：{}", e.getMessage());
        }
        return null;
    }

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
