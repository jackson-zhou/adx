package com.dezhong.adx.rtb.manager.puxing;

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
import com.dezhong.adx.rtb.manager.puxing.req.PuXingReq;
import com.dezhong.adx.rtb.manager.puxing.res.PuXingRes;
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
public class PuXingRequestServiceImpl extends RequestService {
    @Resource
    private PuXingPatamAdapter puXingPatamAdapter;

    @Override
    @SentinelResource("PuXingRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            PuXingReq requestDTO = puXingPatamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("puxing,slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("puxing,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            PuXingRes reponseDTO = JSON.parseObject(content, PuXingRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && ObjectUtil.isNotEmpty(reponseDTO.getStatus()) && reponseDTO.getStatus() == 200 && CollectionUtil.isNotEmpty(reponseDTO.getAdInfos()) &&
                    ObjectUtil.isNotEmpty(reponseDTO.getAdInfos().get(0))) {
                adxBidResponses.add(puXingPatamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[puxing] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[puxing] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

//    @Override
//    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
//        try {
//            if (slot.getDspSettlementType().equals(2)){
//                return aesEncrypt(bidResponse.getWinPrice().toString(), slot.getEkey());
//            }
//        }catch (Exception e){
//            log.error("xiaowo价格加密错误：{}",  e.getMessage());
//        }
//        return null;
//    }
//
//    /**
//     * AES 加密
//     */
//    public static String aesEncrypt(String code, String key) throws Exception {
//        byte[] enCodeFormat = key.getBytes(StandardCharsets.UTF_8);
//        SecretKeySpec skeySpec = new SecretKeySpec(enCodeFormat, "AES");
//        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
//        cipher.init(Cipher.ENCRYPT_MODE, skeySpec);
//        byte[] encrypted = cipher.doFinal(code.getBytes(StandardCharsets.UTF_8));
//        return safeUrlBase64Encode(encrypted);
//    }
//
//    /**
//     * 加解密价格放在 http 请求中，避免出现 http 中关键字报错，替换掉关键字
//     */
//    private static String safeUrlBase64Encode(byte[] data) {
//        String encodeBase64 = Base64.getEncoder().encodeToString(data);
//        String safeBase64Str = encodeBase64.replace('+', '-');
//        safeBase64Str = safeBase64Str.replace('/', '_');
//        safeBase64Str = safeBase64Str.replaceAll("=", "");
//        return safeBase64Str;
//    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        PuXingReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), PuXingReq.class);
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
