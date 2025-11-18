package com.dezhong.adx.rtb.manager.jugao;

import cn.hutool.core.collection.CollectionUtil;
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
import com.dezhong.adx.rtb.manager.jugao.req.JuGaoReq;
import com.dezhong.adx.rtb.manager.jugao.res.JuGaoRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * 聚告
 * @author by cjf on 2021/03/17.
 */
@Component
public class JuGaoRequestServiceImpl extends RequestService {
    @Resource
    private JuGaoParamAdapter juGaoParamAdapter;

    @Override
    @SentinelResource("JuGaoRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            JuGaoReq requestDTO = juGaoParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("jugao slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
                log.info("jugao get slotId:{} req:{}", slot.getSlotId(), NetUtil.jsonToGet(JSON.toJSONString(requestDTO), slot.getBidUrl()));
            }
            String requestStr = JSON.toJSONString(requestDTO);
            String content = NetUtil.httpGet(slot.getDspName(), slot.getBidUrl(), JSON.parseObject(requestStr));
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            }else if (flagLog){
                log.info("jugao,slot:{},rep:{}",slot.getDspSlotCode(),content);
            }

            List<BidResponse> adxBidResponses = new ArrayList<>();
            JuGaoRes reponseDTO = JSON.parseObject(content, JuGaoRes.class);
            if (reponseDTO.getReturncode() == 200 && CollectionUtil.isNotEmpty(reponseDTO.getAds())) {
                adxBidResponses.add(juGaoParamAdapter.getResponse(requestDTO, reponseDTO.getAds().get(0), bidRequest, slot));
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[jugao] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[jugao] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0";
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
        JuGaoReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), JuGaoReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
             elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
      }
        String requestStr = JSON.toJSONString(requestDTO);
        String content = NetUtil.httpGet(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), JSON.parseObject(requestStr));
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);

    }
}
