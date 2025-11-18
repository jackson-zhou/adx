package com.dezhong.adx.rtb.controller.meitumax;


import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.meitumax.protobuf.MeiTuMaxRtb;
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
@RequestMapping("/meitumax")
public class MeiTuMaxController extends BaseBidController {
    @Resource
    private ChannelMapIndex channelMapIndex;

    @Resource
    private MeiTuMaxAdapter meiTuMaxAdapter;


    @PostMapping(value = "bid", consumes = "application/x-protobuf;charset=UTF-8")
    public void handleBidRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        MeiTuMaxRtb.BidRequest rtbRequest = MeiTuMaxRtb.BidRequest.parseFrom(request.getInputStream());

        long startTime = System.currentTimeMillis();
        try {
            boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;
            log.info("meitumax_channel req:{}", StringUtil.pdJsonPrint(rtbRequest));
            if (flagLog) {

            }

            BidRequest bidRequest = meiTuMaxAdapter.getBidRequest(rtbRequest, channelMapIndex);
            bidRequest.setTest(1);
            if (CollectionUtil.isEmpty(bidRequest.getImp()) || ObjectUtil.isEmpty(bidRequest.getImp().get(0)) || ObjectUtil.isEmpty(bidRequest.getImp().get(0).getTagid())) {
                log.info("meitumax_channel imp为空，或者tagid没适配到。");
                MeiTuMaxRtb.BidResponse res = MeiTuMaxRtb.BidResponse.newBuilder()
                        .setId(rtbRequest.getId())
                        .setNbr(MeiTuMaxRtb.NoBidReason.INVALID_REQUEST)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            log.info("meitumax_channel slotId:{} bidRequest:{}", bidRequest.getImp().get(0).getTagid(), JSON.toJSONString(bidRequest));
            if (flagLog) {

            }

            BidResponse bidding = biddingService.bidding(bidRequest);

            if (bidding == null || meiTuMaxAdapter.getCreative(bidding, bidRequest)) {
                log.info("meitumax_channel 广告无填充。");
                if (flagLog) {

                }

                MeiTuMaxRtb.BidResponse res = MeiTuMaxRtb.BidResponse.newBuilder()
                        .setId(rtbRequest.getId())
                        .setNbr(MeiTuMaxRtb.NoBidReason.INVALID_REQUEST)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }

            if (CollectionUtil.isEmpty(rtbRequest.getImpList()) && ObjectUtil.isEmpty(rtbRequest.getImp(0))) {
                log.info("meitumax_channel 美图的 imp为空，或者tagid没适配到。");
                MeiTuMaxRtb.BidResponse res = MeiTuMaxRtb.BidResponse.newBuilder()
                        .setId(rtbRequest.getId())
                        .setNbr(MeiTuMaxRtb.NoBidReason.INVALID_REQUEST)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }

            MeiTuMaxRtb.BidResponse res = meiTuMaxAdapter.getRtbResponse(bidding, bidRequest, rtbRequest);
            log.info("meitumax_channel slot:{},res:{}", bidding.getSlot().getSlotId(), StringUtil.pdJsonPrint(res));
            if (flagLog) {

            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            res.writeTo(response.getOutputStream());
        } catch (Exception e) {
            elog.error("meitumax_channel bid error:{}", e.getMessage(), e);
            MeiTuMaxRtb.BidResponse res = MeiTuMaxRtb.BidResponse.newBuilder()
                    .setId(rtbRequest.getId())
                    .setNbr(MeiTuMaxRtb.NoBidReason.TECHNICAL_ERROR)
                    .build();
            res.writeTo(response.getOutputStream());
        }
    }
}
