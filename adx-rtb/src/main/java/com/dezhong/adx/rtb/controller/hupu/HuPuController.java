package com.dezhong.adx.rtb.controller.hupu;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.hupu.req.HuPuBidReq;
import com.dezhong.adx.rtb.controller.hupu.res.HuPuBidRes;
import com.dezhong.adx.rtb.controller.hupu.res.bean.HuPuBidBeanRes;
import com.dezhong.adx.rtb.controller.hupu.res.bean.HuPuSeatbidBeanRes;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 虎扑
 *
 * @author by cjf on 2020/03/23.
 */
@RestController
@RequestMapping("/hupu")
public class HuPuController extends BaseBidController {

    @PostMapping(value = "bid")
    public HuPuBidRes handleBidRequest(@RequestBody HuPuBidReq req, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;
        if (flagLog) {
            log.info("hupu req:{}", JSON.toJSONString(req));
        }
        HuPuBidRes res = new HuPuBidRes();
        res.setId(req.getId());
        res.setBidid(getBidId());
        try {
            BidRequest bidRequest = HuPuBidAdapter.getBidRequest(req);
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            BidResponse bidResponse = biddingService.bidding(bidRequest);
            List<HuPuBidBeanRes> bidResBeans = new ArrayList<>();
            if (bidResponse != null) {
                bidResBeans.add(HuPuBidAdapter.getBidRes(bidRequest, bidResponse));
                res.setSeatbid(Collections.singletonList(HuPuSeatbidBeanRes.builder().bid(bidResBeans).build()));
            }
            log.info("hupu slot:{},res:{}", bidRequest.getImp().get(0).getTagid(), JSON.toJSONString(res));
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            return res;
        } catch (Exception e) {
            elog.error("hupu bid error:{}", e.getMessage(), e);
            response.setStatus(500);
            return res;
        }
    }

}
