package com.dezhong.adx.rtb.manager.pdd;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.pdd.req.PddReq;
import com.dezhong.adx.rtb.manager.pdd.res.PddRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class PddRequestServiceImpl extends RequestService {
    @Resource
    private PddParamAdapter pddParamAdapter;

    @Override
    @SentinelResource("PddRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            PddReq requestDTO = pddParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("pdd_hz slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }

            String content;
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("pdd_hz slotId:{},code:{},res:{}",slot.getSlotId(), slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            PddRes reponseDTO = JSON.parseObject(content, PddRes.class);
            if (CollectionUtil.isNotEmpty(reponseDTO.getSeatbid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0)) &&
                    CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0)) &&
                    CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0).getIurl())) {
                adxBidResponses.add(pddParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[pdd_hz] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[pdd_hz] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        try {
            if (ObjectUtil.isNotEmpty(bidResponse.getWinPrice())){
                PddConfig pddConfig = JSON.parseObject(slot.getDspSlotExt(), PddConfig.class);
                return pirceEncrypt(pddConfig.getAdx_secret(), bidResponse.getWinPrice().toString());
            }
        }catch (Exception e){
            log.error("pdd_hz价格加密错误：{}",  e.getMessage());
        }
        return null;
    }

    public static String pirceEncrypt(String adx_secret, String pirce)
            throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException,
            IllegalBlockSizeException, BadPaddingException {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(adx_secret.getBytes(), "AES"));
        return new String(Base64.getEncoder().encode(cipher.doFinal(pirce.getBytes())));
    }

}
