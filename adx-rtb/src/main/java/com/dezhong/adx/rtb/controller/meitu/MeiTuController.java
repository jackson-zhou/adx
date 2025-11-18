package com.dezhong.adx.rtb.controller.meitu;


import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.meitu.protobuf.MeiTuRtb;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 美团
 */
@Controller
@RequestMapping("/meitu")
public class MeiTuController extends BaseBidController {
    @Resource
    private ChannelMapIndex channelMapIndex;

    @Resource
    private MeiTuBidAdapter meiTuBidAdapter;
    private final Logger templog = LoggerFactory.getLogger("temp");


    @PostMapping(value = "bid", consumes = "application/x-protobuf;charset=UTF-8")
    public void handleBidRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        MeiTuRtb.BidRequest rtbRequest = MeiTuRtb.BidRequest.parseFrom(request.getInputStream());

        long startTime = System.currentTimeMillis();
        try {
            boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;
            templog.info("meitu_channel req:{}", StringUtil.pdJsonPrint(rtbRequest));
            if (flagLog) {

            }

            BidRequest bidRequest = meiTuBidAdapter.getBidRequest(rtbRequest, channelMapIndex);
            bidRequest.setTest(1);
            if (CollectionUtil.isEmpty(bidRequest.getImp()) || ObjectUtil.isEmpty(bidRequest.getImp().get(0)) || ObjectUtil.isEmpty(bidRequest.getImp().get(0).getTagid())) {
                templog.info("meitu_channel imp为空，或者tagid没适配到。");
                MeiTuRtb.BidResponse res = MeiTuRtb.BidResponse.newBuilder()
                        .setId(rtbRequest.getId())
                        .setNbr(MeiTuRtb.NoBidReason.INVALID_REQUEST)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            templog.info("meitu_channel slotId:{} bidRequest:{}", bidRequest.getImp().get(0).getTagid(), JSON.toJSONString(bidRequest));
            if (flagLog) {

            }

            BidResponse bidding = biddingService.bidding(bidRequest);

            if (ObjectUtil.isNotEmpty(bidding)) {
                templog.info("meitu_channel 有填充的 slot：{}，bidding：{}", bidRequest.getImp().get(0).getTagid(), JSON.toJSONString(bidding));
            }

            if (bidding == null) {
                templog.info("meitu_channel 广告无填充。");
                if (flagLog) {

                }

                MeiTuRtb.BidResponse res = MeiTuRtb.BidResponse.newBuilder()
                        .setId(rtbRequest.getId())
                        .setNbr(MeiTuRtb.NoBidReason.INVALID_REQUEST)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }
            if (ObjectUtil.isNotEmpty(bidding)) {
                templog.info("meitu_channel 有填充的 slot：{}，通过创意获取判断", bidRequest.getImp().get(0).getTagid());
            }
            if (CollectionUtil.isEmpty(rtbRequest.getImpList()) && ObjectUtil.isEmpty(rtbRequest.getImp(0))) {
                templog.info("meitu_channel 美图的 imp为空，或者tagid没适配到。");
                MeiTuRtb.BidResponse res = MeiTuRtb.BidResponse.newBuilder()
                        .setId(rtbRequest.getId())
                        .setNbr(MeiTuRtb.NoBidReason.INVALID_REQUEST)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }
            if (ObjectUtil.isNotEmpty(bidding)) {
                templog.info("meitu_channel 有填充的 slot：{}，通过Imp判断", bidRequest.getImp().get(0).getTagid());
            }
            MeiTuRtb.BidResponse res = meiTuBidAdapter.getRtbResponse(bidding, bidRequest, rtbRequest);
            templog.info("meitu_channel slot:{}", bidding.getSlot().getSlotId());
            templog.info("meitu_channel slot:{},res:{}", bidding.getSlot().getSlotId(), StringUtil.pdJsonPrint(res));
            if (flagLog) {

            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                templog.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            res.writeTo(response.getOutputStream());
            if (ObjectUtil.isNotEmpty(bidding)) {
                templog.info("meitu_channel 有填充的 slot：{}，成功响应：{}", bidRequest.getImp().get(0).getTagid(), StringUtil.pdJsonPrint(res));
            }
        } catch (Exception e) {
            elog.error("meitu_channel bid error:{}", e.getMessage(), e);
            MeiTuRtb.BidResponse res = MeiTuRtb.BidResponse.newBuilder()
                    .setId(rtbRequest.getId())
                    .setNbr(MeiTuRtb.NoBidReason.TECHNICAL_ERROR)
                    .build();
            res.writeTo(response.getOutputStream());
        }
    }

}
