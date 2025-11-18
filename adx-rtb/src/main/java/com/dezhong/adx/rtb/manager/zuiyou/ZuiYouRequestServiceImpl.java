package com.dezhong.adx.rtb.manager.zuiyou;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.zuiyou.protobuf.ZuiYouRtb;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.DoubleClickCrypto;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import com.google.protobuf.util.JsonFormat;
import org.apache.http.entity.ByteArrayEntity;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.List;


/**
 * @author by szl on 2021/05/26.
 */
@Component
public class ZuiYouRequestServiceImpl extends RequestService {
    @Resource
    private ZuiYouParamAdapter zuiYouParamAdapter;
    public static DoubleClickCrypto.Price clickCrypto = null;

    static {
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(BidConfigure.dspZuiYouEKey, BidConfigure.dspZuiYouIKey);
            clickCrypto = new DoubleClickCrypto.Price(keys);
        } catch (InvalidKeyException e) {
            e.printStackTrace();
        }
    }

//    public static void main(String[] args) throws InvalidProtocolBufferException {
//        String reqjson = "{ \"apiVersion\": \"1.0\", \"requestId\": \"20211230-214254_sdzd_176-5238-qOu8-765\", \"timeout\": 500, \"app\": { \"appid\": \"test_app\", \"name\": \"扫描全能王\", \"packageName\": \"com.intsig.camscanner\", \"version\": \"6.7.0.2112160000\" }, \"device\": { \"ua\": \"Mozilla/5.0 (Linux; Android 10; YOK-AN10 Build/HONORYOR-AN00; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/88.0.4324.93 Mobile Safari/537.36\", \"ip\": \"223.104.67.41\", \"make\": \"HONOR\", \"model\": \"YOK-AN10\", \"deviceType\": 1, \"osType\": 1, \"osVersion\": \"10\", \"androidId\": \"d3a5262ecd44548f\", \"geo\": { }, \"screenWidth\": 1236, \"screenHeight\": 2562 }, \"adslot\": { \"adTypes\": 1, \"materialTypes\": [0], \"interactionTypes\": [0, 1, 2, 3], \"price\": 1040, \"size\": [{ \"width\": 960, \"height\": 640 }], \"tagId\": \" test_tag_id_back\" } }";
//        ZuiYouRtb.VulcanRequest.Builder builder = ZuiYouRtb.VulcanRequest.newBuilder();
////        ZuiYouRtb.VulcanRequest.User.InstallApp
//        JsonFormat.parser().merge(reqjson, builder);
//        byte[] content = NetUtil.protobuf("http://ad-vulcan.izuiyou.com/vulcan/ad_fetch", new ByteArrayEntity(builder.build().toByteArray()));
//        ZuiYouRtb.VulcanResponse res = ZuiYouRtb.VulcanResponse.parseFrom(content);
////        JsonFormat.parser().merge(new String(content), responseDTO);
//        System.out.println(JsonFormat.printer().preservingProtoFieldNames().print(res));
//    }


    @Override
    @SentinelResource("ZuiYouRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            List<BidResponse> adxBidResponses = new ArrayList<>();
            BasicBidRequest requestDTO = zuiYouParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return adxBidResponses;
            }

            ZuiYouRtb.VulcanRequest.Builder req = (ZuiYouRtb.VulcanRequest.Builder) requestDTO.getPdFormat();
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("zuiyou slotId:{} req:{}", slot.getSlotId(), StringUtil.pdJsonPrint(req));
            }
            byte[] content = NetUtil.protobuf(slot.getDspName(), slot.getBidUrl(), new ByteArrayEntity(req.build().toByteArray()));
            if (content == null) {
                return adxBidResponses;
            }
            ZuiYouRtb.VulcanResponse responseDTO = ZuiYouRtb.VulcanResponse.parseFrom(content);
            if (CollectionUtil.isNotEmpty(responseDTO.getAdsList())) {
                if (flagLog) {
                    log.info("zuiyou,slot:{},bu:{} content:{}", slot.getDspSlotCode(), req.getApp().getPackageName(), StringUtil.pdJsonPrint(responseDTO));
                }
                adxBidResponses.add(zuiYouParamAdapter.getResponse(requestDTO, responseDTO, bidRequest, slot));
            } else if (flagLog) {
                log.info("zuiyou,slot:{},content:{}", slot.getDspSlotCode(), StringUtil.pdJsonPrint(responseDTO));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[zuiyou：{}] 花费时间(单位：毫秒)：{}", slot.getDspId(), endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行 [zuiyou：{}] 异常 message:{}", slot.getDspId(), e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        String seed = "11111111111111ff9f8852576d051991";
        return clickCrypto.encodePriceMicros(bidResponse.getWinPrice(), seed.getBytes(StandardCharsets.UTF_8));
    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
        ZuiYouRtb.VulcanRequest.Builder dspReq = ZuiYouRtb.VulcanRequest.newBuilder();
        try {
            JsonFormat.parser().merge(req.getJson(), dspReq);
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息", errorInfo)));
        }
        byte[] content = NetUtil.protobuf(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), new ByteArrayEntity(dspReq.build().toByteArray()));
        if (content == null) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        ZuiYouRtb.VulcanResponse res = ZuiYouRtb.VulcanResponse.parseFrom(content);
        String print = JsonFormat.printer().preservingProtoFieldNames().print(res);
        return JSONObject.parseObject(StringUtil.pdJsonPrint(print));

    }
}
