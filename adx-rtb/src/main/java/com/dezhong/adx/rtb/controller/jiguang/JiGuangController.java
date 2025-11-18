
package com.dezhong.adx.rtb.controller.jiguang;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.jiguang.protobuf.JiGuangRtb;
import com.dezhong.adx.rtb.util.StringUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 海川
 *
 * @author by szl on 2022/06/08.
 */
@Controller
@RequestMapping("/jiguang")
public class JiGuangController extends BaseBidController {

    @PostMapping(value = "/bid", consumes = "application/octet-stream;charset=UTF-8")
    public void handleBidRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        JiGuangRtb.BidRequest jiGuangBidRequest = JiGuangRtb.BidRequest.parseFrom(request.getInputStream());
        long startTime = System.currentTimeMillis();
//        boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;
        boolean flagLog = true;
        if (flagLog) {
            log.info("jiguang req:{}", StringUtil.pdJsonPrint(jiGuangBidRequest));
        }

        try {
            BidRequest bidRequest = JiGuangBidAdapter.getBidRequest(jiGuangBidRequest);
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            bidRequest.setTest(1);
            System.out.println(StringUtil.pdJsonPrint(jiGuangBidRequest));
            BidResponse bidResponse = biddingService.bidding(bidRequest);
            if (bidResponse == null) {
                JiGuangRtb.BidResponse res = JiGuangRtb.BidResponse.newBuilder().setNbr(1).setReqId(jiGuangBidRequest.getReqId()).build();
                res.writeTo(response.getOutputStream());
                return;
            }
            JiGuangRtb.BidResponse res = JiGuangBidAdapter.getBidRes(jiGuangBidRequest, bidRequest, bidResponse);
            if (flagLog) {
                log.info("jiguang slot:{},res:{}", bidRequest.getImp().get(0).getTagid(), JSON.toJSONString(res));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            res.writeTo(response.getOutputStream());
        } catch (Exception e) {
            elog.error("jiguang bid error:{}", e.getMessage(), e);
            JiGuangRtb.BidResponse res = JiGuangRtb.BidResponse.newBuilder().setNbr(5).setReqId(jiGuangBidRequest.getReqId()).build();
            res.writeTo(response.getOutputStream());
        }
    }

}
