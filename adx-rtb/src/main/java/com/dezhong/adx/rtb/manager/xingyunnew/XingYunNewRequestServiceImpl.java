package com.dezhong.adx.rtb.manager.xingyunnew;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.xingyunnew.req.XingYunNewReq;
import com.dezhong.adx.rtb.manager.xingyunnew.res.XingYunNewRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class XingYunNewRequestServiceImpl extends RequestService {
    @Resource
    private XingYunNewParamAdapter xingYunNewParamAdapter;

    @Override
    @SentinelResource("XingYunNewRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            XingYunNewReq requestDTO = xingYunNewParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("XingYunNew slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            String data = sdf.format(new Date());
            String media_id = slot.getDspSlotExt();
            String position_id = slot.getDspSlotCode();
            String APP_KEY = "bd572d2d";
            String APP_SECRET = "54f566faf07dea7e81d4c4468c3da5a3";
            String METHOD = "POST";
            String path = "/ads/" + media_id + "/" + position_id;

            String text = METHOD + "&" +
                    path + "&" +
                    data + "&" +
                    JSON.toJSONString(requestDTO).length() + "&" +
                    DigestUtils.md5DigestAsHex(APP_SECRET.getBytes(StandardCharsets.UTF_8));


            Map<String, String> header = new HashMap<>();
            header.put("Accept", "application/json");
            header.put("Content-Type", "application/json");
            header.put("Cache-Control", "no-cache");
            header.put("Authorization", APP_KEY + ":" + DigestUtils.md5DigestAsHex(text.getBytes(StandardCharsets.UTF_8)));
            header.put("P-Date", data);
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl() + path, requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("XingYunNew,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            XingYunNewRes reponseDTO = JSON.parseObject(content, XingYunNewRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getBids()) && ObjectUtil.isNotEmpty(reponseDTO.getBids().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getBids().get(0).getShow_urls())) {
                adxBidResponses.add(xingYunNewParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[XingYunNew] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[XingYunNew] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        try {
            return encryptedPrice(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0", slot.getEkey().substring(0, 16));
        } catch (Exception e) {
            elog.error("XingYunNew 加密异常：{}", e.getMessage());
        }
        return null;
    }

    /**
     * 不走人群 ios 规则校验
     *
     * @param device     Device
     * @param bidRequest BidRequest
     * @return true 表示正常投放
     */
    private boolean iosRule(Device device, BidRequest bidRequest) {
        if (!StringUtils.hasText(device.getDevice_start_sec())
                || !StringUtils.hasText(device.getSystem_update_sec())
                || !StringUtils.hasText(device.getCountry())
                || !StringUtils.hasText(device.getLanguage())
                || !StringUtils.hasText(device.getHardware_model())
                || !StringUtils.hasText(device.getHardware_machine())
                || !StringUtils.hasText(device.getDevice_name_md5())
                || !StringUtils.hasText(device.getTime_zone())
                || ObjectUtils.isEmpty(device.getMem_total())
                || ObjectUtils.isEmpty(device.getDisk_total())) {
            bidRequest.setCheckInfo("Device -> caid|caid_version|hardware_machine|device_start_sec|system_update_sec|country|language|hardware_model|device_name_md5|time_zone|mem_total|disk_total 不能为空");
            return false;
        }
        return true;
    }


    private String encryptedPrice(String price, String appSecret) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        SecretKeySpec secretKey = new SecretKeySpec(appSecret.getBytes(StandardCharsets.UTF_8), "AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedPriceBytes = cipher.doFinal(price.getBytes(StandardCharsets.UTF_8));
        String encryptedPrice = Base64.getEncoder().encodeToString(encryptedPriceBytes);
        return encryptedPrice.replace('+', '-').replace('/', '_').replace("=", "");
    }

    private String decryptedPrice(String text, String appSecret) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        SecretKeySpec secretKey = new SecretKeySpec(appSecret.getBytes(StandardCharsets.UTF_8), "AES");
        // 解密
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decodedEncryptedPrice = Base64.getDecoder().decode(text.replace('-', '+').replace('_', '/'));
        byte[] decryptedPriceBytes = cipher.doFinal(decodedEncryptedPrice);
        return new String(decryptedPriceBytes, StandardCharsets.UTF_8);
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        XingYunNewReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), XingYunNewReq.class);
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
