package com.dezhong.adx.rtb.manager.kuaishou;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.kuaishou.req.KuaiShouReq;
import com.dezhong.adx.rtb.manager.kuaishou.res.KuaiShouRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class KuaiShouRequestServiceImpl extends RequestService {

    @Resource
    private KuaiShouParamAdapter kuaiShouParamAdapter;

    @Override
    @SentinelResource("KuaiShouRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            KuaiShouReq requestDTO = kuaiShouParamAdapter.getRequest(bidRequest, slot);

            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("kuaishou slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json");
            header.put("User-Agent", bidRequest.getDevice().getUa());
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("kuaishou,slot:{},rep:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            KuaiShouRes reponseDTO = JSON.parseObject(content, KuaiShouRes.class);
            if (CollectionUtil.isNotEmpty(reponseDTO.getImpAdInfo())) {
                if (CollectionUtil.isNotEmpty(reponseDTO.getImpAdInfo().get(0).getAdInfo())
                        && ObjectUtil.isNotEmpty(reponseDTO.getImpAdInfo().get(0).getAdInfo().get(0))) {
                    if (StringUtil.isNotEmpty(reponseDTO.getImpAdInfo().get(0).getAdInfo().get(0).getAdBaseInfo().getShowUrl())) {
                        adxBidResponses.add(kuaiShouParamAdapter.getResponse(requestDTO, reponseDTO.getImpAdInfo().get(0).getAdInfo().get(0), bidRequest, slot));
                    }
                }
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[kuaishou] 花费时间(单位：毫秒)：" + endTime);
            }
            adxBidResponses.removeIf(Objects::isNull);
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[kuaishou] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        KuaiShouConfig config = JSON.parseObject(slot.getDspSlotExt(), KuaiShouConfig.class);
        if ("加密".equals(config.getEncryptionMode())) {
            try {
                String encrypPirce = URLEncoder.encode(Objects.requireNonNull(AesUtil.encryptBase64(bidResponse.getWinPrice().toString(),
                        config.getKey(), "", "AES/ECB/PKCS5Padding")), "UTF-8");
                encrypMacroReplace(bidResponse);
                return encrypPirce;
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                elog.error("执行[kuaishou] 异常 message:{}", e.getMessage(), e);
            }
        }
        return bidResponse.getWinPrice().toString();
    }

    private void encrypMacroReplace(BidResponse bidResponse) {
        if (!StringUtils.hasText("__PRTYPE__")) {
            return;
        }
        if (StringUtils.hasText(bidResponse.getNurl())) {
            String oldStr = bidResponse.getNurl().replace("__PRTYPE__", "encrypt");
            bidResponse.setNurl(oldStr);
        }
        if (StringUtils.hasText(bidResponse.getLurl())) {
            String oldStr = bidResponse.getLurl().replace("__PRTYPE__", "encrypt");
            bidResponse.setLurl(oldStr);
        }
        if (CollectionUtil.isNotEmpty(bidResponse.getNurls())) {
            List<String> tagurl = new ArrayList<>();
            for (String nurl : bidResponse.getNurls()) {
                String oldStr = nurl.replace("__PRTYPE__", "encrypt");
                tagurl.add(oldStr);
            }
            bidResponse.setNurls(tagurl);
        }
        List<Track> tracking = new ArrayList<>();
        for (Track track : bidResponse.getTracking()) {
            List<String> tagurl = new ArrayList<>();
            if (CollectionUtil.isNotEmpty(track.getUrls())) {
                for (int i = 0; i < track.getUrls().size(); i++) {
                    if (track.getUrls().get(i).contains("__PRTYPE__")) {
                        String oldStr = track.getUrls().get(i).replace("__PRTYPE__", "encrypt");
                        tagurl.add(oldStr);
                    } else {
                        tagurl.add(track.getUrls().get(i));
                    }
                }
            }
            tracking.add(Track.builder().event(track.getEvent()).urls(tagurl).build());
        }
        bidResponse.setTracking(tracking);
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        KuaiShouReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), KuaiShouReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息", errorInfo)));
        }
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");
        String content = NetUtil.httpPost(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), requestDTO, header);
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);
    }
}
