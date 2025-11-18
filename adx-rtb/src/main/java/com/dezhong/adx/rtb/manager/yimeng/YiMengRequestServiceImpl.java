package com.dezhong.adx.rtb.manager.yimeng;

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
import com.dezhong.adx.rtb.manager.yimeng.protobuf.YiMengRtb;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import com.google.protobuf.util.JsonFormat;
import org.apache.http.entity.ByteArrayEntity;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.*;


/**
 * @author by szl on 2021/05/26.
 */
@Component
public class YiMengRequestServiceImpl extends RequestService {
    @Resource
    private YiMengParamAdapter yiMengParamAdapter;


    @Override
    @SentinelResource("YiMengRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {

            long startTime = System.currentTimeMillis();
            List<BidResponse> adxBidResponses = new ArrayList<>();
            BasicBidRequest requestDTO = yiMengParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return adxBidResponses;
            }
            YiMengRtb.BidRequest.Builder req = (YiMengRtb.BidRequest.Builder) requestDTO.getPdFormat();
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("yimeng slotId:{} req:{}", slot.getSlotId(), StringUtil.pdJsonPrint(req));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/octet-stream");
            byte[] content = NetUtil.protobuf(slot.getDspName(), slot.getBidUrl(), new ByteArrayEntity(req.build().toByteArray()), header);
            if (content == null) {
                return adxBidResponses;
            }
            YiMengRtb.BidResponse responseDTO = YiMengRtb.BidResponse.parseFrom(content);
            if (flagLog) {
                log.info("yimeng,ChannelId:{}, DspSlot:{}, content:{}", slot.getSlotId(), slot.getDspSlotCode(), StringUtil.pdJsonPrint(responseDTO));
            }
            if (ObjectUtil.isNotEmpty(responseDTO) && ObjectUtil.isNotEmpty(responseDTO.getAd()) &&
                    ObjectUtil.isNotEmpty(responseDTO.getAd().getNative()) && CollectionUtil.isNotEmpty(responseDTO.getAd().getNative().getImpressionTrackersList())) {
                adxBidResponses.add(yiMengParamAdapter.getResponse(requestDTO, responseDTO, bidRequest, slot));
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[yimeng：{}] 花费时间(单位：毫秒)：{}", slot.getDspId(), endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行 [yimeng：{}] 异常 message:{}", slot.getDspId(), e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return Base64.getEncoder().encodeToString(AesUtil.encrypt(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString().getBytes(StandardCharsets.UTF_8) : "0".getBytes(StandardCharsets.UTF_8)
                , "VSGH44S3LDySAqaG".getBytes(StandardCharsets.UTF_8), "i4xWupz4MHvDjQhL".getBytes(StandardCharsets.UTF_8), "AES/CBC/PKCS5Padding"));
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        YiMengRtb.BidRequest.Builder dspReq = YiMengRtb.BidRequest.newBuilder();
        try {
            JsonFormat.parser().merge(req.getJson(), dspReq);
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息", errorInfo)));
        }


        byte[] content = NetUtil.protobuf(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), new ByteArrayEntity(dspReq.build().toByteArray()));
        if (content == null) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        YiMengRtb.BidResponse res = YiMengRtb.BidResponse.parseFrom(content);
        String print = JsonFormat.printer().preservingProtoFieldNames().print(res);
        return JSONObject.parseObject(StringUtil.pdJsonPrint(print));
    }
}
