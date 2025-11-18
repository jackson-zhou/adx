package com.dezhong.adx.rtb.manager.wangxiang;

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
import com.dezhong.adx.rtb.manager.wangxiang.req.WangXiangReq;
import com.dezhong.adx.rtb.manager.wangxiang.res.WangXiangRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class WangXiangRequestServiceImpl extends RequestService {
    @Resource
    private WangXiangParamAdapter wangXiangParamAdapter;

    @Override
    @SentinelResource("WangXiangRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            WangXiangReq requestDTO = wangXiangParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("wangxiang slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Connection", "Keep-Alive");
            header.put("Authorization", "YpsH10qpusRw5nnbMS99IA==");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("wangxiang,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            WangXiangRes reponseDTO = JSON.parseObject(content, WangXiangRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0))) {
                adxBidResponses.add(wangXiangParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[wangxiang] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[wangxiang] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    private static byte[] toBytes(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4) + Character.digit(s.charAt(i + 1), 16));
        }
        return data;
    }

    public static String encrypter(String price, byte[] encryKeys) {
        try {
            byte[] key = toBytes(new String(encryKeys, StandardCharsets.UTF_8));
            SecretKeySpec skeySpec = new SecretKeySpec(key, "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, skeySpec);

            byte[] price_byte = cipher.doFinal(price.getBytes());

            byte[] price_base = new Base64().encode(price_byte);
            if (null != price_base) {
                return new String(price_base);
            }
        } catch (Exception e) {
//            log.error(e.getMessage(), e);
            return null;
        }
        return null;
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        try {
            return encrypter(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0", slot.getEkey().getBytes());
        } catch (Exception e) {
            log.error("wangxiang价格加密错误：{}", e.getMessage());
        }
        return null;
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        WangXiangReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), WangXiangReq.class);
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
