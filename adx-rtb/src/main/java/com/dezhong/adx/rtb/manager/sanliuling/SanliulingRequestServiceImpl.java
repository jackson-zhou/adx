package com.dezhong.adx.rtb.manager.sanliuling;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.pdd.PddConfig;
import com.dezhong.adx.rtb.manager.pdd.PddParamAdapter;
import com.dezhong.adx.rtb.manager.pdd.req.PddReq;
import com.dezhong.adx.rtb.manager.pdd.res.PddRes;
import com.dezhong.adx.rtb.manager.sanliuling.req.SanliulingReq;
import com.dezhong.adx.rtb.manager.sanliuling.res.SanliulingRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.*;


/**
 * @author Binny
 * @date 2025/12/10 17:55
 */
@Component
public class SanliulingRequestServiceImpl extends RequestService {
    @Resource
    private SanliulingParamAdapter sanliulingParamAdapter = new SanliulingParamAdapter();

    @Override
    @SentinelResource("SanliulingRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            SanliulingReq requestDTO = sanliulingParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("sanliuling slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }

            String content;
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Content-Encrypt", "false");
            header.put("Accept-Encoding", "gzip");
            content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("sanliuling slotId:{},code:{},res:{}",slot.getSlotId(), slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            SanliulingRes reponseDTO = JSON.parseObject(content, SanliulingRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO)
                    && CollectionUtil.isNotEmpty(reponseDTO.getAds())
                    && ObjectUtil.isNotEmpty(reponseDTO.getAds().get(0))
                    && CollectionUtil.isNotEmpty(reponseDTO.getAds().get(0).getCreative())
            ) {
                adxBidResponses.add(sanliulingParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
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
//            if (ObjectUtil.isNotEmpty(bidResponse.getWinPrice())){
//                PddConfig pddConfig = JSON.parseObject(slot.getDspSlotExt(), PddConfig.class);
//                return pirceEncrypt(pddConfig.getAdx_secret(), bidResponse.getWinPrice().toString());
//            }
            // 360是一价, 不需要回传加密价格
            return null;
        }catch (Exception e){
            log.error("360价格加密错误：{}",  e.getMessage());
        }
        return null;
    }
}
