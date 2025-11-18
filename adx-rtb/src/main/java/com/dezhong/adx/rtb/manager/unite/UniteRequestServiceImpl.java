package com.dezhong.adx.rtb.manager.unite;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.unite.req.UniteBidReq;
import com.dezhong.adx.rtb.manager.unite.res.UniteBidRes;
import com.dezhong.adx.rtb.manager.unite.res.bean.UniteBidResBean;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.*;


/**
 * 对接 DSP 统一服务接口
 *
 * @author by cjf on 2021/4/5.
 */
@Component
public class UniteRequestServiceImpl extends RequestService {
    @Resource
    private UniteParamAdapter uniteParamAdapter;
    @Resource
    private StringRedisTemplate redis;

    @Override
    @SentinelResource("UniteRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        List<BidResponse> result = new ArrayList<>();
        try {
            long startTime = System.currentTimeMillis();
            UniteBidReq request = uniteParamAdapter.getRequest(bidRequest, slot);
            if (request == null) {
                return result;
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("Unite slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(request));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), request, header);
            if (flagLog) {
                log.info("Unite slotId:{} ,Code:{} ,res:{}", slot.getSlotId(), slot.getDspSlotCode(), content);
            }
            UniteBidRes responseDTO = JSON.parseObject(content, UniteBidRes.class);
            if (responseDTO != null && CollectionUtil.isNotEmpty(responseDTO.getSeatbid())) {
                for (UniteBidResBean ad : responseDTO.getSeatbid().get(0).getBid()) {
                    result.add(uniteParamAdapter.getResponse(request, ad, bidRequest, slot));
                }
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[unite] 花费时间(单位：毫秒)：" + endTime);
            }
            return result;
        } catch (Exception e) {
            elog.error("执行[unite] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return AesUtil.encryptHex(bidResponse.getWinPrice() + "", slot.getEkey());
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
        UniteBidReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), UniteBidReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息", errorInfo)));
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
