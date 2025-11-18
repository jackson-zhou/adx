package com.dezhong.adx.rtb.controller.baidu;


import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.baidu.protobuf.BaiDuRtb;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;

@Controller
@RequestMapping("/baidu")
public class BaiDuController extends BaseBidController {
    @Resource
    private ChannelMapIndex channelMapIndex;

    @Resource
    private BaiDuAdapter baiDuAdapter;
    @PostMapping(value = "bid", consumes = "application/octet-stream")
    public void handleBidRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        BaiDuRtb.BidRequest rtbRequest = BaiDuRtb.BidRequest.parseFrom(request.getInputStream());
        long startTime = System.currentTimeMillis();
        try {
            boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;
            if (flagLog) {
                log.info("baidu req:{}", StringUtil.pdJsonPrint(rtbRequest));
            }
            BidRequest bidRequest = baiDuAdapter.getBidRequest(rtbRequest, channelMapIndex);

            if (CollectionUtil.isEmpty(bidRequest.getImp()) || ObjectUtil.isEmpty(bidRequest.getImp().get(0)) || ObjectUtil.isEmpty(bidRequest.getImp().get(0).getTagid())) {
                response.setStatus(204);
                return;
            }
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            bidRequest.setTest(1);
            BidResponse bidding = biddingService.bidding(bidRequest);

            if (bidding == null) {
                response.setStatus(204);
                return;
            }

            BaiDuRtb.BidResponse res = baiDuAdapter.getRtbResponse(bidding, bidRequest, rtbRequest);
            if (flagLog) {
                log.info("baidu slot:{},res:{}", bidding.getSlot().getSlotId(), StringUtil.pdJsonPrint(res));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            res.writeTo(response.getOutputStream());
        } catch (Exception e) {
            elog.error("baidu bid error:{}", e.getMessage(), e);
            response.setStatus(500);
        }
    }

}
