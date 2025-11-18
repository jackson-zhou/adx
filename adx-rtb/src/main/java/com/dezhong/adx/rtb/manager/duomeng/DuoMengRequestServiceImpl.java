package com.dezhong.adx.rtb.manager.duomeng;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.duomeng.protobuf.DuoMengRtb;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import com.google.protobuf.InvalidProtocolBufferException;
import org.apache.http.entity.ByteArrayEntity;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * @author Szl
 * @date 2022/3/4 16:04
 */
@Component
public class DuoMengRequestServiceImpl extends RequestService {
    @Resource
    private DuoMengParamAdapter duoMengParamAdapter;

    public static void main(String[] args) throws InvalidProtocolBufferException, UnsupportedEncodingException {
//        byte[] cipherTextBytes = encrypt(, pwdHandler(password));
//        System.out.println(Base64Utils.encodeToUrlSafeString(Base64Utils.encodeUrlSafe(Objects.requireNonNull().getBytes(StandardCharsets.UTF_8))));
//        System.out.println(AesUtil.encryptBase64("0.56", "0123456789abcdef"));
//        AesUtil.encryptBase64("0.56", "0123456789abcdef", null, "AES/CBC/PKCS5Padding");


//        System.out.println(URLEncoder.encode(Ob
//        jects.requireNonNull(AesUtil.encodeBase64("1001", "123456789abcdefg")), "utf-8"));

//        String reqjson = "{  \"req_id\": \"20211230-214254_sdzd_176-5238-qOu8-765\",  \"req_tms\": \"1646987562175\",  \"imp\": [{    \"id\": \"20211230-214254_sdzd_176-5238-qOu8-765\",    \"template_id\": [\"10007\"],    \"bid_floor\": 30,    \"adslot_id\": \"10005\"  }],  \"device\": {    \"ip\": \"223.104.67.41\",    \"user_agent\": \"Mozilla/5.0(Linux;Android10;YOK-AN10Build/HONORYOR-AN00;wv)AppleWebKit/537.36(KHTML,likeGecko)Version/4.0Chrome/88.0.4324.93MobileSafari/537.36\",    \"oaid\": \"123321123321\",    \"android_id\": \"d3a5262ecd44548f\",    \"brand\": \"HONOR\",    \"model\": \"YOK-AN10\",    \"os\": 1,    \"osv\": \"10\",    \"network\": 1,    \"width\": 1236,    \"height\": 2562,    \"orientation\": 1,    \"geo\": {    }  },  \"app\": {    \"package_name\": \"com.intsig.camscanner\",    \"app_name\": \"扫描全能王\"  },   \"is_deeplink\": true}";
//        ZuiYouRtb.VulcanRequest.Builder builder = ZuiYouRtb.VulcanRequest.newBuilder();
//        SspAd.RTBAdsRequest.Builder builder = SspAd.RTBAdsRequest.newBuilder();
//        ZuiYouRtb.VulcanRequest.User.InstallApp
//        JsonFormat.parser().merge(reqjson, builder);
//        byte[] content = NetUtil.rewriteProtobuf("白泽", "http://baizead.com/ad/v2", new ByteArrayEntity(builder.build().toByteArray()), "application/x-protobuf;charset=UTF-8", "Token","f8de3cd8d7ff493f85cdf704e73c50f0");

//        System.out.println(charsetontent);

//        SspAd.RTBAdsResponse res = SspAd.RTBAdsResponse.parseFrom(content);
//
//        System.out.println(JsonFormat.printer().preservingProtoFieldNames().print(builder));

        System.out.println(AesUtil.encodeBase64("1001", "123456789abcdefg"));
    }

    @Override
    @SentinelResource("DuoMengRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {

        try {
            long startTime = System.currentTimeMillis();
            List<BidResponse> adxBidResponses = new ArrayList<>();
            BasicBidRequest requestDTO = duoMengParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return adxBidResponses;
            }
            DuoMengRtb.RTBAdsRequest.Builder req = (DuoMengRtb.RTBAdsRequest.Builder) requestDTO.getPdFormat();
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("duomeng slotId:{} req:{}", slot.getSlotId(), StringUtil.pdJsonPrint(req));
            }
            byte[] content = NetUtil.rewriteProtobuf(slot.getDspName(), slot.getBidUrl(), new ByteArrayEntity(req.build().toByteArray()), "application/x-protobuf;charset=UTF-8", "Token","f8de3cd8d7ff493f85cdf704e73c50f0");
            if (content == null) {
                return adxBidResponses;
            }

            DuoMengRtb.RTBAdsResponse responseDTO = DuoMengRtb.RTBAdsResponse.parseFrom(content);
            if (flagLog){
                log.info("duomeng slotId:{},code:{},content:{}", slot.getSlotId(), slot.getDspSlotCode(), StringUtil.pdJsonPrint(responseDTO).replaceAll("(\\r\\n|\\n|\\\\n|\\s)", ""));
            }
            if (ObjectUtil.isNotEmpty(responseDTO) && "SUCCESS".equals(responseDTO.getMessage()) && CollectionUtil.isNotEmpty(responseDTO.getInfoList()) &&
                    CollectionUtil.isNotEmpty(responseDTO.getInfo(0).getSeatList()) && CollectionUtil.isNotEmpty(responseDTO.getInfo(0).getSeat(0).getAdList())
                    && ObjectUtil.isNotEmpty(responseDTO.getInfo(0).getSeat(0).getAd(0))) {
                adxBidResponses.add(duoMengParamAdapter.getResponse(requestDTO, responseDTO, bidRequest, slot));
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[duomeng：{}] 花费时间(单位：毫秒)：{}", slot.getDspId(), endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行 [duomeng：{}] 异常 message:{}", slot.getDspId(), e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        try {
            return URLEncoder.encode(Objects.requireNonNull(AesUtil.encodeBase64(bidResponse.getWinPrice().toString(), slot.getEkey())), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

//    @Override
//    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
//        SspAd.RTBAdsRequest.Builder dspReq = SspAd.RTBAdsRequest.newBuilder();
//        try {
//            JsonFormat.parser().merge(req.getJson(), dspReq);
//        } catch (Exception e) {
//            elog.error("JSON解析错误:{}", e.getMessage(), e);
//            String errorInfo = StringUtil.getErrorInfo(e);
//            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
//        }
//        byte[] content = NetUtil.rewriteProtobuf(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), new ByteArrayEntity(dspReq.build().toByteArray()), "application/x-protobuf;charset=UTF-8", "Token","f8de3cd8d7ff493f85cdf704e73c50f0");
//        if (content == null) {
//            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
//        }
//        SspAd.RTBAdsResponse res = SspAd.RTBAdsResponse.parseFrom(content);
//        String print = JsonFormat.printer().preservingProtoFieldNames().print(res);
//        return JSONObject.parseObject(StringUtil.pdJsonPrint(print));
//    }
}
