package com.dezhong.adx.rtb.manager.tuia;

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
import com.dezhong.adx.rtb.manager.tuia.req.TuiAReq;
import com.dezhong.adx.rtb.manager.tuia.res.TuiARes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * 推啊预算对接
 * @author by wenfang.shen on 2022/10/13
 */
@Component
public class TuiARequestServiceImpl extends RequestService {

    @Resource
    private TuiAAdapter tuiAAdapter;


    @Override
    @SentinelResource("TuiARequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            StopWatch stopWatch = new StopWatch();
            stopWatch.start();
            TuiAReq requestDTO = tuiAAdapter.getRequest(bidRequest, slot);
            if (Objects.isNull(requestDTO)) {
                return Lists.newArrayList();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("tuia slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("tuia,slot:{},res:{}", slot.getDspSlotCode(), content);
            }

            List<BidResponse> adxBidResponses = new ArrayList<>();
            TuiARes reponseDTO = JSON.parseObject(content, TuiARes.class);
            if (Objects.nonNull(reponseDTO)) {
                adxBidResponses.add(tuiAAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            stopWatch.stop();
            long totalTimeMillis = stopWatch.getTotalTimeMillis();
            if (totalTimeMillis > 300) {
                log.info("执行[tuia] 花费时间(单位：毫秒)：{}", totalTimeMillis);
            }
            return adxBidResponses;
        } catch (Exception e) {
            log.error("执行[tuia] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    // SSP 会通过宏替换的方式在你的广告应答中的曝光检测%%PRICE%%宏替换成加密后的成交价格。
    // 曝光检测实例: http://www.dsp.com/a?price=%%PRICE%% 。
    // RTB 竞拍的成交价解密算法:
    // %%PRICE%%中宏替换后的成交价鉴于私密性，采用 aes 256 位 ECB 模式，填充方式 PKCS5，之后再进行 URL 安全 BASE64 编码后替换的。线上密钥请 联系相关技术人员获得。
    // 例:key:”1234123412341234123412341234abcd”,加密前:”1000”,加密后:“I_4tmKEIbSBsfONPi6dfGQ”
//    @Override
//    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
//        return AesUtil.encryptHex(bidResponse.getWinPrice() + "", slot.getEkey());
//    }


    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        TuiAReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), TuiAReq.class);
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
