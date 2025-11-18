package com.dezhong.adx.rtb.controller.sanliuling;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.sanliuling.req.SanLiuLingReq;
import com.dezhong.adx.rtb.controller.sanliuling.res.SanLiuLingRes;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 360
 * @author Szl
 * @date 2022/7/28 14:09
 */
@RestController
@RequestMapping("/sanliuling")
public class SanLiuLingController extends BaseBidController {
    @Resource
    private ChannelMapIndex channelMapIndex;

    @PostMapping(value = "bid")
    public SanLiuLingRes handleBidRequest(@RequestBody SanLiuLingReq req, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;

        SanLiuLingRes res = new SanLiuLingRes();
        try {
            BidRequest bidRequest = SanLiuLingBidAdapter.getBidRequest(req, channelMapIndex.getAll());
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            BidResponse bidResponse = biddingService.bidding(bidRequest);
            if (flagLog) {
                log.info("sanliuling slotId:{}, req:{}",channelMapIndex.get(req.getRequestId().substring(0, 12)), JSON.toJSONString(req));
            }
            if (ObjectUtil.isEmpty(bidResponse)){
                response.setStatus(200);
                res.setCode(200411);
                res.setMsg("请求成功，无广告填充。");
                return res;
            }
            res.setCode(0);
            res.setMsg("请求成功，填充素材。");
            res.setData(SanLiuLingBidAdapter.getBidRes(bidRequest, bidResponse, req, res));

            log.info("sanliuling,slot:{},slotCode:{},res:{},", bidRequest.getImp().get(0).getTagid(), bidResponse.getSlot().getDspSlotCode(), JSON.toJSONString(res));
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 sanliuling slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            return res;
        } catch (Exception e) {
            elog.error("sanliuling bid error:{}", e.getMessage(), e);
            response.setStatus(500);
            res.setCode(900211);
            res.setMsg("系统错误，请联系管理员。");
            return res;
        }
    }
}
