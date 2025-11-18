package com.dezhong.adx.rtb.manager.didi;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.didi.protobuf.DidiRtb;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import com.google.protobuf.util.JsonFormat;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.entity.ByteArrayEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import javax.crypto.Mac;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

/**
 * @author by cjf on 2021/08/10.
 */
@Slf4j
@Component
public class DidiServiceImpl extends RequestService {

    protected final Logger templog = LoggerFactory.getLogger("temp");
    public static final int INITV_SIZE = 16;

    @Resource
    private DidiParamAdapter didiParamAdapter;
    @Resource
    private StringRedisTemplate redis;

    @Override
    @SentinelResource("DidiServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            List<BidResponse> adxBidResponses = new ArrayList<>();
            BasicBidRequest requestDTO = didiParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null && !slot.getIsTest()) {
                return adxBidResponses;
            }

            DidiRtb.BidRequest.Builder req = (DidiRtb.BidRequest.Builder) requestDTO.getPdFormat();
            if (bidRequest.isFlagLog()) {
                log.info("didi,slotId:{},dspCode:{}, req:{}",slot.getSlotId(), slot.getDspSlotCode(), StringUtil.pdJsonPrint(req));
            }
            DidiRtb.BidResponse responseDTO;

             if (slot.getIsTest() && slot.getSlotTypeId() == 2) {
                String s = redis.opsForValue().get(RedisConstants.TEST_RES_DATA + slot.getSlotTypeId());
                DidiRtb.BidResponse.Builder response = DidiRtb.BidResponse.newBuilder();
                JsonFormat.parser().merge(s, response);
                responseDTO = response.build();
            } else if (slot.getIsTest() && slot.getSlotTypeId() == 4) {
                // String s =
                // "{\"id\":\"579d87b6763e972cf012a669d8abea17\",\"bid\":{\"price\":8000,\"creativeId\":\"221822\",\"creative\":{\"imageUrl\":\"https://orangefire.didistatic.com/static/orangefire/f25e9a6e-5b25-4a9a-a9e6-6c7fd20bb8cc.jpg\",\"logoUrl\":\"https://orangefire.didistatic.com/static/orangefire/8nkc0008k5hjbgw5dhsssju4.jpg\",\"landingUrl\":\"https://orangefire.didistatic.com/static/orangefire/8puf5dvssdgumtb424sssssn/index.html?rp\\u003du0WK2-6xP2EZOu_QSRQaKr2j5ROYB_5krow-dxijoXuluKWtps49Ys5sMveQmp4OEy1qGz7esfQW4I1X4NsipEQiOZSYpHx1pZ4AP0F2PNBMpY2u4Nvr4IOhs-stDsuss4uQs4GKs4YfHQqegxVflA-nfbU3s4BXpNs9O0saUs1sgW1sXs1s941ssstsZv_34PItssssSyOg4E0Xs49YOw9aO0QlpN4_oH1jPqhtriOLVKAMSGeMSGe93GclFXAYVrelFjOJ3GelF9husxsusohuQrxvpf1MOH2wOHCfpYQXF0OIPNWiFNIjp0paSf19FfxHMWQsXWQs.2ZO04M\\u0026xp\\u003d__BID_REQUEST_ID__\",\"deeplinkUrl\":\"\",\"storeUrl\":\"\",\"downloadUrl\":\"\",\"content\":\"滴滴出行\",\"title\":\"滴滴出行\"},\"winUrl\":\"\",\"impressionTrackingUrl\":[\"\"],\"clickTrackingUrl\":[\"\"]}}";
                // {"id":"579d87b6763e972cf012a669d8abea17","bid":{"price":0,"creativeId":"221825","creative":{"imageUrl":"https://orangefire.didistatic.com/static/orangefire/25ef29c6-87e5-4c6c-8f53-ec3bafd86a12.jpg","logoUrl":"https://orangefire.didistatic.com/static/orangefire/8nkc0008k5hjbgw5dhsssju4.jpg","landingUrl":"https://orangefire.didistatic.com/static/orangefire/8puf5dvssdgumtb424sssssn/index.html?rp\u003du0WK2-6xP2EZOu_QSRQaKr2j5ROYB_5krow-dxijoXuluKWtps49Ys5sMveQmp4OEy1qGz7esfQW4I1X4NsipEQiOZSYpHx1pZ4AP0F2PNBMpY2u4Nvr4IOhs-stDsuss4uQs4GKs4YfHQqegxVflA-nfbU3s4BXpNs9O0saUs1sgW1sXs1s941ssstsZv_34PItssssSyOg4E0Xs49YOw9aO0QlpN4_oH1jPqhtriOLVKAMSGeMSGe93GclFXAYVrelFjOJ3GelF9husxsusohuQrxvpf1MOH2wOHCfpYQXF0OIPNWiFNIjp0paSf19FfxHMWQsXWQs.2ZO04M\u0026xp\u003d__BID_REQUEST_ID__","deeplinkUrl":"","storeUrl":"","videoUrl":"","content":"在家也能随时兼职,一天一小时轻松赚零花","title":"兼客兼职","downloadUrl":"https://adwords.oss-cn-qingdao.aliyuncs.com/app/20210923/106_1cef4ebdf878a05293c5b8b8b800dafa.apk"},"winUrl":"","impressionTrackingUrl":[""],"clickTrackingUrl":[""]}}
                String s = redis.opsForValue().get(RedisConstants.TEST_RES_DATA + slot.getSlotTypeId());
                DidiRtb.BidResponse.Builder response = DidiRtb.BidResponse.newBuilder();
                JsonFormat.parser().merge(s, response);
                responseDTO = response.build();
            } else if (slot.getIsTest() && slot.getSlotTypeId() == 1) {
                // banner
                String s =
                        "{\"id\":\"dc9cca67-596d-4e4d-851e-a3d11b856f94\",\"bid\":{\"price\":886,\"creative_id\":\"17025640\",\"creative\":{\"image_url\":\"https://orangefire.didistatic.com/static/orangefire/3102ec8b-d6a2-47d9-978f-ce1a7e2fc936.jpg\",\"logo_url\":\"https://orangefire.didistatic.com/static/orangefire/8p5ksjvssx9jnhs0nvsssyx1.jpg\",\"landing_url\":\"https://z.didi.cn/6f29Y?dsp_uuid\\u003duJ5gCMs1efKMxJQwsRnj\\u0026rp\\u003du0WK2-6yOGC0NRpaFGFoNRvyERCYEfAUrQLNjQu6pK0itwWspzhtPynv4zH8tZHheQ8QEyMqGpNBHsFwQ0EY5NQ9p0IA5HIZONB9p0O0O01X5IQj4HFtpZFt50e03stMujWsWs1sws12IW1rbod2bFljfW1-PN1_p0pMpbWt0VQtsYB9PpWtsOQtsOht0YE9p0EZOHSAOHWApYp9pzQt0N1apw99pu9XpY4lpNobs5kHViZlD-6lVr6nof5LCiAgVi2IB-xLCfeIFRyusWEiFHQAGShusxsusohuspQusphu4rp9FHWMONpMSNEMOrQXpY1iSG1MSGpjSfSZOfOvSNWMF0E_OYsZpYSjpYvHpiOvpYsAONQMO0FHpNWZpr1ASNrusMuKsXOip6cfpf6ISG1aFHpYP0OISNsXpNEXpNefpf1iPNCfSNEYOnW0PyQ0syh0ss.VKEex4\",\"deeplink_url\":\"onetravel://bike/entrance\",\"template\":\"MainImage_640x100\"},\"win_url\":\"\",\"impression_tracking_url\":[\"\"],\"click_tracking_url\":[\"\"]}}";
                DidiRtb.BidResponse.Builder response = DidiRtb.BidResponse.newBuilder();
                JsonFormat.parser().merge(s, response);
                responseDTO = response.build();
            } else if (slot.getIsTest() && slot.getSlotTypeId() == 3) {
                // 插屏
                String s =
                        "{\"id\":\"579d87b6763e972cf012a669d8abea17\",\"bid\":{\"price\":0,\"creativeId\":\"221824\",\"creative\":{\"imageUrl\":\"https://orangefire.didistatic.com/static/orangefire/25ef29c6-87e5-4c6c-8f53-ec3bafd86a12.jpg\",\"logoUrl\":\"https://orangefire.didistatic.com/static/orangefire/8nkc0008k5hjbgw5dhsssju4.jpg\",\"landingUrl\":\"https://orangefire.didistatic.com/static/orangefire/8puf5dvssdgumtb424sssssn/index.html?rp\\u003du0WK2-6xP2EZOu_QSRQaKr2j5ROYB_5krow-dxijoXuluKWtps49Ys5sMveQmp4OEy1qGz7esfQW4I1X4NsipEQiOZSYpHx1pZ4AP0F2PNBMpY2u4Nvr4IOhs-stDsuss4uQs4GKs4YfHQqegxVflA-nfbU3s4BXpNs9O0saUs1sgW1sXs1s941ssstsZv_34PItssssSyOg4E0Xs49YOw9aO0QlpN4_oH1jPqhtriOLVKAMSGeMSGe93GclFXAYVrelFjOJ3GelF9husxsusohuQrxvpf1MOH2wOHCfpYQXF0OIPNWiFNIjp0paSf19FfxHMWQsXWQs.2ZO04M\\u0026xp\\u003d__BID_REQUEST_ID__\",\"deeplinkUrl\":\"\",\"storeUrl\":\"\",\"downloadUrl\":\"\",\"content\":\"\",\"title\":\"\"},\"winUrl\":\"\",\"impressionTrackingUrl\":[\"\"],\"clickTrackingUrl\":[\"\"]}}";
                DidiRtb.BidResponse.Builder response = DidiRtb.BidResponse.newBuilder();
                JsonFormat.parser().merge(s, response);
                responseDTO = response.build();
            } else if (slot.getIsTest() && slot.getSlotTypeId() == 5) {
                // 视频
                String s =
                        "{\"id\":\"579d87b6763e972cf012a669d8abea17\",\"bid\":{\"price\":0,\"creativeId\":\"221825\",\"creative\":{\"imageUrl\":\"https://orangefire.didistatic.com/static/orangefire/25ef29c6-87e5-4c6c-8f53-ec3bafd86a12.jpg\",\"logoUrl\":\"https://orangefire.didistatic.com/static/orangefire/8nkc0008k5hjbgw5dhsssju4.jpg\",\"landingUrl\":\"https://orangefire.didistatic.com/static/orangefire/8puf5dvssdgumtb424sssssn/index.html?rp\\u003du0WK2-6xP2EZOu_QSRQaKr2j5ROYB_5krow-dxijoXuluKWtps49Ys5sMveQmp4OEy1qGz7esfQW4I1X4NsipEQiOZSYpHx1pZ4AP0F2PNBMpY2u4Nvr4IOhs-stDsuss4uQs4GKs4YfHQqegxVflA-nfbU3s4BXpNs9O0saUs1sgW1sXs1s941ssstsZv_34PItssssSyOg4E0Xs49YOw9aO0QlpN4_oH1jPqhtriOLVKAMSGeMSGe93GclFXAYVrelFjOJ3GelF9husxsusohuQrxvpf1MOH2wOHCfpYQXF0OIPNWiFNIjp0paSf19FfxHMWQsXWQs.2ZO04M\\u0026xp\\u003d__BID_REQUEST_ID__\",\"deeplinkUrl\":\"\",\"storeUrl\":\"\",\"videoUrl\":\"https://ads-marketing-vivofs.vivo.com.cn/NtBrJ9dueygDLoz8/material/cps/video/20211227/410a69b4a0f14397997517fa37a93728.mp4\",\"content\":\"在家也能随时兼职,一天一小时轻松赚零花\",\"title\":\"兼客兼职\",\"downloadUrl\":\"https://adwords.oss-cn-qingdao.aliyuncs.com/app/20210923/106_1cef4ebdf878a05293c5b8b8b800dafa.apk\"},\"winUrl\":\"\",\"impressionTrackingUrl\":[\"\"],\"clickTrackingUrl\":[\"\"]}}";
                DidiRtb.BidResponse.Builder response = DidiRtb.BidResponse.newBuilder();
                JsonFormat.parser().merge(s, response);
                responseDTO = response.build();
            } else {
                byte[] content =
                        NetUtil.protobuf(
                                slot.getDspName(),
                                slot.getBidUrl(),
                                new ByteArrayEntity(req.build().toByteArray()));
                if (content == null) {
                    log.info("didi null");
                    return adxBidResponses;
                }
                responseDTO = DidiRtb.BidResponse.parseFrom(content);
            }
            if (CollectionUtil.isNotEmpty(responseDTO.getBid().getImpressionTrackingUrlList())) {
                if (bidRequest.isFlagLog()) {
                    log.info(
                            "didi,slot:{},bu:{} content:{}",
                            slot.getDspSlotCode(),
                            req.getApp().getBundle(),
                            StringUtil.pdJsonPrint(responseDTO));
                }
                adxBidResponses.add(
                        didiParamAdapter.getResponse(requestDTO, responseDTO.getBid(), bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[didi：{}] 花费时间(单位：毫秒)：{}", slot.getDspId(), endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行 [didi：{}] 异常 message:{}", slot.getDspId(), e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 价格加密采用 google 定义的加密机制 ：
     * https://developers.google.com/ad-exchange/rtb/response-guide/decrypt/price#encryptionscheme
     * 加密方式 使用基于SHA-1 HMAC算法的加密解密示例如下: 加密阶段伪代码: pad = hmac(e_key, iv) // 取前 8 个字节 enc_price = pad
     * <xor> price signature = hmac(i_key, price || iv) // 取前 4 个字节 final_message =
     * WebSafeBase64Encode( iv || enc_price || signature )
     *
     * <p>字符与表达式解释 iv: 初始化矢量(16 个字节) e_key: 加密密钥(32 个字节) i_key: 完整性密钥(32 个字节) price: 价格 (8
     * 个字节)(long_to_bytes,才能保证8字节) hmac(k, d): 数据 d 的 SHA-1 HMAC，使用密钥 k a || b: 字符串 a 和字符串 b 并列
     *
     * @param bidResponse BidResponse
     * @param slot        Slot
     * @return 字符串
     */
    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        try {
            ByteBuffer encBytes = ByteBuffer.wrap(new byte[28]);
            byte[] iv = initIv(bidResponse.getId());

            Mac encryptionHmac = createMac();
            encryptionHmac.init(BidConfigure.didiEKey);
            encryptionHmac.update(iv);
            byte[] pad = Arrays.copyOf(encryptionHmac.doFinal(), 8);

            ByteBuffer buffer = ByteBuffer.allocate(Long.BYTES);
            byte[] priceBytes =
                    buffer.putLong(Long.parseLong(bidResponse.getWinPrice().toString())).array();

            byte[] encPrice = new byte[pad.length];
            for (int i = 0; i < pad.length; i++) {
                encPrice[i] = (byte) (priceBytes[i] ^ pad[i]);
            }

            Mac integrityHmac = createMac();
            integrityHmac.init(BidConfigure.didiIKey);
            integrityHmac.update(priceBytes);
            integrityHmac.update(iv);
            byte[] signature = Arrays.copyOf(integrityHmac.doFinal(), 4);

            encBytes.put(Arrays.copyOf(iv, 16));
            encBytes.put(encPrice);
            encBytes.put(signature);
            return Base64.getUrlEncoder().withoutPadding().encodeToString(encBytes.array());
        } catch (InvalidKeyException e) {
            e.printStackTrace();
        }
        return null;
    }

    private byte[] initIv(String iv) {
        byte[] data = null;
        if (iv != null) {
            int length = 16;
            byte[] bytes = iv.getBytes(StandardCharsets.UTF_8);
            if (bytes.length < INITV_SIZE) {
                length = bytes.length;
            }
            System.arraycopy(bytes, 0, data = new byte[INITV_SIZE], 0, length);
        }
        return data;
    }

    private Mac createMac() {
        try {
            return Mac.getInstance("HmacSHA1");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        DidiRtb.BidRequest.Builder dspReq = DidiRtb.BidRequest.newBuilder();
        try {
            JsonFormat.parser().merge(req.getJson(), dspReq);
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
        }

        byte[] content =
                NetUtil.protobuf(
                        req.getUserDsp().getDspName(),
                        req.getUserDsp().getBidUrl(),
                        new ByteArrayEntity(dspReq.build().toByteArray()));
        if (content == null) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        DidiRtb.BidResponse res = DidiRtb.BidResponse.parseFrom(content);
        String print = JsonFormat.printer().preservingProtoFieldNames().print(res);
        return JSONObject.parseObject(StringUtil.pdJsonPrint(print));

    }
}
