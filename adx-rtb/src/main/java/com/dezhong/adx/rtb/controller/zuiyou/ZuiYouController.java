package com.dezhong.adx.rtb.controller.zuiyou;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.zuiyou.protobuf.ZuiyouRtb;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.util.StringUtil;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 最右
 * @author Szl
 * @date 2021/12/14 10:58
 */
@Controller
@RequestMapping("/zuiyou")
public class ZuiYouController extends BaseBidController {


    @Resource
    private ChannelMapIndex channelMapIndex;
    @Resource
    private ZuiYouBidAdapter zuiYouBidAdapter;


    /**
     * 最右竞价请求响应方法
     */
    @PostMapping(value = "bid", consumes = "application/octet-stream;charset=UTF-8")
    public void handleBidRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ZuiyouRtb.RtbRequest rtbRequest = ZuiyouRtb.RtbRequest.parseFrom(request.getInputStream());
        long startTime = System.currentTimeMillis();
        ZuiyouRtb.RtbResponse.newBuilder()
                .setResponseId(getBidId())
                .build();
        try {
            boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;
            if (flagLog) {
                log.info("zuiyou req:{}", StringUtil.pdJsonPrint(rtbRequest));
            }
            BidRequest bidRequest = zuiYouBidAdapter.getBidRequest(rtbRequest,channelMapIndex);
            if (CollectionUtil.isEmpty(bidRequest.getImp())) {
                //没有匹配到广告
                ZuiyouRtb.RtbResponse res = ZuiyouRtb.RtbResponse.newBuilder()
                        .setStatusCode(ZuiyouRtb.RtbResponse.Status.DROP_OTHER)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            BidResponse bidding = biddingService.bidding(bidRequest);

            if (bidding == null) {
                ZuiyouRtb.RtbResponse res = ZuiyouRtb.RtbResponse.newBuilder()
                        .setStatusCode(ZuiyouRtb.RtbResponse.Status.DROP_OTHER)
                        .build();
                byte[] bytes = res.toByteArray();
                response.getOutputStream().write(bytes, 0, bytes.length);
                return;
            }

            Creative creative = bidding.getCreative();
            // 判断是不是下载类广告
            if (StringUtils.hasText(creative.getAppPkg())) {
                if (!StringUtils.hasText(creative.getAppPublisher()) ||
                        !StringUtils.hasText(creative.getAppVersionCode()) ||
                        !StringUtils.hasText(creative.getAppVersionName()) ||
                        !StringUtils.hasText(creative.getAppPrivacyAgreement()) ||
                        !StringUtils.hasText(creative.getAppUserRights())) {
                    ZuiyouRtb.RtbResponse res = ZuiyouRtb.RtbResponse.newBuilder()
                            .setStatusCode(ZuiyouRtb.RtbResponse.Status.DROP_OTHER)
                            .build();
                    byte[] bytes = res.toByteArray();
                    response.getOutputStream().write(bytes, 0, bytes.length);
                    return;
                }
            }

            ZuiyouRtb.RtbResponse res = zuiYouBidAdapter.getRtbResponse(bidding, rtbRequest, startTime, bidRequest);
            if (flagLog) {
                log.info("zuiyou slot:{},res:{}", bidding.getSlot().getSlotId(), StringUtil.pdJsonPrint(res));
            }
            if (res.getProcessingTimeMs() > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), res.getProcessingTimeMs());
            }
            res.writeTo(response.getOutputStream());
        } catch (Exception e) {
            elog.error("zuiyou bid error:{}", e.getMessage(), e);
            //没有匹配到广告
            ZuiyouRtb.RtbResponse res = ZuiyouRtb.RtbResponse.newBuilder()
                    .setStatusCode(ZuiyouRtb.RtbResponse.Status.DROP_OTHER)
                    .build();
            res.writeTo(response.getOutputStream());
        }
    }


}
