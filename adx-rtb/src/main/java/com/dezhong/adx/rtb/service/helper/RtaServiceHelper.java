package com.dezhong.adx.rtb.service.helper;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.SecureUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.rta.MiaoZhenRtaDataRes;
import com.dezhong.adx.rtb.bean.rta.MiaoZhenRtaRes;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.constant.TagIndexConstants;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.Base64Utils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.util.BitSet;

/**
 * @author by cjf on 2022/07/31.
 */
@Component
public class RtaServiceHelper {

    private final Logger log = LoggerFactory.getLogger(getClass());
    private final Logger elog = LoggerFactory.getLogger("error");
    private final Logger temp = LoggerFactory.getLogger("temp");

    private final static String dealId = "1144253";
    private final static String accessKeyId = "4931e467b6ea5bca41f5";
    private final static String accessKeySecret = "4931e467b6ea5bca41f5323db64deee0";

    @Resource
    private StringRedisTemplate redis;

    /**
     * Rta 秒针定向规则
     *
     * @param request 请求信息
     * @param slot 请求广告信息
     * @return false 表示未通过
     */
    public boolean miaoZhenRtaAsk(BidRequest request, Slot slot) {
        if (!StringUtils.hasText(request.getUserIdMd5())) {
            return false;
        }
        String hashKey = RedisConstants.RTA_USER_TAG + StringUtil.hashModulo(request.getUserIdMd5(), SystemConstants.RTA_USER_BUCKET);
        Object tagVal = redis.opsForHash().get(hashKey, request.getUserIdMd5());
        if (tagVal != null) {
            BitSet tagIndex = StringUtil.binaryToBitSet(new BigInteger(tagVal.toString(), 16).toString(2));
            // 判断是否有调用过秒针接口
            boolean flag = tagIndex.get(TagIndexConstants.miaoZhengTagIndex[0]);
            if (flag) {
                // 黑名单判断
                return !tagIndex.get(TagIndexConstants.miaoZhengTagIndex[1]);
            } else {
                return miaoZhenRtaRequest(request, hashKey, tagIndex, slot);
            }
        }
        return miaoZhenRtaRequest(request, hashKey, new BitSet(), slot);
    }

    public boolean miaoZhenRtaRequest(BidRequest request, String hashKey, BitSet tagIndex, Slot slot) {
        try {
            redis.opsForHash().increment(RedisConstants.SECOND_HAND_INTERFACE_CALL_NUMBER, slot.getChannelId() + "_" + slot.getSlotId() + "_" + slot.getDspId() + "_" + slot.getDspSlotId(), 1);
            int nonce = RandomUtil.randomInt(1000000000);
            long ts = System.currentTimeMillis();
            String method = "POST";
            String uri = "/RTQ/blk";
            String body = "[{\"dealId\":\"" + dealId + "\",\"device\":\"" + request.getUserIdMd5() + "\"}]";
            String encryptText = method + uri + nonce + ts + body;
            String s = Base64Utils.encodeToString(SecureUtil.hmacSha1(accessKeySecret).digest(encryptText));
            String finaluri = "http://rtq_bj.mm.nequal.com" + uri +
                    "?s=" + URLEncoder.encode(s, "UTF-8") +
                    "&a=" + accessKeyId +
                    "&n=" + nonce +
                    "&t=" + ts +
                    "&v=" + 1 +
                    "&mv=" + 2;
            String content = NetUtil.httpPost(finaluri, body);
            if(request.isFlagLog()){
                log.info("mz data:{}",content);
            }
            if (StringUtils.hasText(content)) {
                MiaoZhenRtaRes rtaRes = JSON.parseObject(content, MiaoZhenRtaRes.class);
                if ("ok".equals(rtaRes.getMsg()) && CollectionUtil.isNotEmpty(rtaRes.getResult())) {
                    temp.info("mz usermd5:{},data:{}", request.getUserIdMd5(), content);
                    MiaoZhenRtaDataRes miaoZhenRtaDataRes = rtaRes.getResult().get(0);
                    tagIndex.set(TagIndexConstants.miaoZhengTagIndex[0]);
                    tagIndex.set(TagIndexConstants.miaoZhengTagIndex[1], miaoZhenRtaDataRes.getScore() > 7);
                    String bit = StringUtil.bitSetToBinary(tagIndex);
                    redis.opsForHash().put(hashKey, request.getUserIdMd5(), new BigInteger(bit, 2).toString(16));
                    return miaoZhenRtaDataRes.getScore() < 7;
                }
            }
        } catch (Exception e) {
            elog.error("mz error:{}", e.getMessage(), e);
        }
        return false;
    }


}
