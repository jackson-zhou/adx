package com.dezhong.adx.rtb.controller.fanwei;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.fanwei.req.FanWeiReq;
import com.dezhong.adx.rtb.controller.fanwei.res.FanWeiRes;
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
 * 普星
 * @author Szl
 * @date 2022/7/28 14:09
 */
@RestController
@RequestMapping("/fanwei")
public class FanWeiController extends BaseBidController {
    @Resource
    private ChannelMapIndex channelMapIndex;

    @PostMapping(value = "bid")
    public FanWeiRes handleBidRequest(@RequestBody FanWeiReq req, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;

        FanWeiRes res = new FanWeiRes();
        try {
            if (flagLog) {
                log.info("fanwei slotId:{}, req:{}",channelMapIndex.get(req.getImp().getSlot_id()), JSON.toJSONString(req));
            }
            BidRequest bidRequest = FanWeiAdapter.getBidRequest(req, channelMapIndex.getAll());
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            BidResponse bidResponse = biddingService.bidding(bidRequest);
            if (ObjectUtil.isEmpty(bidResponse)){
                response.setStatus(200);
                res.setCode(100);
                res.setRid(req.getId());
                res.setError_message("请求成功，无素材填充！");
                return res;
            }
            res.setCode(0);
            res.setRid(req.getId());
            res.setBid(FanWeiAdapter.getBidRes(bidRequest, bidResponse, req, res));

            log.info("fanwei,slot:{},slotCode:{},res:{},", bidRequest.getImp().get(0).getTagid(), bidResponse.getSlot().getDspSlotCode(), JSON.toJSONString(res));
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 fanwei slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            return res;
        } catch (Exception e) {
            elog.error("fanwei bid error:{}", e.getMessage(), e);
            response.setStatus(500);
            res.setCode(200);
            res.setRid(req.getId());
            res.setError_message("服务器异常！");
            return res;
        }
    }
}
