package com.dezhong.adx.rtb.manager.tongcheng;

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
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.tongcheng.req.TongChengReq;
import com.dezhong.adx.rtb.manager.tongcheng.req.bean.TongChengImpressionReq;
import com.dezhong.adx.rtb.manager.tongcheng.res.TongChengRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.RSAEncryptUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class TongChengRequestServiceImpl extends RequestService {
    @Resource
    private TongChengParamAdapter tongChengParamAdapter;

    @Override
    @SentinelResource("TongChengRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            TongChengReq requestDTO = tongChengParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("tongcheng slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }

            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            header.put("adp-api-caller", "adp.api.gzsd");
            requestDTO.setTimestamp(System.currentTimeMillis());

            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), AesUtil.encryptBase64(JSON.toJSONString(requestDTO), "F7SMwJbqnj7Iws7K", "adp platform api", "AES/CBC/PKCS5Padding"), header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("tongcheng slotId:{} code:{},res:{}", slot.getSlotId(), slot.getDspSlotCode(), content.replaceAll("(\\r\\n|\\n|\\\\n|\\s)", ""));
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            TongChengRes reponseDTO = JSON.parseObject(content, TongChengRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && "200".equals(reponseDTO.getCode()) && "OK".equals(reponseDTO.getMessage())
                    && ObjectUtil.isNotEmpty(reponseDTO.getData()) && CollectionUtil.isNotEmpty(reponseDTO.getData().getImpressionTrackUrls())) {
                adxBidResponses.add(tongChengParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[tongcheng] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[tongcheng] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        System.out.println(AesUtil.encryptBase64("{\"app\":{\"appName\":\"七读免费小说\",\"packageName\":\"com.dj.sevenRead\",\"version\":\"4.8.8\"},\"device\":{\"adid\":\"1d7d6152e2c6a350\",\"brand\":\"HONOR\",\"deviceType\":0,\"height\":2262,\"hmsCoreVersion\":\"60900302\",\"imei\":\"\",\"imeiMd5\":\"\",\"ip\":\"175.2.61.185\",\"lat\":28.1975,\"lon\":112.968307,\"model\":\"NTN-AN20\",\"network\":0,\"oaid\":\"fdb8f16c-9896-4ffe-a1fa-c4c7d061e438\",\"operator\":0,\"orientation\":0,\"os\":\"android\",\"osv\":\"12\",\"userAgent\":\"Mozilla/5.0 (Linux; Android 12; NTN-AN20 Build/HONORNTN-AN20; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/92.0.4515.105 Mobile Safari/537.36\",\"width\":1080},\"imp\":{\"height\":684,\"heightRatio\":0,\"width\":503,\"widthRatio\":0},\"jaid\":{\"carrier\":\"mobile\",\"countrycode\":\"CN\",\"language\":\"zh_CN\",\"osv\":\"12\",\"sysdisksize\":\"0\",\"sysmemory\":\"0\"},\"positionId\":\"85cqyn4ujxts\",\"uuid\":\"13227179e2c64a169ca943283057b495\"}", "F7SMwJbqnj7Iws7K", "adp platform api", "AES/CBC/PKCS5Padding"));

    }
    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        try {
            if (slot.getDspSettlementType().equals(2)){
                return URLEncoder.encode(RSAEncryptUtil.encrypt(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0",
                        "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3mdUbFGJt98j5gFutX7/xhLnZJEFsL/CPJ+HZsQvLyZfRTLycRfhUuU33BUgfFeOeZ0DbkKrJ4kFu1rOvp9po2crjgn4jHkWorjmb+jPJ4ML1/39RX5B5lvQBxL98xLq5JBuFUsyULtMD9AmomR3yjRuJWK2b+KTw89ermCL+wY4XiH9lkSrbrM/zYIgVgnaKRjIa+Hq62t8jDNECDgmjS9p7Vk7WautzG8S4zMshf3BK7fhjVP3tlPjoqH3OyeyJC7tdFxBaj3nQWLFPv8RPpaawFmlqj3hlYU/RcBSYDsv+p82MlqQ7mVwP5MAwhO64EAslB+L55lcrC1HekSlXQIDAQAB")
                        , "utf-8");
            }
        }catch (Exception e){
            log.error("xiaowo价格加密错误：{}",  e.getMessage());
        }
        return null;
    }
}
